package cl.bootcamp.leeconnos.utils

import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.temporal.ChronoUnit

fun String.aTiempoTranscurrido(): String {

    try {

        val fechaApi = Instant.parse(this).atZone(ZoneId.systemDefault())
        val fechaActual = ZonedDateTime.now(ZoneId.systemDefault())

        val minutos = ChronoUnit.MINUTES.between(fechaApi, fechaActual)
        val horas = ChronoUnit.HOURS.between(fechaApi, fechaActual)
        val dias = ChronoUnit.DAYS.between(fechaApi, fechaActual)
        val meses = ChronoUnit.MONTHS.between(fechaApi, fechaActual)
        val agnos = ChronoUnit.YEARS.between(fechaApi, fechaActual)

        return when {
            minutos < 1 -> "Hace unos instantes"
            minutos < 60 -> "Hace $minutos minutos"
            horas < 24 -> if (horas == 1L) "Hace 1 hora" else "Hace $horas horas"
            dias < 30 -> if (dias == 1L) "Hace 1 día" else "Hace $dias días"
            meses < 12 -> if (meses == 1L) "Hace 1 mes" else "Hace $meses meses"
            else -> if (agnos == 1L) "Hace 1 año" else "Hace $agnos años"
        }
    } catch (e: Exception) {
        return "Recientemente"
    }
}