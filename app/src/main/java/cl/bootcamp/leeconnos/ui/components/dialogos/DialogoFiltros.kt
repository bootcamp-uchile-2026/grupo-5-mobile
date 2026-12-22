package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import cl.bootcamp.leeconnos.data.api.dto.FiltrosDto
import cl.bootcamp.leeconnos.data.api.dto.OpcionFiltroDto
import cl.bootcamp.leeconnos.data.modelos.FiltrosCatalogo
import cl.bootcamp.leeconnos.utils.formatoPesos

@Composable
fun DialogoFiltros(
    filtrosDisponibles: FiltrosDto?,
    filtrosActuales: FiltrosCatalogo,
    onDismiss: () -> Unit,
    onAplicar: (FiltrosCatalogo) -> Unit,
    onLimpiar: () -> Unit
){

    var borrador by remember(filtrosActuales) { mutableStateOf(filtrosActuales) }

    //Datos de prueba hasta tener wireframe

    val opcionesOrden = listOf(
        "novedades" to "Novedades",
        "precio_asc" to "Precio: menor a mayor",
        "precio_desc" to "Precio: mayor a menor",
        "mas_vendidos" to "Más vendidos",
        "mejor_calificados" to "Mejor calificados",
        "mayor_descuento" to "Mayor descuento",
        "titulo" to "Título (A-Z)"
    )

    val opcionesFormato = listOf(
        "FISICO" to "Físico",
        "EBOOK" to "Ebook",
        "AUDIOLIBRO" to "Audiolibro"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.85f)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                // --- CABECERA ---
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "Filtrar y ordenar",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar")
                    }
                }

                HorizontalDivider()

                // --- LISTA SCROLLEABLE DE FILTROS ---
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp)
                ) {

                    // 1. ORDENAR POR
                    Text(
                        "Ordenar por",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Column {
                        opcionesOrden.forEach { (valor, etiqueta) ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { borrador = borrador.copy(orden = valor) }
                                    .padding(vertical = 4.dp)
                            ) {
                                RadioButton(
                                    selected = borrador.orden == valor,
                                    onClick = { borrador = borrador.copy(orden = valor) }
                                )
                                Text(text = etiqueta, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }

                    HorizontalDivider()

                    // 2. SWITCHES RÁPIDOS (OFERTA Y STOCK)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val textoOferta = if (filtrosDisponibles != null) {
                            "Solo en oferta (${filtrosDisponibles.enOferta})"
                        } else {
                            "Solo en oferta"
                        }
                        Text(textoOferta, style = MaterialTheme.typography.bodyMedium)
                        Switch(
                            checked = borrador.enOferta == true,
                            onCheckedChange = { activo ->
                                borrador = borrador.copy(enOferta = if (activo) true else null)
                            }
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Solo con stock disponible",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Switch(
                            checked = borrador.enStock == true,
                            onCheckedChange = { activo ->
                                borrador = borrador.copy(enStock = if (activo) true else null)
                            }
                        )
                    }

                    HorizontalDivider()

                    // 3. FORMATO
                    Text(
                        "Formato",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        opcionesFormato.forEach { (valor, etiqueta) ->
                            val seleccionado = borrador.formato == valor
                            FilterChip(
                                selected = seleccionado,
                                onClick = {
                                    borrador = borrador.copy(
                                        formato = if (seleccionado) null else valor
                                    )
                                },
                                label = { Text(etiqueta) }
                            )
                        }
                    }

                    // 4. RANGO DE PRECIOS (Solo si el backend devolvió un rango válido)
                    if (filtrosDisponibles != null && filtrosDisponibles.precioMax > filtrosDisponibles.precioMin) {
                        HorizontalDivider()

                        val minApi = filtrosDisponibles.precioMin.toFloat()
                        val maxApi = filtrosDisponibles.precioMax.toFloat()
                        val rangoActual = (borrador.precioMin?.toFloat()
                            ?: minApi)..(borrador.precioMax?.toFloat() ?: maxApi)

                        Text(
                            "Precio",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${
                                rangoActual.start.toInt().formatoPesos()
                            } - ${rangoActual.endInclusive.toInt().formatoPesos()}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        RangeSlider(
                            value = rangoActual,
                            valueRange = minApi..maxApi,
                            onValueChange = { nuevoRango ->
                                borrador = borrador.copy(
                                    precioMin = nuevoRango.start.toInt(),
                                    precioMax = nuevoRango.endInclusive.toInt()
                                )
                            }
                        )
                    }

                    // 5. LISTAS DINÁMICAS DEL BACKEND
                    if (filtrosDisponibles != null) {
                        SeccionCheckboxFiltro(
                            titulo = "Subgéneros",
                            opciones = filtrosDisponibles.subgeneros,
                            seleccionados = borrador.subgeneros,
                            onToggle = { valor ->
                                borrador =
                                    borrador.copy(subgeneros = borrador.subgeneros.toggle(valor))
                            }
                        )

                        SeccionCheckboxFiltro(
                            titulo = "Editoriales",
                            opciones = filtrosDisponibles.editoriales,
                            seleccionados = borrador.editoriales,
                            onToggle = { valor ->
                                borrador =
                                    borrador.copy(editoriales = borrador.editoriales.toggle(valor))
                            }
                        )

                        SeccionCheckboxFiltro(
                            titulo = "Autores",
                            opciones = filtrosDisponibles.autores,
                            seleccionados = borrador.autores,
                            onToggle = { valor ->
                                borrador = borrador.copy(autores = borrador.autores.toggle(valor))
                            }
                        )

                        SeccionCheckboxFiltro(
                            titulo = "Etiquetas",
                            opciones = filtrosDisponibles.etiquetas,
                            seleccionados = borrador.etiquetas,
                            onToggle = { valor ->
                                borrador =
                                    borrador.copy(etiquetas = borrador.etiquetas.toggle(valor))
                            }
                        )
                    }
                }

                HorizontalDivider()

                // --- BOTONES INFERIORES ---
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            onLimpiar()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Limpiar")
                    }

                    Button(
                        onClick = {
                            onAplicar(borrador)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Aplicar")
                    }
                }
            }
        }
    }
}

@Composable
private fun SeccionCheckboxFiltro(
    titulo: String,
    opciones: List<OpcionFiltroDto>,
    seleccionados: List<String>,
    onToggle: (String) -> Unit
) {
    if (opciones.isEmpty()) return

    HorizontalDivider()
    Text(titulo, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)

    Column {
        opciones.forEach { opcion ->
            val checked = seleccionados.contains(opcion.valor)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggle(opcion.valor) }
                    .padding(vertical = 2.dp)
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { onToggle(opcion.valor) }
                )
                Text(
                    text = "${opcion.valor} (${opcion.cantidad})",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

private fun List<String>.toggle(item: String): List<String> =
    if (contains(item)) this - item else this + item