package com.example.shoplist.presentation.home.Component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoplist.domain.model.ShoppingList
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.ui.theme.backgroundColor

//---------------Progress Par Box------------------``
@Composable//            Only One Shopping Details
fun ListDetail(list: ShoppingList) {

    val completed = list.items.count { it.isChecked }
    val total = list.items.size
    val progress = if (total > 0) {
        completed.toFloat() / total
    } else 0f

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(12.dp, RoundedCornerShape(24.dp))
            .background(backgroundColor, RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {

        // -------- HEADER --------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(list.title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
                Text(list.date, fontSize = 13.sp, color = Color.Gray)
            }

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(Color(0xFFE9FFF3), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Share,
                    contentDescription = null,
                    tint = BodyColor
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // -------- PROGRESS --------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Progress", color = Color.Black)
            Text(
                "$completed/$total items",
                color = BodyColor,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = progress,
            color = BodyColor,
            trackColor = Color.LightGray.copy(alpha = 0.4f),
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
        )

        Spacer(Modifier.height(20.dp))

        // -------- ACTION --------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(BodyColor, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "View List",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}