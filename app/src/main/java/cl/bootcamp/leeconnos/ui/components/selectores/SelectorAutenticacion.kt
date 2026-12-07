package cl.bootcamp.leeconnos.ui.components.selectores

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun SelectorAutenticacion(
    esLogin: Boolean,
    onIniciarSesionClick: () -> Unit,
    onRegistroClick: () -> Unit,
    modifier: Modifier
) {

    Surface(
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 4.dp,
        modifier = modifier

    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        ) {

            Box(modifier = Modifier.matchParentSize()) {

                val slideOffset by animateFloatAsState(
                    targetValue = if (esLogin) 0f else 1f,
                    animationSpec = spring(stiffness = Spring.StiffnessMedium),
                    label = "slideAnim"
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .fillMaxHeight()
                        .graphicsLayer {
                            translationX = size.width * slideOffset
                        },
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                ) {}
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {

                BotonSelectorAutenticacion(
                    textoBtn = "Iniciar sesión",
                    activo = esLogin,
                    onClick = onIniciarSesionClick,
                    modifier = Modifier.weight(1f)
                )

                BotonSelectorAutenticacion(
                    textoBtn = "Crear una cuenta",
                    activo = !esLogin,
                    onClick = onRegistroClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}