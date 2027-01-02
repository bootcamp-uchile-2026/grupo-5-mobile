package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.botones.BotonPrincipal
import cl.bootcamp.leeconnos.ui.theme.AppOpacidades
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun DialogoResenas(
    onDismiss: () -> Unit
) {

    val shadowColor10 = LocalExtendedColors.current.elevationBase.copy(alpha = AppOpacidades.elevation10)

    Card(
        modifier = Modifier
            .shadow(
                elevation = 6.dp,
                shape = MaterialTheme.shapes.large,
                spotColor = shadowColor10,
                ambientColor = shadowColor10
            )
            .shadow(
                elevation = 15.dp,
                shape = MaterialTheme.shapes.large,
                spotColor = shadowColor10,
                ambientColor = shadowColor10
            )
            .fillMaxWidth()
            .heightIn(max = 860.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {

            TituloDialogo(
                titulo = "Ordenar por",
                onCerrarClick = onDismiss
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoResena(
                texto = "Más relevantes"
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoResena(
                texto = "Más recomendados"
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoResena(
                texto = "Mejores puntuados"
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoResena(
                texto = "Peores puntuados"
            )

            BotonPrincipal(
                textoBtn = "Guardar",
                onClick = {},
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .padding(top = 16.dp, bottom = 8.dp),
                textStyle = MaterialTheme.typography.bodyLarge,
                textFontWeight = FontWeight.Bold,
                contentPadding = PaddingValues(vertical = 12.dp)
            )
        }
    }
}