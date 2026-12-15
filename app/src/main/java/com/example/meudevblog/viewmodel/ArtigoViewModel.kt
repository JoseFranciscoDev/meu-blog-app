package com.example.meudevblog.viewmodel

import androidx.lifecycle.ViewModel
import com.example.meudevblog.repository.ArtigoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.meudevblog.model.Artigo
import kotlinx.coroutines.flow.update

class ArtigoViewModel: ViewModel() {
    private val repository = ArtigoRepository()
    private val _uiState = MutableStateFlow(
        ArtigoUiState(artigos = repository.listar())
    )
    val uiState: StateFlow<ArtigoUiState> = _uiState.asStateFlow()

    fun salvarArtigo(titulo: String, conteudo: String) {
        repository.salvar(titulo.trim(), conteudo.trim())
        val artigosAtualizados = repository.listar()
        _uiState.update { it.copy(artigos = artigosAtualizados) }
    }

    fun excluirArtigo(artigo: Artigo) {
        repository.excluir(artigo)
        val artigosAtualizados = repository.listar()
        _uiState.update { it.copy(artigos = artigosAtualizados) }
    }

}