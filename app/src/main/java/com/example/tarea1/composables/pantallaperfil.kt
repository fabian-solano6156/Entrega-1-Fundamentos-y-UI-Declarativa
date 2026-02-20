package com.example.tarea1.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarea1.R

@Composable
fun pantallaperfil(){

}

@Preview
@Composable
fun pantallaperfilpreview(){
    pantallaperfil()
    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,

    ){
        Box(
            modifier = Modifier.weight(weight = 1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.gato),
                contentDescription = "imagen de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(150.dp).clip(CircleShape)
            )
        }
        Box(
            modifier = Modifier.weight(weight = 1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            Text(
                "Fabian",
                    fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )


        }
    }
}
