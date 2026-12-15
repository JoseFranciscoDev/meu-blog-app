package com.example.meudevblog.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.meudevblog.model.Artigo
import com.example.meudevblog.ui.components.ArtigoCard
import com.example.meudevblog.ui.theme.MeuDevBlogTheme

@Composable
fun ListaArtigosScreen(
    artigos: List<Artigo>,
    onExcluirArtigo: (Artigo) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
            ) { Text("Meus artigos", style= MaterialTheme.typography.headlineSmall)
            }
        }
        items(artigos, key = {it.id}) { artigo ->
            ArtigoCard(artigo = artigo, onExcluir = {onExcluirArtigo(artigo)})
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ListaArtigosPreview() {
    MeuDevBlogTheme() {
        ListaArtigosScreen(
            artigos = listOf(Artigo(1, "Docker",
                "Uma introdução a containers.")),
            onExcluirArtigo = {}
        )
    }
}