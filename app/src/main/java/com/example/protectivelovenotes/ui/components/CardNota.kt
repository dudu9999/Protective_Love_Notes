package com.example.protectivelovenotes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.protectivelovenotes.data.Nota
import com.example.protectivelovenotes.ui.ui.RosaDestaque
import com.example.protectivelovenotes.ui.ui.TextoEscuro

@Composable
fun CardNota(nota: Nota, onDeletar: () -> Unit, onEditar: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = nota.titulo, fontWeight = FontWeight.Bold, color = TextoEscuro)
                Text(text = nota.conteudo, color = Color.Gray, fontSize = 14.sp)
            }
            IconButton(onClick = onEditar) { Icon(Icons.Default.Edit, "Editar", tint = RosaDestaque) }
            IconButton(onClick = onDeletar) { Icon(Icons.Default.Delete, "Excluir", tint = Color.LightGray) }
        }
    }
}