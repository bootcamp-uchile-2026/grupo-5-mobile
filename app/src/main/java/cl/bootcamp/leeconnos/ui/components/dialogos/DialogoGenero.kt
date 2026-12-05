package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun DialogoGenero(
    nombreGenero: String,
    imagenGenero: Int,
    categorias: List<String>,
    onDismiss: () -> Unit,
    onCategoriaClick: (String) -> Unit
) {

    Card(
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.primary)
                .padding(top = 16.dp)
        ) {

            TituloDialogoGenero(
                titulo = nombreGenero,
                imagen = imagenGenero,
                contentDescription = nombreGenero,
                onCerrarClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
            )

            LazyColumn (
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.background)
                    .padding(vertical = 8.dp)
            ) {

                items(categorias) { categoria ->

                    ItemDialogoGenero(
                        categoria = categoria,
                        onClick = { onCategoriaClick(categoria) }
                    )

                    if (categoria != categorias.last()) {
                        HorizontalDivider(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}