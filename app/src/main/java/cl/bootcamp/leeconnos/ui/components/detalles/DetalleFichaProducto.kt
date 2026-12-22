package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.ui.components.ResenaLibrero
import cl.bootcamp.leeconnos.ui.components.carruseles.CarruselCategorias
import cl.bootcamp.leeconnos.ui.components.desplegables.DesplegableFichaLibro
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenEtiquetaLibrero

@Composable
fun DetalleFichaLibro(
    libro: Libro
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .weight(.9f)
            ) {

                DetalleTituloAutor(
                    titulo = libro.titulo,
                    autor = libro.autor
                )
            }

            Icon(
                painter = painterResource(id = R.drawable.ic_compartir),
                contentDescription = "Compartir",
                modifier = Modifier
                    .weight(.1f)
                    .clickable { }
            )
        }

        CarruselCategorias(
            listaCategorias = libro.categorias,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 33.dp, bottom = 14.dp)
        )

        EstrellasValoracion(
            valoracion = libro.calificacion.toFloat(),
            texto = "(${libro.cantidadOpiniones} opiniones)",
            modifier = Modifier
                .padding(end = 4.dp)
        )

        HorizontalDivider(modifier = Modifier.padding(top = 12.dp, bottom = 14.dp))

        DetallesFichaLibro(libro = libro)

        HorizontalDivider(modifier = Modifier.padding(top = 38.dp, bottom = 12.dp))

        DesplegableFichaLibro(
            texto = "Descripción",
            contenidoDesplegable = {

                Text(
                    text = libro.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Light
                )
            }
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        //TODO: Vienen con las reseñas, falta implementar endpoint
        DesplegableFichaLibro(
            texto = "Te recomendamos este libro porque..(${2} reseñas)",
            contenidoDesplegable = {

                ResenaLibrero()
            }
        )
    }
}