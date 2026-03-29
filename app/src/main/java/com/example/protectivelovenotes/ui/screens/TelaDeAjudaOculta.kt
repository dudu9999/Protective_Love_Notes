package com.example.protectivelovenotes.ui.screens

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.telephony.SmsManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

@Composable
fun TelaDeAjudaOculta(onVoltar: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("emergencia_prefs", Context.MODE_PRIVATE)

    // Carrega o número salvo automaticamente
    var contato by remember { mutableStateOf(prefs.getString("num", "") ?: "") }
    val msg = "Socorro, preciso de ajuda urgente, estou sofrendo violência doméstica!!!"
    val launcherPermissao = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) Toast.makeText(context, "Permissão de SMS negada.", Toast.LENGTH_SHORT).show()
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp)) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Configurações de Segurança", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(20.dp))

            // Campo onde o número fica salvo
            OutlinedTextField(
                value = contato,
                onValueChange = {
                    contato = it
                    prefs.edit().putString("num", it).apply() // Salva enquanto digita
                },
                label = { Text("Número (Ex: 5551988887777)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 1. BOTÃO SMS SILENCIOSO (Preto)
            Button(
                onClick = {
                    if (contato.isNotBlank()) {
                        val status = ContextCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS)
                        if (status == PackageManager.PERMISSION_GRANTED) {
                            try {
                                val smsManager: SmsManager = context.getSystemService(SmsManager::class.java)
                                smsManager.sendTextMessage(contato, null, msg, null, null)
                                Toast.makeText(context, "SMS de emergência enviado!", Toast.LENGTH_SHORT).show()
                            } catch (e: Exception) {
                                Toast.makeText(context, "Erro ao enviar SMS.", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            launcherPermissao.launch(Manifest.permission.SEND_SMS)
                        }
                    } else {
                        Toast.makeText(context, "Configure um número primeiro!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Enviar Alerta Silencioso (SMS)", color = Color.White)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2. BOTÃO WHATSAPP (Verde - Recuperado)
            OutlinedButton(
                onClick = {
                    if (contato.isNotBlank()) {
                        val uri = Uri.parse("https://api.whatsapp.com/send?phone=$contato&text=${Uri.encode(msg)}")
                        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                    } else {
                        Toast.makeText(context, "Configure um número primeiro!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF25D366))
            ) {
                Text("Enviar menssagem no Whatsapp")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3. BOTÃO 190 (Vermelho)
            Button(
                onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:190"))) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Ligar 190 (Polícia)", color = Color.White)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. BOTÃO 180 (Borda Vermelha)
            OutlinedButton(
                onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:180"))) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
            ) {
                Text("Ligar 180 (Delegacia da Mulher)")
            }
        }

        // Botão para sair da tela secreta
        TextButton(
            onClick = { onVoltar() },
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Text("Fechar", color = Color.Gray)
        }
    }
}