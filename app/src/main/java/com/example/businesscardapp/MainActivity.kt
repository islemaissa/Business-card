package com.example.businesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardapp.ui.theme.BusinessCardAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD4E5D6)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileSection()
        }
        ContactSection()
    }
}

@Composable
fun ProfileSection() {
    val image = painterResource(id = R.drawable.android_logo)
    Image(
        painter = image,
        contentDescription = "Logo Android",
        modifier = Modifier
            .size(120.dp)
            .background(Color(0xFF073042))
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = "Jennifer Doe",
        fontSize = 50.sp,

        color = Color.Black,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = "Android Developer Extraordinaire",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF006400),
        letterSpacing = 2.sp
    )
}

@Composable
fun ContactSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {



        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 72.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Phone",
                tint = Color(0xFF006400)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "+11 (123) 444 555 666",
                fontSize = 18.sp,
                color = Color.Black)
        }

        


        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 72.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share",
                tint = Color(0xFF006400)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "@AndroidDev",
                fontSize = 18.sp,
                color = Color.Black
            )
        }


        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 72.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Email",
                tint = Color(0xFF006400)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "jen.doe@android.com",
                fontSize = 18.sp,
                color = Color.Black
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardAppTheme {
        BusinessCard()
    }
}