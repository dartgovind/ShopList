package com.example.shoplist.presentation.onboarding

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
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.presentation.onboarding.util.Bottom
import com.example.shoplist.presentation.onboarding.util.BoxMain
import com.example.shoplist.presentation.onboarding.util.Top
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.ui.theme.Gray
import com.example.shoplist.ui.theme.LightBlack


@Composable
fun Onboarding2(navHostController: NavHostController) {
    Scaffold(topBar = { Top(navHostController) }) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(color = Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            BoxMain(icon = Icons.Default.Whatsapp)
            Spacer(Modifier.height(30.dp))
            Text(
                "Share via WhatsApp",
                fontSize = 30.sp,
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(30.dp))
            Text(
                "Share lists instantly with family and reuse\nthem anytime you need",
                fontSize = 18.sp,
                color = LightBlack,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(60.dp))
            Dot2()
            Spacer(Modifier.height(35.dp))
            Bottom("Next", onClick = {
                navHostController.navigate(Routes.Onboarding3)
            })

        }
    }
}
//------------3 Dot------------------------
@Composable
fun Dot2() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,

        ) {
        Box(modifier = Modifier.size(12.dp).background(color = Gray, shape = CircleShape))
        Box(modifier = Modifier.height(10.dp).width(40.dp).background(color = BodyColor, shape = RoundedCornerShape(40.dp)))
        Box(modifier = Modifier.size(12.dp).background(color = Gray, shape = CircleShape))
    }
}