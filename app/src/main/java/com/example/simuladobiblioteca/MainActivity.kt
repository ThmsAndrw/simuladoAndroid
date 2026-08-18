    package com.example.simuladobiblioteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simuladobiblioteca.ui.theme.SimuladoBibliotecaTheme

    enum class TelaBiblioteca {
        MENU, CALCULO_MULTA, REGISTRO_LIVROS
    }

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContent {
                var telaAtual by remember { mutableStateOf(TelaBiblioteca.MENU) }
                when (telaAtual) {
                    TelaBiblioteca.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                    TelaBiblioteca.CALCULO_MULTA -> TelaMulta(onVoltar = { telaAtual = TelaBiblioteca.MENU })
                    TelaBiblioteca.REGISTRO_LIVROS -> TelaLivros(onVoltar = { telaAtual =
                        TelaBiblioteca.MENU })
                }
            }
        }
    }

    @Composable
    fun TelaMenu(onNavegar: (TelaBiblioteca) -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Sistema Biblioteca",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E3A8A)
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onNavegar(TelaBiblioteca.CALCULO_MULTA) },
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Calcular Multa")
            }
            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { onNavegar(TelaBiblioteca.REGISTRO_LIVROS) },
                modifier = Modifier.fillMaxWidth(0.8f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
            ) {
                Text("Registro de Livros")
            }
        }
    }

    @Composable
    fun TelaMulta(onVoltar: () -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            var statusTaxa by remember { mutableStateOf("") }
            var atraso by remember { mutableStateOf("") }
            var taxa by remember { mutableStateOf("") }
            var total by remember { mutableStateOf(0.0) }

            Text(text = "Registro de livros", fontSize = 20.sp, fontWeight =
                FontWeight.Bold)

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = atraso,
                onValueChange = {new -> atraso = new},
                label = { Text("Dias de atraso") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = taxa,
                onValueChange = {new -> taxa = new},
                label = { Text("Taxa por dia") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    total = (atraso.toDoubleOrNull()?:0.0) * (taxa.toDoubleOrNull()?:0.0)

                    if (total >= 15.0){
                        statusTaxa = "Status: Usuario bloqueado"
                    }else{
                        statusTaxa = "Status: Regular"
                    }
                }
            ) {
                Text("Calcular")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = total.toString(),
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = statusTaxa,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { onVoltar() }) {
                Text("Voltar")
            }
        }
    }

    @Composable
    fun TelaLivros(onVoltar: () -> Unit) {
        var cliques by remember { mutableStateOf(0) }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Registro de livros", fontSize = 20.sp, fontWeight =
                FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Livros: $cliques", fontSize = 36.sp, color = Color(0xFF3B82F6))
            Text(text = "Pts Leitura: ${cliques*10}", fontSize = 36.sp, color = Color(0xFF3B82F6))

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { cliques++ }) {
                Text("+1 livro")
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(onClick = onVoltar) {
                Text("Voltar ao Menu")
            }
        }
    }