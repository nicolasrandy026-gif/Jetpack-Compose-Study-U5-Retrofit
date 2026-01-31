package com.jetpackcomposeexecise.myamphibians.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.jetpackcomposeexecise.myamphibians.R
import com.jetpackcomposeexecise.myamphibians.model.Amphibian
import com.jetpackcomposeexecise.myamphibians.ui.theme.MyAmphibiansTheme

//主界面：根据UI state显示不同的内容
@Composable
fun HomeScreen(
    amphibiansUiState: AmphibiansUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    when (amphibiansUiState) {
        is AmphibiansUiState.Loading -> LoadingScreen(modifier)
        is AmphibiansUiState.Success -> AmphibiansGridScreen(
            amphibians = amphibiansUiState.amphibians,
            modifier = modifier,
            contentPadding = contentPadding
        )

        is AmphibiansUiState.Error -> ErrorScreen(retryAction, modifier)
    }
}

//子界面：加载中
@Composable
fun LoadingScreen(modifier: Modifier) {
    Image(
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier.size(200.dp)
    )
}

//子界面：加载错误
@Composable
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_connection_error),
            contentDescription = ""
        )
        Text(
            text = stringResource(R.string.loading_failed),
            modifier = Modifier.padding(16.dp)
        )
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}

//子界面：加载成功
@Composable
fun AmphibiansGridScreen(
    amphibians: List<Amphibian>,
    modifier: Modifier,
    contentPadding: PaddingValues
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding, //底部留白边距
        verticalArrangement = Arrangement.spacedBy(24.dp) //项目垂直间距
    ) {
        items(
            items = amphibians, //数据源列表
            key = { amphibian -> amphibian.name } //唯一键：替换数组的索引，提升性能、记录状态
        )
        { amphibian -> AmphibianCard(amphibian = amphibian) } //设置Column中的子项
    }
}

//子组件：card
@Composable
fun AmphibianCard(
    amphibian: Amphibian,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Text( //Card的标题
            text = stringResource(R.string.Amphibian_title, amphibian.name, amphibian.type),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleLarge, //字型
            fontWeight = FontWeight.Bold, //文本加粗
            color = MaterialTheme.colorScheme.onSurface, //文本颜色
            textAlign = TextAlign.Start, //文本对其方式：居左
            //maxLines = 1,    //最大行数
            softWrap = true  //是否允许自动换行
        )
        AsyncImage( //Card的图片
            model = ImageRequest.Builder(context = LocalContext.current) //传入上下文，创建加载任务
                .data(amphibian.imgSrc)  //加载数据来源：图片Url
                .crossfade(true) //淡入淡出效果
                .build(),
            error = painterResource(R.drawable.ic_connection_error), //加载失败图片
            placeholder = painterResource(R.drawable.loading_img), //加载中图片
            contentDescription = stringResource(R.string.Amphibian_photo),
            contentScale = ContentScale.FillWidth, //图片裁剪方式：等比例填满宽度
            modifier = Modifier.fillMaxWidth()
        )
        Text( //Card的正文
            text = amphibian.description,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

//预览
@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview(){
    MyAmphibiansTheme {
        LoadingScreen(
            Modifier
                .fillMaxSize()
                .size(200.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview() {
    MyAmphibiansTheme {
        ErrorScreen({}, Modifier.fillMaxSize())
    }
}
@Preview(showBackground = true)
@Composable
fun AmphibiansGridScreenPreview() {
    MyAmphibiansTheme {
        val mockData = List(10) {
            Amphibian(
                "Lorem Ipsum - $it",
                "$it",
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do" +
                        " eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad" +
                        " minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip" +
                        " ex ea commodo consequat.",
                imgSrc = ""
            )
        }
        AmphibiansGridScreen(
            mockData,
            Modifier.fillMaxSize(),
            contentPadding =PaddingValues(0.dp)
        )
    }
}


