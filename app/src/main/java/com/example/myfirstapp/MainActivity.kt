package com.example.myfirstapp

import android.os.Bundle
import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

data class GKQuestion(
    val question: String,
    val answer: String
)

data class Chapter(
    val number: Int,
    val title: String,
    val questions: List<GKQuestion>
)

@Composable
fun GKMasterApp() {

    val chapters = listOf(

        Chapter(1, "General Knowledge", listOf(
            GKQuestion("What is the capital of Nepal?", "Kathmandu काठमाडौं"),
            GKQuestion("What is the national flower of Nepal?", "Rhododendron"),
            GKQuestion("What is the national animal of Nepal?", "Cow"),
            GKQuestion("What is the currency of Nepal?", "Nepalese Rupee"),
            GKQuestion("Which is the largest ocean?", "Pacific Ocean"),
            GKQuestion("How many continents are there?", "Seven"),
            GKQuestion("Which planet is known as the Red Planet?", "Mars"),
            GKQuestion("What is the largest mammal?", "Blue Whale"),
            GKQuestion("Which country is known as the Land of the Rising Sun?", "Japan"),
            GKQuestion("What is the national bird of Nepal?", "Danphe")
        )),

        Chapter(2, "History", listOf(
            GKQuestion("Who was the first President of Nepal?", "Ram Baran Yadav"),
            GKQuestion("When was the United Nations established?", "1945"),
            GKQuestion("Who discovered America in 1492?", "Christopher Columbus"),
            GKQuestion("Who was the first man to walk on the Moon?", "Neil Armstrong"),
            GKQuestion("Where did the Industrial Revolution begin?", "Great Britain"),
            GKQuestion("Who was known as the Iron Man of India?", "Sardar Vallabhbhai Patel"),
            GKQuestion("Who founded the Maurya Empire?", "Chandragupta Maurya"),
            GKQuestion("When did World War II end?", "1945"),
            GKQuestion("Who was the first Prime Minister of Nepal?", "Bhimsen Thapa"),
            GKQuestion("Which ancient civilization developed in Egypt?", "Ancient Egyptian Civilization")
        )),

        Chapter(3, "Geography", listOf(
            GKQuestion("Which is the highest mountain in the world?", "Mount Everest"),
            GKQuestion("Which is the largest continent?", "Asia"),
            GKQuestion("Which is the smallest continent?", "Australia"),
            GKQuestion("Which is the longest river in the world?", "Nile River"),
            GKQuestion("Which is the largest desert in the world?", "Antarctica"),
            GKQuestion("What is the capital of Japan?", "Tokyo"),
            GKQuestion("How many oceans are there?", "Five"),
            GKQuestion("Which country has the largest population?", "India"),
            GKQuestion("Which is the deepest ocean?", "Pacific Ocean"),
            GKQuestion("On which continent is Nepal located?", "Asia")
        )),

        Chapter(4, "Science", listOf(
            GKQuestion("What is the chemical symbol for water?", "H2O"),
            GKQuestion("Which gas do plants absorb?", "Carbon dioxide"),
            GKQuestion("What is the center of an atom called?", "Nucleus"),
            GKQuestion("Which planet is closest to the Sun?", "Mercury"),
            GKQuestion("What is the human body's largest organ?", "Skin"),
            GKQuestion("How many bones are in an adult human body?", "206"),
            GKQuestion("Which vitamin is produced by sunlight exposure?", "Vitamin D"),
            GKQuestion("What is the boiling point of water at sea level?", "100°C"),
            GKQuestion("Which organ pumps blood?", "Heart"),
            GKQuestion("What force pulls objects toward Earth?", "Gravity")
        )),

        Chapter(5, "Current Affairs", listOf(
            GKQuestion("Where is the headquarters of the United Nations?", "New York, USA"),
            GKQuestion("Where is the headquarters of WHO?", "Geneva, Switzerland"),
            GKQuestion("Where is the headquarters of UNESCO?", "Paris, France"),
            GKQuestion("How many Sustainable Development Goals are there?", "17"),
            GKQuestion("Which organization publishes the World Economic Outlook?", "IMF"),
            GKQuestion("What does SAARC stand for?", "South Asian Association for Regional Cooperation"),
            GKQuestion("Where is the headquarters of the World Bank?", "Washington, D.C."),
            GKQuestion("Which organization manages international civil aviation standards?", "ICAO"),
            GKQuestion("What does GDP stand for?", "Gross Domestic Product"),
            GKQuestion("Where is the headquarters of the Asian Development Bank?", "Manila, Philippines")
        ))
    )

    var selectedChapter by remember {
        mutableStateOf<Chapter?>(null)
    }
    val activity = LocalContext.current as? Activity
    BackHandler {
        if (selectedChapter != null) {
            selectedChapter = null
            } else {
            activity?.finish()
            }
        }
    
    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF3F6FB)
        ) {

            if (selectedChapter == null) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {

                    Text(
                        "Laxman's GK",
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF17365D)
                    )

                    Text(
                        "General Knowledge Learning App",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        "Choose Your Chapter",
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
                                        selectedChapter = chapter
                                    },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {

                                Row(
                                    modifier = Modifier.padding(18.dp),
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
                                            "${chapter.number}",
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
                                            chapter.title,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Text(
                                            "${chapter.questions.size} Questions",
                                            color = Color.Gray,
                                            fontSize = 13.sp
                                        )
                                    }

                                    Text(
                                        "›",
                                        fontSize = 28.sp,
                                        color = Color(0xFF17365D)
                                    )
                                }
                            }
                        }
                    }
                }

            } else {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {

                    TextButton(
                        onClick = {
                            selectedChapter = null
                        }
                    ) {
                        Text("Back")
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        selectedChapter!!.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF17365D)
                    )

                    Text(
                        "10 General Knowledge Questions",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        items(selectedChapter!!.questions) { question ->

                            QuestionCard(question)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuestionCard(question: GKQuestion) {

    val showAnswer = remember(question) {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                question.question,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
                ) {
                Button(
                    onClick = {
                        showAnswer.value = !showAnswer.value
                        },
                    modifier = Modifier.wrapContentWidth(),
                    contentPadding = PaddingValues(
                        horizontal = 12.dp,
                        vertical = 4.dp
                        ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFADD8E6),
                        contentColor = Color(0xFF17365D)
                        )
                    ) {
                    Text(
                        if (showAnswer.value) "Hide"
                        else "Answer",
                        fontSize = 12.sp
                        )
                    }
                }

            if (showAnswer.value) {

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "${question.answer}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF16834A)
                )
            }
        }
    }
}

