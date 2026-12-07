package cl.bootcamp.leeconnos.data.api

import cl.bootcamp.leeconnos.data.api.dto.RefreshTokenRequestDto
import cl.bootcamp.leeconnos.data.local.datastore.AuthPreferences
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ApiClient(
    private val authPreferences: AuthPreferences
) {

    private val urlBase = "http://3.131.220.134:3000/"

    private val apiService: LeeconnosApi by lazy {
        retrofit.create(LeeconnosApi::class.java)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    //Inyecta en todas las consultas el token de acceso
    private val authInterceptor = Interceptor { chain ->
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()

        val token = runBlocking { authPreferences.accessToken.firstOrNull() }

        if (!token.isNullOrBlank()) {
            requestBuilder.header("Authorization", "Bearer $token")
        }

        chain.proceed(requestBuilder.build())
    }

    private val tokenAuthenticator = object : Authenticator {

        override fun authenticate(route: Route?, response: Response): Request? {

            if (response.request.url.pathSegments.contains("refresh")) {
                runBlocking { authPreferences.clearAuthData() }
                return null
            }

            val refreshToken = runBlocking { authPreferences.refreshToken.firstOrNull() }

            if (refreshToken.isNullOrBlank()) {
                runBlocking { authPreferences.clearAuthData() }
                return null
            }

            val refreshResponse = apiService.refreshToken(RefreshTokenRequestDto(refreshToken)).execute()

            if (refreshResponse.isSuccessful && refreshResponse.body() != null) {

                val data = refreshResponse.body()!!

                runBlocking {
                    authPreferences.saveAuthData(
                        accessToken = data.accessToken,
                        refreshToken = data.refreshToken,
                        userId = data.usuario.id,
                        userName = data.usuario.nombreCompleto,
                        userEmail = data.usuario.email
                    )
                }

                return response.request.newBuilder()
                    .header("Authorization", "Bearer ${data.accessToken}")
                    .build()

            } else {
                runBlocking { authPreferences.clearAuthData() }
                return null
            }
        }
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .authenticator(tokenAuthenticator)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(urlBase)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getApi(): LeeconnosApi = apiService
}