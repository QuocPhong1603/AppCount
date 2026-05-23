package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                mainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun mainScreen()
{
    var count by remember { mutableStateOf(0) }
    Scaffold (
        topBar = {
            TopAppBar(
                title
                = {
                    Text(modifier = Modifier.fillMaxWidth(),
                        text = "Bộ đếm",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 30.sp,
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3),
                    titleContentColor = Color.White
                )
            )
        }
    )
    {
        Column (modifier = Modifier.padding(it).fillMaxSize()){
            Text(modifier = Modifier.padding(top=120.dp).fillMaxWidth(),
                text = count.toString(),
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                fontSize = 150.sp,
                textAlign = TextAlign.Center
            )
            Row (modifier = Modifier.padding(50.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier.padding(20.dp),
                    onClick = { count = count + 1 },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )
                ){
                    Icon(
                        modifier = Modifier.size(30.dp),
                        imageVector = androidx.compose.material.icons.Icons.Filled.Add,
                        contentDescription = "Add"
                    )
                }
                Button(
                    modifier = Modifier.padding(20.dp),
                    onClick = { count = 0 },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )) {
                    Text(
                        text = "Reset",
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}