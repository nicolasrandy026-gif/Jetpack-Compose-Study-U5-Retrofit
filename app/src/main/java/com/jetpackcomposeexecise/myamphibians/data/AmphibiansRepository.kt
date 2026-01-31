package com.jetpackcomposeexecise.myamphibians.data

import com.jetpackcomposeexecise.myamphibians.model.Amphibian
import com.jetpackcomposeexecise.myamphibians.network.AmphibiansApiService

//定义接口：规定Retrofit数据源类必须实现的方法
interface AmphibiansRepository {
    suspend fun getAmphibians(): List<Amphibian>
}


//接口实现类（数据源类）：通过注入的依赖，实现接口方法
class NetworkAmphibiansRepository(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository{
    //通过注入的依赖，实现接口中的方法
    override suspend fun getAmphibians(): List<Amphibian> = amphibiansApiService.getAmphibians()
}
