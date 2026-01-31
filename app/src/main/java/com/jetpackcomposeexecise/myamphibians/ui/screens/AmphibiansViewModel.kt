package com.jetpackcomposeexecise.myamphibians.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.network.HttpException
import com.jetpackcomposeexecise.myamphibians.MyAmphibiansApplication
import com.jetpackcomposeexecise.myamphibians.data.AmphibiansRepository
import com.jetpackcomposeexecise.myamphibians.model.Amphibian
import kotlinx.coroutines.launch
import java.io.IOException

//1. 定义UI state
sealed interface AmphibiansUiState{
    data class Success(val amphibians: List<Amphibian>) : AmphibiansUiState
    object Error : AmphibiansUiState
    object Loading : AmphibiansUiState
}

//2. 定义&初始化 ViewModel
class AmphibiansViewModel (
    private val amphibiansRepository: AmphibiansRepository //依赖注入
): ViewModel(){
    //2.1 创建UI state
    var amphibiansUiState: AmphibiansUiState by mutableStateOf(AmphibiansUiState.Loading)
        private set

    //2.2 初始化代码块
    init {
        getAmphibians()
    }

    //2.3 获取数据
    fun getAmphibians() {
        viewModelScope.launch {
            amphibiansUiState = try {
                AmphibiansUiState.Success(amphibiansRepository.getAmphibians())
            }catch (e: IOException){
                AmphibiansUiState.Error
            }catch (e: HttpException){
                AmphibiansUiState.Error
            }
        }
    }

    //2.4 工厂方法
    companion object{
        val Factory: ViewModelProvider.Factory = viewModelFactory{
            initializer {
                val application = (this[APPLICATION_KEY] as MyAmphibiansApplication)
                val amphibiansRepository = application.container.amphibiansRepository
                AmphibiansViewModel(amphibiansRepository = amphibiansRepository)
            }
        }
    }
}