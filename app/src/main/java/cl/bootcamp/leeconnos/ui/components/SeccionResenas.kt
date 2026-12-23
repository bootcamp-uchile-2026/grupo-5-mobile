package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.ui.components.botones.BotonNavegacionSecundario
import cl.bootcamp.leeconnos.ui.components.carruseles.CarruselResenas
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun SeccionResenas(
    resena: Resena,
    onNavigateTo: (String) -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
    ) {

        EncabezadoValoracionResena(
            resena = "${resena.calificacion}.0"
        )

        Text(
            text = "Favorito entre lectores", //No hay atributo para esto
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(bottom = 12.dp),
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Este libro está en el 5% de los mejores valorados según las reseñas de confiabilidad", //No hay atributo para esto
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(horizontal = 16.dp)
        )


        CarruselResenas(
            resena = resena
        )

        BotonNavegacionSecundario(
            textoBtn = "Mostrar 34 reseñas", //listaResenas.size
            onNavigateTo = onNavigateTo
        )

        Text(
            text = "¿Cómo funcionan las reseñas?",
            style = MaterialTheme.typography.labelSmall,
            textDecoration = TextDecoration.Underline
        )

        HorizontalDivider(modifier = Modifier.padding(top = 16.dp, bottom = 24.dp))
    }
}