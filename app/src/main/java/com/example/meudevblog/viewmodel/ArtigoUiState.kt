package com.example.meudevblog.viewmodel

import com.example.meudevblog.model.Artigo

data class ArtigoUiState(
    val artigos: List<Artigo> = emptyList()
)
