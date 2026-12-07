package cl.bootcamp.leeconnos.utils

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.CancellationException

class GoogleAuthClient(
    private val context: Context,
    private val webClientId: String = ""//TODO: Agregar mi web client id
) {
    private val credentialManager = CredentialManager.create(context)

    suspend fun obtenerIdTokenGoogle(): String? {

        return try {

            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(webClientId)
                .setAutoSelectEnabled(true)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(context, request)

            val credential = result.credential

            if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {

                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)

                googleIdTokenCredential.idToken

            } else {
                Log.e("GoogleAuth", "Tipo de credencial no esperado")
                null
            }

        } catch (e: CancellationException) {
            Log.d("GoogleAuth", "Login con Google cancelado")
            null

        } catch (e: Exception) {
            Log.e("GoogleAuth", "Error en login con Google", e)
            null
        }
    }
}