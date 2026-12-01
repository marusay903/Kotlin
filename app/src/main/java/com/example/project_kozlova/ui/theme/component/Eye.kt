package com.example.project_kozlova.ui.theme.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project_kozlova.R
import com.example.project_kozlova.ui.theme.PrimaryBlack

@Composable
fun Eye2(
    isPasswordVisible: Boolean = false,
    onToggleClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val iconRes = if (isPasswordVisible) {
            R.drawable.eye_2
    } else {
        R.drawable.eye_2
    }

    Icon(
        painter = painterResource(id = iconRes),
        contentDescription = "Toggle password visibility",
        tint = PrimaryBlack,
        modifier = modifier
            .size(20.dp)
            .clickable { onToggleClick() }
    )
}

@Preview(showBackground = true)
@Composable
fun Eye2Preview() {
    com.example.project_kozlova.ui.theme.component.Eye2(isPasswordVisible = false)
}