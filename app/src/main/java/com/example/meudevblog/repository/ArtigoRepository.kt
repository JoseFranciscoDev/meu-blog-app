package com.example.meudevblog.repository

import com.example.meudevblog.model.Artigo

class ArtigoRepository {
    private var artigos: List<Artigo> = listOf(
        Artigo(1, "Docker", "Containers empacotam a aplicação e suas dependências."),
        Artigo(2, "Worker Threads", "O Node.js pode executar trabalho em outra thread.")
    )
    private var proximoId = 3

    fun listar(): List<Artigo> = artigos

    fun salvar(titulo: String, conteudo: String){
        val artigo = Artigo(proximoId, titulo, conteudo)
        proximoId ++
        artigos = artigos + artigo
    }

    fun excluir(artigo: Artigo) {
        artigos = artigos.filterNot { it.id == artigo.id }
    }

}