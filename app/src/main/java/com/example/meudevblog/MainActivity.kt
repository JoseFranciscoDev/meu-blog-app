package com.example.meudevblog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.meudevblog.ui.screen.ListaArtigosScreen
import com.example.meudevblog.ui.theme.MeuDevBlogTheme
import com.example.meudevblog.viewmodel.ArtigoViewModel

class MainActivity : ComponentActivity() {
    private val artigoViewModel by viewModels<ArtigoViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MeuDevBlogTheme {
                DevBlogApp(viewModel = artigoViewModel)
            }
        }
    }
}

@Composable
fun DevBlogApp(viewModel: ArtigoViewModel) {
    val estado by viewModel.uiState.collectAsState()
    var cadastroAberto by rememberSaveable { mutableStateOf(false) }

    BackHandler(enabled = cadastroAberto) {
        cadastroAberto = false
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            if (!cadastroAberto) {
                FloatingActionButton(onClick = { cadastroAberto = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add),
                        contentDescription = "Novo artigo"
                    )
                }
            }
        }
    ) { innerPadding ->
        if (cadastroAberto) {
            var titulo by rememberSaveable { mutableStateOf("") }
            var conteudo by rememberSaveable { mutableStateOf("") }

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text("Cadastrar artigo")

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = conteudo,
                    onValueChange = { conteudo = it },
                    label = { Text("Conteúdo") },
                    minLines = 3
                )

                Button(
                    enabled = titulo.isNotBlank() && conteudo.isNotBlank(),
                    onClick = {
                        viewModel.salvarArtigo(titulo, conteudo)
                        cadastroAberto = false
                    }
                ) {
                    Text("Salvar")
                }

                Button(onClick = { cadastroAberto = false }) {
                    Text("Voltar")
                }
            }
        } else {
            ListaArtigosScreen(
                artigos = estado.artigos,
                onExcluirArtigo = viewModel::excluirArtigo,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}