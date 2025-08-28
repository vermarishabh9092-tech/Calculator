package com.example.calculatorapp

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
@Composable
fun CALCULATORGRID (navController: NavHostController) {

    Button(
        onClick = { navController.navigate("cgpa") },  // ✅ यही से ले जाएगा
        modifier = Modifier
            .size(width = 160.dp, height = 74.dp)
            .padding(4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.DarkGray,
            contentColor = Color.Green
        )
    ) {
        Text("CGPA", fontSize = 24.sp)
    }
}
