package com.example.business_card_4

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.business_card_4.ui.theme.Business_card_4Theme

data class Task(val title: String, val tag: String, val done: Boolean)

private val tasks = listOf(
    Task("Read 20 pages of a book", "Study", false),
    Task("Drink 2 liters of water", "Health", true),
    Task("Go for a walk", "Health", false),
    Task("Finish the project draft", "Work", false),
    Task("Plan next week", "Personal", false),
    Task("Clean your desk", "Home", true),
)

@Composable
fun HomeScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val doneCount = tasks.count { it.done }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF161A20))
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.profile_image),
                contentDescription = null,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .clickable { onBackClick() }     // переход
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = stringResource(R.string.username),
                    color = colorResource(R.color.onSurface),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(colorResource(R.color.primary))
                .padding(20.dp)
        ) {
            Text(
                text = "Progress",
                color = colorResource(R.color.onSurface)
            )
            Text(
                "$doneCount / ${tasks.size}",
                color = colorResource(R.color.onSurface),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { doneCount / tasks.size.toFloat() },
                color = colorResource(R.color.onSurface),
                trackColor = colorResource(R.color.secondary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            ){
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Список задач
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(tasks) { task -> TaskItem(task) }
        }
    }
}

@Composable
private fun TaskItem(task: Task) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF232932))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = task.done, onCheckedChange = null)
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = task.title,
                color = Color(0xFFEDEDED),
                textDecoration = if (task.done)
                    TextDecoration.LineThrough
                else null
            )
            Text(task.tag, color = Color(0xFF8D8D8D), fontSize = 14.sp)
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_6", showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    Business_card_4Theme {
        HomeScreen(onBackClick = {})
    }
}