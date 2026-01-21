package com.example.shoplist.presentation.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.ui.theme.OffWhiteColor
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(
    navHostController: NavHostController,
    isLoading: Boolean,
    onFinish:()->Unit) {

    LaunchedEffect(isLoading) {
        if(isLoading){
            delay(4000)
            navHostController.navigate(Routes.OnboardingPager) {
                popUpTo(Routes.SplashScreen) { inclusive = true }
            }

        }
        else{
            delay(4000)
            onFinish()
        }

    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BodyColor),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //---------Shopping Card Box------------------
        BouncingAnimation {
            CardImage()
        }
        Spacer(Modifier.height(70.dp))
        //----------ShoppingList Text-------------------
        Text("ShopList", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Spacer(Modifier.height(15.dp))
        //----------About-------------------
        Text(
            "Smart Shopping Assistant",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = OffWhiteColor
        )
        Spacer(Modifier.height(50.dp))
        //Loading 3 Dots
        DotsLoadingAnimation()
        //--------Button Get Started-----------------
        Spacer(Modifier.height(50.dp))
        GetStarted({
            navHostController.navigate(Routes.OnboardingPager)
        })

    }
}




//-------------Bouncing Animation--------------------------
@Composable
fun BouncingAnimation(content: @Composable () -> Unit) {

    var moveDown by remember { mutableStateOf(false) }

    val offsetY by animateDpAsState(
        targetValue = if (moveDown) 35.dp else (-10).dp, animationSpec = tween(
            durationMillis = 600, easing = FastOutSlowInEasing
        ), label = "bounce"
    )

    LaunchedEffect(Unit) {
        while (true) {
            moveDown = !moveDown
            delay(600)
        }
    }

    Box(
        modifier = Modifier.offset(y = offsetY)
    ) {
        content()
    }
}


//------------Shopping Card Box(UI)----------------------------
@Preview(showBackground = true)
@Composable
fun CardImage() {
    Box(
        modifier = Modifier
            .size(140.dp)
            .background(color = Color.White, shape = RoundedCornerShape(20)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Default.ShoppingCart,
            contentDescription = "Shopping Cart",
            tint = BodyColor,
            modifier = Modifier.size(90.dp)
        )
    }
}


//----------Loading Animation-------------------------------
@Composable
fun DotsLoadingAnimation(
    dotColor: Color = Color.White,
    dotSize: Dp = 10.dp,
    space: Dp = 8.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "dots")

    val scale1 by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot1"
    )

    val scale2 by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, delayMillis = 150),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot2"
    )

    val scale3 by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, delayMillis = 300),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot3"
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(space),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Dot(dotColor, dotSize, scale1)
        Dot(dotColor, dotSize, scale2)
        Dot(dotColor, dotSize, scale3)
    }
}

//---------Show 3 Dots(UI)--------------------------------------
@Composable
private fun Dot(color: Color, size: Dp, scale: Float) {
    Box(
        modifier = Modifier
            .size(size)
            .scale(scale)
            .background(color, CircleShape)
    )
}

//--------Button Get Started-----------------------------------
@Composable
fun GetStarted(onClick:()-> Unit) {
    Box(
        modifier = Modifier
            .height(50.dp)
            .width(170.dp)
            .clickable{
                onClick()
            }
            .background(color = Color.White, shape = RoundedCornerShape(30.dp))
        , contentAlignment = Alignment.Center
    ){
        Text("Next", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = BodyColor)
    }
}
