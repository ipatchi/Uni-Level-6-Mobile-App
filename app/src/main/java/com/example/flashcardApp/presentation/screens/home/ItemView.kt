package com.example.flashcardApp.presentation.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ListItemDefaults.contentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardType

@Composable
fun ItemView(index: Int,
             item: Card,
             selected: Boolean,
             onClick: (Int) -> Unit){

    val itemBorder = if (selected) BorderStroke(2.dp, Color.Black) else null
    val chipColours = SuggestionChipDefaults.suggestionChipColors(
        containerColor = item.cardType.color,
        labelColor =  MaterialTheme.colorScheme.onSecondary
    )

    Card(
        onClick = {onClick(index)},
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp, pressedElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),
        border = itemBorder
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            SuggestionChip(
                onClick = {},
                label = { Text(
                    text = "Type: " + item.cardType.displayName(),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )},
                colors = chipColours,
                border = null,
                shape = RoundedCornerShape(8.dp)

            )
            Text(
                text = item.question,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
