package com.moviles.examenmoviles.data

import com.moviles.examenmoviles.model.CoworkingSpace
import kotlinx.coroutines.flow.Flow

interface SpaceRepository {
    fun getSpaces(): Flow<List<CoworkingSpace>>
    fun getSpaceById(id: String): Flow<CoworkingSpace?>
}
