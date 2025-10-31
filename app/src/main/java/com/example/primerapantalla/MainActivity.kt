package com.example.primerapantalla

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.primerapantalla.ui.theme.PrimeraPantallaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeraPantallaTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(modifer: Modifier = Modifier){
    Scaffold(modifier = Modifier.fillMaxSize()){ innerPadding ->
        PrimeraPantalla(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun PrimeraPantalla(modifier: Modifier = Modifier){
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp)
    ){
        Image(
            painter = painterResource(id = R.drawable.img),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Jetpack Compose tutorial",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Jetpack Compose is a modern toolkit for building native Android UI. " +
                    "Compose simplifies and accelerates UI development on Android with less " +
                    "code, powerful tools, and intuitive Kotlin APIs.",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "In this tutorial, you build a simple UI component with declarative functions." +
                    "You call Compose functions to say what elements you want and the " +
                    "Compose compiler does the rest." +
                    "Compose is built around Composable functions. These functions let you define your app's UI " +
                    "programmatically because they let you describe how it should look and provide data " +
                    "dependencies, rather than focus on the process of the UI's construction, such as " +
                    "initializing an element and then attaching it to a parent." +
                    "To create a Composable function, you add the @Composable annotation to the function name.",
            fontSize = 16.sp
        )
    }
}


@Composable
fun SegundaPantalla(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .fillMaxSize(),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.okey),
            contentDescription = null,
            modifier = modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "All tasks completed",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Nice work!",
            fontSize = 16.sp
        )
    }
}


@Preview(showBackground = true)
@Composable
fun DisplayContentPreview() {
    PrimeraPantallaTheme {
        SegundaPantalla();
    }
}