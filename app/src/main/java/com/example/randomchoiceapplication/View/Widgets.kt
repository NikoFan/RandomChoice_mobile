package com.example.randomchoiceapplication.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.randomchoiceapplication.R

object Widgets {

    @Composable
    fun WindowTitle(
        title_text: String
    ){
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text(
                modifier = Modifier
                    .wrapContentSize(),
                text = title_text,
                fontSize = stringResource(R.string.window_title_text_size).toInt().sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                softWrap = true
            )
        }
    }

    @Composable
    fun CardTitleText(
        t_data: String
    ){
        Text(
            modifier = Modifier
                .padding(start = 10.dp,
                    top=10.dp),
            text = t_data,
            fontSize = stringResource(R.string.card_title_text_size).toInt().sp,
            fontWeight = FontWeight.Bold
        )
    }

    @Composable
    fun CardDescriptionText(
        t_data: String
    ){
        Text(
            modifier = Modifier
                .padding(start = 5.dp,
                    bottom = 10.dp),
            text = t_data,
            fontSize = stringResource(R.string.card_under_text_size).toInt().sp,
            fontStyle = FontStyle.Italic
        )
    }
}