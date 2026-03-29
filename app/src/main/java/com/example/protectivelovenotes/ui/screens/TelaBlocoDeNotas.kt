package com.example.protectivelovenotes.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.protectivelovenotes.ui.components.CardNota
import com.example.protectivelovenotes.ui.ui.RosaDestaque
import com.example.protectivelovenotes.ui.ui.RosaFundo
import com.example.protectivelovenotes.viewmodel.NotasViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun TelaBlocoDeNotas(viewModel: NotasViewModel, onAtivarSegredo: () -> Unit) {
    val listaNotas by viewModel.notas.collectAsState(initial = emptyList())
    var novoTitulo by remember { mutableStateOf("") }
    var novoConteudo by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Protective Love Notes", color = Color.White, fontWeight = FontWeight.Bold,
                        modifier = Modifier.combinedClickable(onClick = {}, onLongClick = { onAtivarSegredo() }))
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = RosaDestaque)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                if (novoTitulo.isNotBlank() && novoConteudo.isNotBlank()) {
                    viewModel.salvarNota(novoTitulo, novoConteudo)
                    novoTitulo = ""; novoConteudo = ""
                }
            }, containerColor = RosaDestaque) { Icon(Icons.Default.Save, "Salvar") }
        }
    ) { p ->
        Column(modifier = Modifier.fillMaxSize().background(RosaFundo).padding(p).padding(16.dp)) {
            OutlinedTextField(value = novoTitulo, onValueChange = { novoTitulo = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = novoConteudo, onValueChange = { novoConteudo = it }, label = { Text("Mensagem...") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(listaNotas) { nota ->
                    CardNota(
                        nota = nota,
                        onDeletar = { viewModel.deletarNota(nota) },
                        onEditar = {
                            novoTitulo = nota.titulo
                            novoConteudo = nota.conteudo
                            viewModel.deletarNota(nota)
                        }
                    )
                }
            }
        }
    }
}