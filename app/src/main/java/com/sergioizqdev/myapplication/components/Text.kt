package com.sergioizqdev.myapplication.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

@Composable
fun MyTexts(modifier: Modifier) {
    Column(modifier) {
        Text(text = "Pito")
        Text(text = "Ej2", color = Color.Red)
        Text(text = "Pepe", fontSize = 25.sp)
        Text(text = "Cursive", fontStyle = FontStyle.Italic)
        Text("Fontweight", fontWeight = FontWeight.Bold)
        Text("LetterSpace", letterSpacing = 25.sp)
        Text("TextDecoration", textDecoration = TextDecoration.Underline)
        Text(
            "TextDecoration", textDecoration = TextDecoration.Underline + TextDecoration.LineThrough
        )
        Text(
            "Align",
            modifier= Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}