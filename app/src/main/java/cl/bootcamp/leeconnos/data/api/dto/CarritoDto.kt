package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class CarritoDto(
    @SerializedName("items")
    val items: List<ItemCarritoDto>,
    @SerializedName("totalItems")
    val totalItems: Int,
    @SerializedName("subtotal")
    val subtotal: Int
)

data class ItemCarritoDto(
    @SerializedName("libroId")
    val libroId: String,
    @SerializedName("titulo")
    val titulo: String,
    @SerializedName("autor")
    val autor: String,
    @SerializedName("portadaUrl")
    val portadaUrl: String,
    @SerializedName("precioUnitario")
    val precioUnitario: Int,
    @SerializedName("cantidad")
    val cantidad: Int,
    @SerializedName("subtotal")
    val subtotal: Int,
    @SerializedName("stockDisponible")
    val stockDisponible: Int,
    @SerializedName("disponible")
    val disponible: Boolean
)

data class AgregarCarritoRequest(
    @SerializedName("libroId")
    val libroId: String,
    @SerializedName("cantidad")
    val cantidad: Int
)

data class ModificarCantidadRequest(
    @SerializedName("cantidad")
    val cantidad: Int
)
