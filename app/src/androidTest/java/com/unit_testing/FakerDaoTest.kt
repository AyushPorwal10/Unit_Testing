package com.unit_testing

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.unit_testing.dao.FakerDao
import com.unit_testing.db.FakerDB
import com.unit_testing.model.Product
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject


@HiltAndroidTest
class FakerDaoTest {




    @get:Rule
    val hiltAndroidRule = HiltAndroidRule(this)

    @Inject
    lateinit var fakerDB : FakerDB
    lateinit var fakerDao : FakerDao


    @Before
    fun setUp(){
        hiltAndroidRule.inject()
        fakerDao = fakerDB.fakerDbDao()
    }


    @Test
    fun insert_product() = runTest {
        val product = Product(1 , "Title","Description","Category")
        fakerDao.insert(product)
        val result = fakerDao.getProduct()
        Assert.assertEquals(1 , result.size)
    }
}