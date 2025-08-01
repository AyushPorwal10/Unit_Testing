package com.unit_testing.api

import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ProductAPITest  {

    lateinit var mockWebServer: MockWebServer
    lateinit var productApi : ProductsAPI


    @Before
    fun setUp() {
        mockWebServer = MockWebServer()
        productApi = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductsAPI::class.java)
    }


    @Test
    fun testGetProducts() = runTest {
        val mockResponse = MockResponse()
        mockResponse.setBody("[]")

        mockWebServer.enqueue(mockResponse)
        val response = productApi.getProducts()

        mockWebServer.takeRequest()
        Assert.assertEquals(true , response.body()!!.isEmpty())
    }

    @Test
    fun testGetProducts_with_data() = runTest {
        val mockResponse = MockResponse()
        val content = Helper.readFileResource("/response.json")
        mockResponse.setBody(content)
        mockResponse.setResponseCode(200)

        mockWebServer.enqueue(mockResponse)
        val response = productApi.getProducts()

        mockWebServer.takeRequest()
        Assert.assertEquals(false , response.body()!!.isEmpty())
        Assert.assertEquals(2 , response.body()!!.size)
    }
    @After
    fun tearDown(){
        mockWebServer.shutdown()
    }
}