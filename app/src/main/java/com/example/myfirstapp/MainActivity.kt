
package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GKMasterApp()
        }
    }
}

data class Chapter(
    val number: Int,
    val title: String,
    val questions: Int
)

@Composable
fun GKMasterApp() {

    val chapters = listOf(
        Chapter(1, "General Knowledge", 10),
        Chapter(2, "History", 10),
        Chapter(3, "Geography", 10),
        Chapter(4, "Science", 10),
        Chapter(5, "Current Affairs", 10)
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF3F6FB)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {

                Text(
                    text = "GK MASTER",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF17365D)
                )

                Text(
                    text = "General Knowledge Learning App",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "Choose Your Chapter",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(chapters) { chapter ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    // Chapter navigation comes in Lesson 4
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Box(
                                    modifier = Modifier
                                        .size(45.dp)
                                        .background(
                                            Color(0xFFE2EDFF),
                                            RoundedCornerShape(12.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${chapter.number}",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF17365D)
                                    )
                                }

                                Spacer(modifier = Modifier.width(15.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = chapter.title,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Text(
                                        text = "${chapter.questions} Questions",
                                        fontSize = 13.sp,
                                        color = Color.Gray
                                    )
                                }

                                Text(
                                    text = "›",
                                    fontSize = 28.sp,
                                    color = Color(0xFF17365D)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
