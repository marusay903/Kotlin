package com.example.project_kozlova.ui.theme.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import  androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import  androidx.compose.runtime.setValue

@Composable
fun TodoCard(modifier: Modifier = Modifier) {
   var isChecked by remember { mutableStateOf(true) }
        Card(modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xffFFFFFF),
            ),
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sales",
                    style =
                        MaterialTheme.typography.bodyLarge,
                    color=Color(0xff242424)
                )
                Switch(checked = isChecked, onCheckedChange = {isChecked=it},
                    colors= SwitchDefaults.colors(checkedThumbColor = Color(0xffFFFFFF),
                        checkedTrackColor = Color(0xff27AE60F),))
            }
        }
    }



@Preview
@Composable
private fun TodoCardPreview () {
Column(modifier = Modifier.padding(16.dp)){
    TodoCard()
}
}