package cl.bootcamp.leeconnos.utils

import android.app.Activity
import android.content.Context
import android.util.Log
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult

class FacebookAuthClient(private val context: Context) {

    val callbackManager: CallbackManager = CallbackManager.Factory.create()

    fun iniciarLogin(
        activity: Activity,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {

        val loginManager = LoginManager.getInstance()

        loginManager.registerCallback(callbackManager, object : FacebookCallback<LoginResult> {

            override fun onSuccess(result: LoginResult) {

                val accessToken = result.accessToken.token
                Log.d("FacebookAuth", "Token obtenido exitosamente")
                onSuccess(accessToken)
            }

            override fun onCancel() {
                Log.d("FacebookAuth", "El usuario canceló el login de Facebook")
            }

            override fun onError(error: FacebookException) {
                Log.e("FacebookAuth", "Error en login de Facebook", error)
                onError(error.localizedMessage ?: "Error desconocido en Facebook")
            }
        })

        loginManager.logInWithReadPermissions(
            activity = activity,
            permissions = listOf("email", "public_profile")
        )
    }
}