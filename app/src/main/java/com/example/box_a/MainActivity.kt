package com.example.box_a

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.box_a.ui.theme.Box_ATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun Screen() {
    // widgetlarni ustma-ust tashlidi
    // widgetlarni joylashuvini aniqlaydi
    // width bilan height o'rab oladi
    // padding -> ichki tomonga qisish
    // margin -> tashqi tomondan qisish
    // border -> chegara to'siq
    Box(
        modifier = Modifier.fillMaxSize(),
        // ichidagi barcha bolalar uchun ishlaydi
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .background(Color.Yellow)
                .border(
                    2.dp, Color.LightGray, RoundedCornerShape(16.dp)
                )
                .padding(10.dp), Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .width(150.dp)
                    .height(150.dp)
                    .background(Color.DarkGray)
                    .border(
                        2.dp, Color.Black, RoundedCornerShape(16.dp)
                    )
                    .padding(10.dp),
                Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(100.dp)
                        .height(100.dp)
                        .background(Color.LightGray)
                        .border(
                            2.dp, Color.LightGray, RoundedCornerShape(16.dp)
                        )
                        .padding(10.dp),
                    Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(50.dp)
                            .background(Color.Red)
                            .border(
                                2.dp, Color.LightGray, RoundedCornerShape(16.dp)
                            )
                            .padding(10.dp), Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(10.dp)
                                .height(10.dp)
                                .background(Color.Blue)
                        ) {}
                    }
                }

            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun ScreenShow() {
    Screen()
}