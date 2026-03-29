package com.example.protectivelovenotes.ui.screens

import androidx.compose.runtime.*
import com.example.protectivelovenotes.viewmodel.NotasViewModel

@Composable
fun AppNavegacao(viewModel: NotasViewModel) {
    var telaAtual by remember { mutableStateOf("notas") }

    if (telaAtual == "secreta") {
        TelaDeAjudaOculta(onVoltar = { telaAtual = "notas" })
    } else {
        TelaBlocoDeNotas(
            viewModel = viewModel,
            onAtivarSegredo = { telaAtual = "secreta" }
        )
    }
}