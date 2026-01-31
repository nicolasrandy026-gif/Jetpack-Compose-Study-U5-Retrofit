package com.jetpackcomposeexecise.myamphibians.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.jetpackcomposeexecise.myamphibians.network.AmphibiansApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

//定义接口：AppContainer必须包含的属性/方法
//此处为要注入的依赖
interface AppContainer {
    //定义要注入的依赖：数据层的数据源Retrofit
    val amphibiansRepository: AmphibiansRepository
}

//接口实现类：实现要注入的依赖
class DefaultAppContainer : AppContainer {

    //1. 定义数据源地址
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com/"

    //2. 通过数据源地址，创建Retrofit对象
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    //3. 通过Retrofit对象，创建RetrofitService对象
    private val retrofitService: AmphibiansApiService by lazy {
        retrofit.create(AmphibiansApiService::class.java)
    }

    //4. 通过RetrofitService对象，实现数据源Retrofit
    override val amphibiansRepository: AmphibiansRepository by lazy {
        NetworkAmphibiansRepository(retrofitService)
    }
}