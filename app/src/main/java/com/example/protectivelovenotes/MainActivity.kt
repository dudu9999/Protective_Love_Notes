package com.example.protectivelovenotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.protectivelovenotes.data.NotasDatabase
import com.example.protectivelovenotes.ui.screens.AppNavegacao
import com.example.protectivelovenotes.viewmodel.NotasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa o banco e o ViewModel
        val db = NotasDatabase.getDatabase(this)
        val viewModel = NotasViewModel(db.notaDao())

        setContent {
            // Chama apenas a Navegação
            AppNavegacao(viewModel)
        }
    }
}