package com.example.kotlin_vuz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigationevent.NavigationEventInfo
import com.example.kotlin_vuz.ui.theme.AlbertSans
import com.example.kotlin_vuz.ui.theme.Kotlin_VUZTheme
import com.example.kotlin_vuz.ui.theme.ScienceGothic

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin_VUZTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListSample(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Card(
    @DrawableRes val imageResource: Int,
    val title: String,
    val content: String

)

val cardList = listOf(
    Card(R.drawable.cat1, "vitalik", "maloy vitalik"),
    Card(R.drawable.cat2, "Kitten", "Oh potato only you understand me"),
    Card(R.drawable.cat3, "Musya", "Oh Musya ti kuda"),
    Card(R.drawable.cat4, "Mr. Denis", "Aura"),
    Card(R.drawable.cat5, "Gentleman", "Hello. Wanna offer you a job"),
    Card(R.drawable.cat6, "CatLove", "Meow"),
    Card(R.drawable.cat1, "vitalik", "maloy vitalik"),
    Card(R.drawable.cat2, "Kitten", "Oh potato only you understand me")
)

@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier
        .background(color = Color.White)
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        items(items = cardList) { item ->
            Card(modifier = Modifier
                .size(360.dp, 128.dp),
                colors = CardDefaults.cardColors(Color.White)
            ){
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(R.drawable.dialog),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(item.imageResource),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(16.dp)
                                .size(72.dp)
                        )
                        Column(modifier = Modifier.height(72.dp)) {
                            Text(
                                text = item.title,
                                fontSize = 16.sp,
                                fontFamily = ScienceGothic
                            )
                            Text(
                                text = item.content,
                                fontSize = 14.sp,
                                fontFamily = AlbertSans
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Kotlin_VUZTheme {
        ListSample()
    }
}
