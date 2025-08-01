package com.unit_testing.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.unit_testing.model.Product


@Dao
interface FakerDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)


    @Query("Select * from Product")
    suspend fun getProduct() : List<Product>

}