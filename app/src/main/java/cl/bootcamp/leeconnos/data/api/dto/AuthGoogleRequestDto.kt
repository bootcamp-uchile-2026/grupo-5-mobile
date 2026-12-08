package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class AuthGoogleRequestDto(
    @SerializedName("idToken")
    val idToken: String
)
