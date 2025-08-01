package com.unit_testing.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.unit_testing.dao.FakerDao
import com.unit_testing.model.Product


@Database(entities = [Product::class], version = 1, exportSchema = false)
abstract class FakerDB : RoomDatabase() {

    abstract  fun fakerDbDao() : FakerDao
}