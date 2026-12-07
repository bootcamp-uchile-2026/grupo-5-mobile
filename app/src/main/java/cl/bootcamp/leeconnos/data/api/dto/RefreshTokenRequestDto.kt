package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class RefreshTokenRequestDto(
    @SerializedName("refreshToken")
    val refreshToken: String
)
