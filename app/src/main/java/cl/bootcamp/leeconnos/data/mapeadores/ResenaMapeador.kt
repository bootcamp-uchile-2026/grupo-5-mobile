package cl.bootcamp.leeconnos.data.mapeadores

import cl.bootcamp.leeconnos.data.api.dto.AutorResenaDto
import cl.bootcamp.leeconnos.data.api.dto.ResenaDto
import cl.bootcamp.leeconnos.data.modelos.AutorResena
import cl.bootcamp.leeconnos.data.modelos.Resena

fun ResenaDto.toDataClass(): Resena {
    return Resena(
        id = this.id,
        autor = this.autor.toDataClass(),
        tipo = this.tipo,
        calificacion = this.calificacion,
        titulo = this.titulo ?: "",
        comentario = this.comentario ?: "",
        verificada = this.verificada,
        fecha = this.fecha,
        creadoEn = this.fecha,
        actualizadoEn = this.fecha,
        usuarioId = this.usuarioId,
        libroId = this.libroId
    )
}

fun AutorResenaDto.toDataClass(): AutorResena {
    return AutorResena(
        id = this.id,
        nombre = this.nombre,
        avatarUrl = this.avatarUrl ?: "",
        rol = this.rol
    )
}