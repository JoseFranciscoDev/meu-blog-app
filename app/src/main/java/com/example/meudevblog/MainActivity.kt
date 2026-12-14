package com.example.meudevblog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.meudevblog.ui.theme.MeuDevBlogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeuDevBlogTheme {
               DevPostsApp()
            }
        }
    }
}


@Composable
fun DevPostsApp() {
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
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (cadastroAberto) {
                Text("Cadastrar artigo")
                Button(onClick = { cadastroAberto = false }) {
                    Text("Voltar")
                }
            } else {
                Text("Lista de artigos")
            }
        }
    }
}