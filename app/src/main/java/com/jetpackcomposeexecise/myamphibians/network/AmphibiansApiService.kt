package com.jetpackcomposeexecise.myamphibians.network

import com.jetpackcomposeexecise.myamphibians.model.Amphibian
import retrofit2.http.GET

//定义接口：从网络获取数据的 HTTP 请求的集合
interface AmphibiansApiService {
    //定义 HTTP 请求
    @GET("amphibians")//注解：表示一个 GET 请求，端点为 amphibians
    suspend fun getAmphibians(): List<Amphibian>
}
