package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import cl.bootcamp.leeconnos.ui.theme.AppOpacidades
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun DialogoTarjeta(
    onTarjetaCreditoClick: () -> Unit,
    onTarjetaDebitoPrepagoClick: () -> Unit,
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
                titulo = "Elegir método de pago",
                onCerrarClick = onDismiss
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            Text(
                text = "*Si tu tarjeta no tiene código CVV ponte en contacto con tu banco para obtenerlo",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.Center,
                maxLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoTarjeta(
                titulo = "Crédito",
                onClick = onTarjetaCreditoClick
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            ItemDialogoTarjeta(
                titulo = "Débito o prepago",
                onClick = onTarjetaDebitoPrepagoClick
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}