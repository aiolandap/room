package com.example.pessoasapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PessoaDao {

    @Query("SELECT * FROM pessoas ORDER BY nome ASC")
    fun listarPessoas(): Flow<List<Pessoa>>

    @Insert
    suspend fun inserirPessoa(pessoa: Pessoa)
}