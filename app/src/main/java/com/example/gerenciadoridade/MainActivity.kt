package com.example.gerenciadoridade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.FontScaling
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gerenciadoridade.ui.theme.GerenciadorIdadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GerenciadorIdadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AgeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AgeScreen(modifier: Modifier = Modifier) {
    // Inicio da Tela
    Column(
        modifier = modifier
            .background(Color.White)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        var idade by remember {
            mutableStateOf(0)
        }
        var faixaEtaria by remember {
            mutableStateOf("")
        }
        if(idade < 18){
           faixaEtaria = "MENOR"
        } else {
            faixaEtaria = "MAIOR"
        }
        Row(

        ) {
            Text(text = "Qual é a sua idade?",
                fontSize = 20.sp,
                color = Color(0,0,255)
            )
        }
        Row(

        ) {
            Text(
                text = "Aperte os botões para informar a sua idade"
            )
        }
        Row(

        ) {
            Text(
                text = "$idade",
                fontSize = 60.sp,
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    if (idade == 0){
                        idade = 0
                    } else {
                        idade = idade - 1
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(topEnd = 10.dp, topStart = 10.dp, bottomStart = 10.dp, bottomEnd = 10.dp)
            ) {
              Text(
                  text = "-",
                  fontSize = 40.sp,
                  color = Color.White

              )
            }
            Button(
                onClick = {
                    if (idade == 180){
                        idade = 180
                    } else {
                        idade = idade + 1
                    }

                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(topEnd = 10.dp, topStart = 10.dp, bottomStart = 10.dp, bottomEnd = 10.dp)
            ) {
                Text(
                    text = "+",
                    fontSize = 40.sp,
                    color = Color.White
                )
            }
        }
        Row(

        ) {
            Text(
                text = "Você é $faixaEtaria de idade",
                fontSize = 20.sp,
                color = Color(0,0,255)
            )
        }
    }
}
