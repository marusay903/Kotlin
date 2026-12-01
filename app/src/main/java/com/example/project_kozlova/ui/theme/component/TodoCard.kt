package com.example.project_kozlova.ui.theme.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project_kozlova.data.Todo

@Composable
fun TodoCard(
    todo: Todo,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 54.dp)
            .shadow(
                elevation = 12.dp, // Адаптация Blur 40 / Y 2 из Figma
                shape = RoundedCornerShape(4.dp),
                ambientColor = Color(0xFF8A959E).copy(alpha = 0.2f),
                spotColor = Color(0xFF8A959E).copy(alpha = 0.2f)
            )
            .background(
                color = Color(0xFFFFFFFF),
                shape = RoundedCornerShape(4.dp)
            )
            .padding(
                start = 15.dp, // Left: 14.76px
                end = 12.dp,   // 309 - 260.11 - 36.9 = 11.99px
                top = 15.dp,
                bottom = 15.dp
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = todo.todo,
            color = Color(0xFF242424),
            fontSize = 16.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.SemiBold, // Weight: 600
            // Если в проект добавлен шрифт Nunito Sans, раскомментируйте строку ниже:
            // fontFamily = NunitoSansFamily,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp)
        )

        SwitchTodo(
            checked = todo.completed,
            onCheckedChange = onCheckedChange
        )
    }
}
@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun TodoCardPreview() {
    val isCompleted = remember { androidx.compose.runtime.mutableStateOf(true) }
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.padding(16.dp)
    ) {
        TodoCard(
            todo = Todo(
                id = "1",
                todo = "Sales",
                completed = isCompleted.value
            ),
            onCheckedChange = { isCompleted.value = it }
        )
    }
}
