package com.example.shoplist.presentation.home.Component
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoplist.ui.theme.LightBlack


@Composable
fun ShowRecentLists(){
    Text(
        text = "Recent Lists",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
    )
    Column {
        for (item in list) {
            RecentLists(item.name, item.date, {})

        }
    }
}

@Composable
fun RecentLists(
    title: String,
    date: String,
    onClick: () -> Unit = {}
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(20.dp),
                    ambientColor = Color.Black.copy(alpha = 0.08f),
                    spotColor = Color.Black.copy(alpha = 0.15f)
                )
                .background(Color.White, RoundedCornerShape(20.dp))
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color(0xFFE8FFF3), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.List,
                            contentDescription = null,
                            tint = Color(0xFF2ECC71)
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column {
                        Text(
                            text = title,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                        Text(
                            text = date,
                            fontSize = 13.sp,
                            color = LightBlack
                        )
                    }
                }

                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = Color(0xFF2ECC71),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }

    Spacer(Modifier.padding(vertical = 7.dp))
}

data class RecentItem(val name: String, val date: String)

val list = listOf(
    RecentItem("Party Shopping", "2024-01-10"),
    RecentItem("Grocery", "2024-01-08"),
    RecentItem("Office Items", "2024-01-05"),
    RecentItem("Party Shopping", "2024-01-10"),
    RecentItem("Grocery", "2024-01-08"),
    RecentItem("Office Items", "2024-01-05"),
    RecentItem("Party Shopping", "2024-01-10"),
    RecentItem("Grocery", "2024-01-08"),
    RecentItem("Office Items", "2024-01-05"),
    RecentItem("Party Shopping", "2024-01-10"),
    RecentItem("Grocery", "2024-01-08"),
    RecentItem("Office Items", "2024-01-05"),

    )
