package cl.bootcamp.leeconnos.utils

fun extraerYoutubeVideoId(url: String?): String? {

    if (url.isNullOrBlank()) return null

    val regex = Regex(
        "(?:youtube\\.com/(?:watch\\?v=|embed/|shorts/)|youtu\\.be/)([a-zA-Z0-9_-]{11})"
    )

    return regex.find(url)?.groupValues?.get(1)
}

fun obtenerMiniaturaYoutube(videoId: String): String {
    return "https://img.youtube.com/vi/$videoId/hqdefault.jpg"
}