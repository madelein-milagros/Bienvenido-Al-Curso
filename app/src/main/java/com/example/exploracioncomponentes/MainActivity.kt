package com.example.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                ExploracionUI()
            }
        }
    }
}

@Composable
fun ExploracionUI() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        TextoEjemplo()
        Spacer(modifier = Modifier.height(10.dp))
        BotonEjemplo()
        Spacer(modifier = Modifier.height(10.dp))
        CampoTextoEjemplo()
        Spacer(modifier = Modifier.height(10.dp))
        FilaEjemplo()
        Spacer(modifier = Modifier.height(10.dp))
        ImagenEjemplo()
    }
}


@Composable
fun TextoEjemplo() {
    Text(
        text = "Hola sean bienvenidos todos!",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun BotonEjemplo() {
    Button(onClick = { /* Acción */ }) {
        Text("Presióname")
    }
}


@Composable
fun CampoTextoEjemplo() {
    var nombre by remember { mutableStateOf("") }
    TextField(
        value = nombre,
        onValueChange = { nombre = it },
        label = { Text("Escribe tu nombre") }
    )
}


@Composable
fun FilaEjemplo() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Button(onClick = { }) { Text("Aceptar") }
        Button(onClick = { }) { Text("Cancelar") }
    }
}


@Composable
fun ImagenEjemplo() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "Imagen de ejemplo",
        modifier = Modifier.size(100.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewExploracionUI() {
    ExploracionUI()
}
