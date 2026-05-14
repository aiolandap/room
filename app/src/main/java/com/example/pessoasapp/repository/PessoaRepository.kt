package com.example.pessoasapp.repository

import com.example.pessoasapp.data.Pessoa
import com.example.pessoasapp.data.PessoaDao
import kotlinx.coroutines.flow.Flow

class PessoaRepository(private val pessoaDao: PessoaDao) {

    val pessoas: Flow<List<Pessoa>> = pessoaDao.listarPessoas()

    suspend fun inserirPessoa(pessoa: Pessoa) {
        pessoaDao.inserirPessoa(pessoa)
    }
}