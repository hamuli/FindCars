package com.example.findcares

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.findcares.cars.DataVisualization
import com.example.findcares.cars.DataList
import com.example.findcares.ui.theme.FindCaresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FindCaresTheme {
                // ✅ Show 2 images per row
                AffirmationApp ()
            }
        }
    }
}

@Composable
fun AffirmationApp (){
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection),
            ),
    ){
        CarGrid(dataList = DataList.cars())

    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CarGrid(dataList: List<DataVisualization>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // ✅ 2 images per row
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp)
    ) {
        items(dataList) { car ->
            Takedata(dataList = car)
        }
    }
}

@Composable
fun Takedata(dataList: DataVisualization, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(4.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = dataList.imageResourceId),
                contentDescription = stringResource(id = dataList.stringResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),
                contentScale = ContentScale.Crop
            )
            Image(
                painter = painterResource(id = dataList.imageResourceId2),
                contentDescription = "icons",
                modifier = Modifier
                    .padding(start = 8.dp, top = 4.dp)
                    .height(24.dp)
            )
            Text(
                text = LocalContext.current.getString(dataList.stringResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Number : ${increaseNumber()}",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun increaseNumber () : Int {
    return (1..17).random()
}

@Preview(showBackground = true)
@Composable
fun CarPreview() {
    FindCaresTheme {
        CarGrid(dataList = DataList.cars())
    }
}
