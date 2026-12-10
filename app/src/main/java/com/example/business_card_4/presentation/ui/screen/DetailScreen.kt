package com.example.business_card_4.presentation.ui.screen

import android.content.res.Configuration
import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.NavigateBefore
import androidx.compose.material.icons.automirrored.rounded.NavigateNext
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.business_card_4.R
import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.presentation.viewmodel.TodoDetailViewModel
import com.example.business_card_4.presentation.viewmodel.TodoViewModel
import com.example.business_card_4.ui.theme.Business_card_4Theme

@Composable
fun DetailScreen(
    onBackClick: () -> Unit,
    todoDetailViewModel: TodoDetailViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {

    val state by todoDetailViewModel.todo.collectAsState() //экран будет автоматически обновляться при изменении данных

    val configuration = LocalConfiguration.current

    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    var taskSizeOccupancy = 1f
    if (!isLandscape)
        taskSizeOccupancy = 0.5f


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF161A20))
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.NavigateBefore,
            contentDescription = null,
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colorResource(R.color.background))
                .clickable{ onBackClick() },
            tint = colorResource(R.color.onSurface)
        )
        Spacer(modifier = Modifier.padding(12.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(taskSizeOccupancy)
                .clip(RoundedCornerShape(20.dp))
                .background(colorResource(R.color.background))
                .padding(12.dp)
        )
        {
            Text(
                text = state.title,
                color = colorResource(R.color.onSurface),
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp)
            )
            Text(
                text = "Описание: ${state.description}",
                color = colorResource(R.color.onSurfaceVariant),
                fontSize = 18.sp,
                modifier = Modifier.padding(12.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = if (state.isCompleted) "Задание выполнено"
                else "Задание не выполнено",
                color = if (state.isCompleted) colorResource(R.color.primary)
                else colorResource(R.color.error),
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 16.dp)
                    .align(Alignment.End),


            )
        }
    }
}