package com.example.tarea1eaps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarea1eaps.ui.theme.Tarea1EAPSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tarea1EAPSTheme {
                CertificadoScreen()
            }
        }
    }
}

@Composable
fun CertificadoScreen() {
    val nombreAlumno = "Elizabeth Pacindo Santillan"
    val horasCurso = 40
    val curso = "Curso intensivo de inglés"
    val empresa = "Samelly"   // Nombre de empresa ficticia

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            // Primera fila con escudos y nombre de empresa
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.dise_o_sin_t_tulo),
                    contentDescription = "Escudo",
                    modifier = Modifier.size(50.dp),
                    contentScale = ContentScale.Fit
                )
                Text(
                    text = empresa,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Image(
                    painter = painterResource(id = R.drawable.logo_certificado),
                    contentDescription = "Escudo",
                    modifier = Modifier.size(50.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "This certificate is presented to:",
                fontSize = 18.sp
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logounam),
                    contentDescription = "Fondo del nombre",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),   // tamaño directo
                    contentScale = ContentScale.Fit
                )
                Text(
                    text = nombreAlumno,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            Text(
                text = "has completed a $horasCurso hours course on",
                fontSize = 18.sp
            )

            Text(
                text = curso,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Firmas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Dra. Andrea Betancourt", fontWeight = FontWeight.Bold)
                    Text("Director")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Lic. Ruben Martínez", fontWeight = FontWeight.Bold)
                    Text("Coordinator")
                }
            }
        }
    }
}
