package com.example.business_card_4

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.NavigateNext
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.business_card_4.ui.theme.Business_card_4Theme

@Composable
fun ProfileCard(modifier: Modifier = Modifier, profileViewModel: ProfileViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Column(
            modifier = modifier
                .fillMaxWidth(0.8f)
                .clip(RoundedCornerShape(32.dp))
                .background(Color(0xFF1E232A))
                .padding(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.profile_image),
                contentDescription = null,
                modifier = Modifier
                    .size(270.dp)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .align(Alignment.CenterHorizontally),
                alignment = Alignment.TopCenter
            )
            Column(modifier = Modifier.padding(24.dp)) {
                Column {
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically)
                    {
                        Row{
                            Text(
                                text = stringResource(R.string.username),
                                color = Color(0xFFEDEDED),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.SemiBold,
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                modifier = Modifier.align(alignment = Alignment.CenterVertically),
                                tint = Color(0xFF5782FF)
                            )
                        }
                        Text(
                            text = "${profileViewModel.cnt}K subs",
                            color = Color(0xFFEDEDED),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.user_description),
                        color = Color(0xFF8D8D8D),
                        fontSize = 16.sp,
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom
                ) {
                    HastagBox(R.string.hashtag_1)
                    Spacer(modifier = Modifier.width(8.dp))
                    HastagBox(R.string.hashtag_2)
                }
            }
        }
    }
}

@Composable
private fun HastagBox(@StringRes name: Int) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x408D8D8D))
    ) {
        Text(
            text = stringResource(name),
            fontSize = 16.sp,
            color = Color(0xFF8D8D8D),
            modifier = Modifier.padding(
                start = 12.dp,
                top = 4.dp,
                end = 12.dp,
                bottom = 4.dp
            ),
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    profileViewModel: ProfileViewModel = viewModel(),
    onNextClick: () -> Unit
) {
    Box(modifier = modifier
        .fillMaxSize()
        .background(colorResource(R.color.background))
        .padding(16.dp)
    )
    {
        Box(
            modifier = modifier
                .clip(RoundedCornerShape(32.dp)) //скругляем внутренние углы
        ) {
            Image(
                painter = painterResource(R.drawable.profile_background),
                contentDescription = null,
                modifier = Modifier
                    .blur(12.dp)
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            ProfileCard(modifier = Modifier.align(alignment = Alignment.Center))
        }
        FilledIconButton(
            onClick = { profileViewModel.addCount() },
            modifier = Modifier
                .padding(8.dp)
                .size(56.dp)
                .align(alignment = Alignment.BottomEnd),
            shape = CircleShape,
            //filledIconButtonColors лучше писать, так как будет просить укзаать цвета при неактивности кнопки
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = colorResource(R.color.background),
                contentColor = colorResource(R.color.background)
            )
        )
        {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.NavigateNext,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = colorResource(R.color.onSurface)
            )
        }
    }

}

@Preview(showBackground = true, device = "id:pixel_6", showSystemUi = true)
@Composable
fun ProfileCardPreview() {
    Business_card_4Theme {
        ProfileScreen(onNextClick = {})
    }
}