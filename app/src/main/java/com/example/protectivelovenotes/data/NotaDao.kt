package com.example.protectivelovenotes.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NotaDao {
    @Query("SELECT * FROM notas_table ORDER BY id DESC")
    fun getTodasAsNotas(): Flow<List<Nota>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirNota(nota: Nota)

    @Delete
    suspend fun deletarNota(nota: Nota)
}