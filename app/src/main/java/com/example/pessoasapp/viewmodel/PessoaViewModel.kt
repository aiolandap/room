package com.example.pessoasapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pessoasapp.data.Pessoa
import com.example.pessoasapp.repository.PessoaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PessoaViewModel(
    private val repository: PessoaRepository
) : ViewModel() {

    val pessoas = repository.pessoas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun adicionarPessoa(nome: String, idade: Int, telefone: String) {
        viewModelScope.launch {
            repository.inserirPessoa(
                Pessoa(
                    nome = nome,
                    idade = idade,
                    telefone = telefone
                )
            )
        }
    }
}