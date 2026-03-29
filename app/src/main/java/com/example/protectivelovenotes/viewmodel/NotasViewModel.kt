package com.example.protectivelovenotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.protectivelovenotes.data.Nota
import com.example.protectivelovenotes.data.NotaDao
import kotlinx.coroutines.launch

class NotasViewModel(private val dao: NotaDao) : ViewModel() {
    val notas = dao.getTodasAsNotas()

    fun salvarNota(titulo: String, conteudo: String) {
        viewModelScope.launch {
            dao.inserirNota(Nota(titulo = titulo, conteudo = conteudo))
        }
    }

    fun deletarNota(nota: Nota) {
        viewModelScope.launch {
            dao.deletarNota(nota)
        }
    }
}