package com.jetpackcomposeexecise.myamphibians.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import com.jetpackcomposeexecise.myamphibians.R
import com.jetpackcomposeexecise.myamphibians.ui.screens.AmphibiansViewModel
import com.jetpackcomposeexecise.myamphibians.ui.screens.HomeScreen
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAmphibiansApp() {//界面总装：将滚动行为、UI框架、数据逻辑和内容 组合在一起

    //定义滚动行为属性：上滑后隐藏标题栏
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold( //定义UI框架：标题栏+内容
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),//设置嵌套滚动，导入滚动行为
        topBar = { MyAmphibiansTopAppBar(scrollBehavior = scrollBehavior) }//定义标题栏，导入滚动行为
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val amphibiansViewModel: AmphibiansViewModel =
                viewModel(factory = AmphibiansViewModel.Factory)
            HomeScreen(
                amphibiansUiState = amphibiansViewModel.amphibiansUiState,
                retryAction = amphibiansViewModel::getAmphibians,
                modifier = Modifier.fillMaxSize(),
                contentPadding = it
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAmphibiansTopAppBar(
    scrollBehavior: TopAppBarScrollBehavior,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        scrollBehavior = scrollBehavior, //滚动行为
        modifier = modifier,
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    )
}