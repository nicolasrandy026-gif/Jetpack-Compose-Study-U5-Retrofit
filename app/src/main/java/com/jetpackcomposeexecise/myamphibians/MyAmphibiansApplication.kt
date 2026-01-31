package com.jetpackcomposeexecise.myamphibians

import android.app.Application
import com.jetpackcomposeexecise.myamphibians.data.AppContainer
import com.jetpackcomposeexecise.myamphibians.data.DefaultAppContainer

//Application 子类：App被打开后即创建，生命周期与 App 相同
class MyAmphibiansApplication : Application() {

    //声明 AppContainer 对象
    lateinit var container: AppContainer

    //onCreate() 方法：创建 AppContainer 对象
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}