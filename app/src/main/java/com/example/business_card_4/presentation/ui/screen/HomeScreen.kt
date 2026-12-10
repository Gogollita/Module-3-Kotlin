package com.example.business_card_4.presentation.ui.screen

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.business_card_4.R
import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.presentation.viewmodel.TodoViewModel
import com.example.business_card_4.ui.theme.Business_card_4Theme
import com.example.business_card_4.ui.theme.background

@Composable
fun HomeScreen(
    onNextClick: (Int) -> Unit,
    todoViewModel: TodoViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {

    val state by todoViewModel.todos.collectAsState() //экран будет автоматически обновляться при изменении данных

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
                    .clip(CircleShape)   // переход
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
                "${state.doneCount} / ${state.todos.size}",
                color = colorResource(R.color.onSurface),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = {
                    if (state.todos.isNotEmpty()) {
                        state.doneCount.toFloat() / state.todos.size.toFloat()
                    } else {
                        0f
                    }
                },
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
            items(items = state.todos, key = {it.id}) { task ->
                TaskItem(task, onToggle = { todoViewModel.toggleTodo(id = task.id) }, onItemClick = { onNextClick(task.id) })
            }
        }
    }
}

@Composable
private fun TaskItem(
    task: TodoItem,
    onToggle: () -> Unit,
    onItemClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colorResource(R.color.background))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = task.isCompleted, onCheckedChange = { onToggle() } )
        Spacer(modifier = Modifier.width(8.dp))
        Column(modifier = Modifier.clickable{ onItemClick(task.id) }) {
            Text(
                text = task.title,
                color = colorResource(R.color.onSurface),
                textDecoration = if (task.isCompleted)
                    TextDecoration.LineThrough
                else TextDecoration.None
            )
            Text(task.description, color = Color(0xFF8D8D8D), fontSize = 14.sp)
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_6", showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    Business_card_4Theme {
        HomeScreen(onNextClick = {})
    }
}