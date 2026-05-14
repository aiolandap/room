package com.example.pessoasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pessoasapp.data.AppDatabase
import com.example.pessoasapp.data.Pessoa
import com.example.pessoasapp.repository.PessoaRepository
import com.example.pessoasapp.viewmodel.PessoaViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val repository = PessoaRepository(database.pessoaDao())
        val viewModel = PessoaViewModel(repository)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    TelaPessoas(viewModel)
                }
            }
        }
    }
}

@Composable
fun TelaPessoas(viewModel: PessoaViewModel) {
    val pessoas by viewModel.pessoas.collectAsState()

    var nome by remember { mutableStateOf("") }
    var idade by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (pessoas.isEmpty()) {
            viewModel.adicionarPessoa("Ana Silva", 22, "(44) 99999-0000")
            viewModel.adicionarPessoa("Carlos Souza", 30, "(44) 98888-1111")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Cadastro de Pessoas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = idade,
            onValueChange = { idade = it },
            label = { Text("Idade") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = telefone,
            onValueChange = { telefone = it },
            label = { Text("Telefone") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val idadeInt = idade.toIntOrNull()

                if (nome.isNotBlank() && idadeInt != null && telefone.isNotBlank()) {
                    viewModel.adicionarPessoa(nome, idadeInt, telefone)

                    nome = ""
                    idade = ""
                    telefone = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Adicionar Pessoa")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {
            items(pessoas) { pessoa ->
                PessoaCard(pessoa)
            }
        }
    }
}

@Composable
fun PessoaCard(pessoa: Pessoa) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = pessoa.nome,
                style = MaterialTheme.typography.titleLarge
            )
            Text(text = "Idade: ${pessoa.idade}")
            Text(text = "Telefone: ${pessoa.telefone}")
        }
    }
}