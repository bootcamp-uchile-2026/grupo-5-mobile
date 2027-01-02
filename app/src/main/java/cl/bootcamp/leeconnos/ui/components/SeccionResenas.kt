package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.data.modelos.AutorResena
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.ui.components.botones.BotonNavegacionSecundario
import cl.bootcamp.leeconnos.ui.components.carruseles.CarruselResenas
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun SeccionResenas(
    libroId: String,
    resenas: List<Resena>,
    calificacion: String,
    cantidadResenas: Int,
    onNavigateTo: (String) -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
    ) {



        EncabezadoValoracionResena(
            calificacion = calificacion
        )

        Text(
            text = "Favorito entre lectores", //TODO: No hay atributo para esto
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 12.dp),
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Este libro está en el 5% de los mejores valorados según las reseñas de confiabilidad", //TODO: No hay atributo para esto
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            maxLines = 3,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 48.dp)
        )


        CarruselResenas(
            resenas = resenas
        )

        Text(
            text = "Mostrar $cantidadResenas reseñas",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(.8f)
                .padding(bottom =  32.dp)
                .clickable {
                    onNavigateTo(SecondaryRoutes.Resenas.route + "/${libroId}")
                }
        )

        Text(
            text = "¿Cómo funcionan las reseñas?",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Light,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.padding(bottom = 64.dp)
        )
    }
}