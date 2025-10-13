package com.example.listosparaaprender

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listosparaaprender.ui.theme.ListosParaAprenderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListosParaAprenderTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    ControlDePantallas()
                }
            }
        }
    }
}
@Composable
fun ControlDePantallas() {
    // guarda en qué “pantalla” estamos
    // Por defecto mostramos el menú principal
    var pantallaActual by remember { mutableStateOf("menu") }

    // dependiendo del valor, mostramos una pantalla u otra
    when (pantallaActual) {
        "menu" -> UIPrincipal(
            onClickAbecedario = { pantallaActual = "abecedario" },
            onClickAnimales = { pantallaActual = "animales" },
            onClickColores = { pantallaActual = "colores" }// Cambia de pantalla
        )
        "abecedario" -> MostrarAbecedario(onVolver = { pantallaActual = "menu" })
        "animales" -> MostrarAnimales(onVolver = { pantallaActual = "menu" })
        "colores" -> MostrarColores(onVolver = { pantallaActual = "menu" })
    }
}
@Composable
fun MostrarNaturaleza (onVolver: () -> Unit){

}
@Composable
fun MostrarColores(onVolver: () -> Unit) {
    // Lista de colores en orden alfabético
    val colores = listOf(
        "Amarillo", "Azul", "Blanco", "Cafe", "Gris", "Morado",
        "Naranja", "Negro", "Rosa", "Rojo", "Verde"
    )

    // Imagen correspondiente a cada color (asegúrate de tenerlas en drawable)
    val imagenes = listOf(
        R.drawable.color_amarillo, R.drawable.color_azul, R.drawable.color_blanco,
        R.drawable.color_cafe, R.drawable.color_gris, R.drawable.color_morado,
        R.drawable.color_naranja, R.drawable.color_negro, R.drawable.color_rosa,
        R.drawable.color_rojo, R.drawable.color_verde
    )

    // Sonidos (si quieres que cada color tenga un sonido, si no puedes poner 0 o un mismo sonido)
    val sonidos = listOf(
        R.raw.amarillo, R.raw.azul, R.raw.blanco,
        R.raw.cafe, R.raw.gris, R.raw.morado,
        R.raw.naranja, R.raw.negro, R.raw.rosa,
        R.raw.rojo, R.raw.verde
    )

    // Letras iniciales (Aa, Bb, etc.)
    val letras = colores.map { "${it[0].uppercase()}${it[0].lowercase()}" }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "COLORES",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Filas de 3 columnas
        for (i in colores.indices step 3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (j in 0 until 3) {
                    if (i + j < colores.size) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            // Letra inicial arriba
                            Text(
                                text = letras[i + j],
                                fontSize = 20.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            // Imagen del color
                            BotonSonido(imgRes = imagenes[i + j], sonidoRes = sonidos[i + j])

                            Spacer(modifier = Modifier.height(4.dp))

                            // Nombre del color
                            Text(
                                text = colores[i + j],
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(onClick = { onVolver() }) {
            Text("Volver al menú")
        }
    }
}

@Composable
fun MostrarAnimales (onVolver: () -> Unit){
    val multimedios = listOf(
        Pair(R.drawable.a_ballena, R.raw.ballena),
        Pair(R.drawable.a_foca, R.raw.foca)
    )

    Column(){
        // TÍTULO DE LA PESTAÑA
        Text(
            text = "ANIMALES",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center, // centrado horizontal
            fontSize = 28.sp // tamaño de letra grande
        )
        for(i in multimedios.indices step 3){
            Row(){
                for(j in 0 until 3){
                    if(i+j < multimedios.size) {
                        BotonSonido(imgRes = multimedios[i + j].first,
                            sonidoRes = multimedios[i + j].second
                        )
                    }
                }
            }
        }
        Button(onClick = { onVolver() }) {
            Text("Volver al menú")
        }
    }
}

@Composable
fun MostrarAbecedario(onVolver: () -> Unit) {
    val letras = listOf(
        "Aa","Bb","Cc","Dd","Ee","Ff","Gg","Hh","Ii","Jj","Kk","Ll",
        "Mm","Nn","Oo","Pp","Qq","Rr","Ss","Tt","Uu","Vv","Ww","Xx","Yy","Zz"
    )

    val imagenes = listOf(
        R.drawable.arcoiris, R.drawable.barco, R.drawable.chanclas,
        R.drawable.dado, R.drawable.estrella, R.drawable.foco,
        R.drawable.galleta, R.drawable.hilo, R.drawable.interruptor,
        R.drawable.jeringa, R.drawable.kayak, R.drawable.lapiz,
        R.drawable.maquillaje, R.drawable.nudo, R.drawable.olla,
        R.drawable.paraguas, R.drawable.queso, R.drawable.regla,
        R.drawable.sombrero, R.drawable.tijeras, R.drawable.utensilios,
        R.drawable.ventana, R.drawable.waffle, R.drawable.xilofono,
        R.drawable.yogurt, R.drawable.zapatillas
    )

    val nombres = listOf(
        "Arcoiris","Barco","Chanclas","Dado","Estrella","Foco","Galleta","Hilo",
        "Interruptor","Jeringa","Kayak","Lápiz","Maquillaje","Nudo","Olla","Paraguas",
        "Queso","Regla","Sombrero","Tijeras","Utensilios","Ventana","Waffle","Xilófono",
        "Yogurt","Zapatillas"
    )

    val sonidos = listOf(
        R.raw.arcoiris, R.raw.barco, R.raw.chanclas,
        R.raw.dado, R.raw.estrella, R.raw.foco,
        R.raw.galleta, R.raw.hilo, R.raw.interruptor,
        R.raw.jeringa, R.raw.kayak, R.raw.lapiz,
        R.raw.maquillaje, R.raw.nudo, R.raw.olla,
        R.raw.paraguas, R.raw.queso, R.raw.regla,
        R.raw.sombrero, R.raw.tijeras, R.raw.utensilios,
        R.raw.ventana, R.raw.waffle, R.raw.xilofono,
        R.raw.yogurt, R.raw.zapatillas
    )

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ABECEDARIO",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Recorremos en pasos de 3 para filas de 3 columnas
        for (i in letras.indices step 3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (j in 0 until 3) {
                    if (i + j < letras.size) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            // Letra arriba
                            Text(
                                text = letras[i + j],
                                fontSize = 20.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            // Imagen
                            BotonSonido(imgRes = imagenes[i + j], sonidoRes = sonidos[i + j])

                            Spacer(modifier = Modifier.height(4.dp))

                            // Nombre de la imagen
                            Text(
                                text = nombres[i + j],
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(onClick = { onVolver() }) {
            Text("Volver al menú")
        }
    }
}


@Composable
fun BotonSonido(imgRes:Int, sonidoRes:Int) {
    val contexto = LocalContext.current
    Box(Modifier.size(100.dp).clickable {
        MediaPlayer.create(contexto, sonidoRes)
            .start()
    }, Alignment.Center)
    {
        Image(painterResource(id = imgRes), null)
    }
}
@Composable
fun UIPrincipal(
    onClickAnimales: () -> Unit,
    onClickAbecedario: () -> Unit,
    onClickColores: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TÍTULO DE LA APP
        Text(
            text = "¡Listos para aprender!",
            textAlign = TextAlign.Center,
            fontSize = 28.sp
        )

        // 👤 TU NOMBRE DEBAJO DEL TÍTULO
        Text(
            text = "Desarrollado por Domínguez Molina Denise Alejandra 🌸",
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // BOTONES DEL MENÚ
// === BOTÓN 1: ABECEDARIO ===
        Image(
            painter = painterResource(id = R.drawable.abecedario), // reemplaza por tu drawable real
            contentDescription = "Abecedario",
            modifier = Modifier
                .size(100.dp)
                .padding(top = 8.dp)
                .clickable { onClickAbecedario() }
        )
        Button(
            onClick = { onClickAbecedario() },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(top = 6.dp)
        ) {
            Text("ABECEDARIO")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // === BOTÓN 3: ANIMALES ===
        Image(
            painter = painterResource(id = R.drawable.naturaleza), // reemplaza por tu drawable real
            contentDescription = "Animales",
            modifier = Modifier
                .size(100.dp)
                .clickable { onClickAnimales() }
        )
        Button(
            onClick = { onClickAnimales() },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(top = 6.dp)
        ) {
            Text("ANIMALES")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // === BOTÓN 4: COLORES ===
        Image(
            painter = painterResource(id = R.drawable.colores), // reemplaza por tu drawable real
            contentDescription = "Colores",
            modifier = Modifier
                .size(100.dp)
                .clickable { onClickColores() }
        )
        Button(
            onClick = { onClickColores() },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(top = 6.dp)
        ) {
            Text("COLORES")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Pie de página opcional
        Text(
            text = "© 2025 - Listos para Aprender",
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ListosParaAprenderTheme {
        UIPrincipal(
            onClickAbecedario = {},
            onClickAnimales = {},
            onClickColores = {}
        )
    }
}