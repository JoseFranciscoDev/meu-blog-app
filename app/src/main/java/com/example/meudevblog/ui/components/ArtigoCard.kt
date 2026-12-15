package com.example.meudevblog.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.meudevblog.model.Artigo

@Composable
fun ArtigoCard(artigo: Artigo,
               modifier: Modifier = Modifier,
               onExcluir: () -> Unit,
               ){
    Card(
        modifier=modifier.fillMaxWidth()
    ) {
        Column(
            modifier= modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(artigo.titulo, style = MaterialTheme.typography.titleLarge)
            Text(artigo.conteudo, style = MaterialTheme.typography.bodyMedium)
            TextButton(onClick = onExcluir) {
                Text("Excluir")
            }
        }
    }
}
