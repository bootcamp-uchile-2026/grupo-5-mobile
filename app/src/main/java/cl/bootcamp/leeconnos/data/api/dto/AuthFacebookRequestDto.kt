package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class AuthFacebookRequestDto(
    @SerializedName("accessToken")
    val accessToken: String
)
