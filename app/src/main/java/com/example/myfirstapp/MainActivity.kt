package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GKMasterApp() }
    }
}

data class GKQuestion(val question: String, val answer: String)

data class Topic(val title: String, val questions: List<GKQuestion>)

data class Chapter(val number: Int, val title: String, val topics: List<Topic>)

private val chapters = listOf(
    Chapter(1, "General Knowledge", listOf(
        Topic("Nepal Basics", listOf(
            GKQuestion("What is the capital of Nepal?", "Kathmandu काठमाडौं"),
            GKQuestion("What is the national flower of Nepal?", "Rhododendron"),
            GKQuestion("What is the national animal of Nepal?", "Cow"),
            GKQuestion("What is the currency of Nepal?", "Nepalese Rupee"),
            GKQuestion("What is the national bird of Nepal?", "Danphe")
        )),
        Topic("World Basics", listOf(
            GKQuestion("Which is the largest ocean?", "Pacific Ocean"),
            GKQuestion("How many continents are there?", "Seven"),
            GKQuestion("Which planet is known as the Red Planet?", "Mars"),
            GKQuestion("What is the largest mammal?", "Blue Whale"),
            GKQuestion("Which country is known as the Land of the Rising Sun?", "Japan")
        ))
    )),
    Chapter(2, "History", listOf(
        Topic("Nepal and India", listOf(
            GKQuestion("Who was the first President of Nepal?", "Ram Baran Yadav"),
            GKQuestion("Who was the first Prime Minister (Mukhtiyar) of Nepal?", "Bhimsen Thapa"),
            GKQuestion("Who was known as the Iron Man of India?", "Sardar Vallabhbhai Patel"),
            GKQuestion("Who founded the Maurya Empire?", "Chandragupta Maurya")
        )),
        Topic("World History", listOf(
            GKQuestion("When was the United Nations established?", "1945"),
            GKQuestion("Who discovered America in 1492?", "Christopher Columbus"),
            GKQuestion("Who was the first man to walk on the Moon?", "Neil Armstrong"),
            GKQuestion("Where did the Industrial Revolution begin?", "Great Britain"),
            GKQuestion("When did World War II end?", "1945"),
            GKQuestion("Which ancient civilization developed in Egypt?", "Ancient Egyptian Civilization")
        ))
    )),
    Chapter(3, "Geography", listOf(
        Topic("Land and Water", listOf(
            GKQuestion("Which is the highest mountain in the world?", "Mount Everest"),
            GKQuestion("Which is the longest river in the world?", "Nile River"),
            GKQuestion("Which is the largest hot desert in the world?", "Sahara"),
            GKQuestion("How many oceans are there?", "Five"),
            GKQuestion("Which is the deepest ocean?", "Pacific Ocean")
        )),
        Topic("Continents and Countries", listOf(
            GKQuestion("Which is the largest continent?", "Asia"),
            GKQuestion("Which is the smallest continent?", "Australia"),
            GKQuestion("What is the capital of Japan?", "Tokyo"),
            GKQuestion("Which country has the largest population?", "India"),
            GKQuestion("On which continent is Nepal located?", "Asia")
        ))
    )),
    Chapter(4, "Science", listOf(
        Topic("Life Science", listOf(
            GKQuestion("Which gas do plants absorb?", "Carbon dioxide"),
            GKQuestion("What is the human body's largest organ?", "Skin"),
            GKQuestion("How many bones are in an adult human body?", "206"),
            GKQuestion("Which vitamin is produced by sunlight exposure?", "Vitamin D"),
            GKQuestion("Which organ pumps blood?", "Heart")
        )),
        Topic("Physical Science", listOf(
            GKQuestion("What is the chemical symbol for water?", "H2O"),
            GKQuestion("What is the center of an atom called?", "Nucleus"),
            GKQuestion("Which planet is closest to the Sun?", "Mercury"),
            GKQuestion("What is the boiling point of water at sea level?", "100°C"),
            GKQuestion("What force pulls objects toward Earth?", "Gravity")
        ))
    )),
    Chapter(5, "Current Affairs", listOf(
        Topic("Headquarters", listOf(
            GKQuestion("Where is the headquarters of the United Nations?", "New York, USA"),
            GKQuestion("Where is the headquarters of WHO?", "Geneva, Switzerland"),
            GKQuestion("Where is the headquarters of UNESCO?", "Paris, France"),
            GKQuestion("Where is the headquarters of the World Bank?", "Washington, D.C."),
            GKQuestion("Where is the headquarters of the Asian Development Bank?", "Manila, Philippines")
        )),
        Topic("Organizations and Terms", listOf(
            GKQuestion("How many Sustainable Development Goals are there?", "17"),
            GKQuestion("Which organization publishes the World Economic Outlook?", "IMF"),
            GKQuestion("What does SAARC stand for?", "South Asian Association for Regional Cooperation"),
            GKQuestion("Which organization manages international civil aviation standards?", "ICAO"),
            GKQuestion("What does GDP stand for?", "Gross Domestic Product")
        ))
    ))
)

private val NavyColor = Color(0xFF17365D)
private val BgColor = Color(0xFFF3F6FB)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GKMasterApp() {
    var chapterNumber by rememberSaveable { mutableStateOf<Int?>(null) }
    var topicTitle by rememberSaveable { mutableStateOf<String?>(null) }

    val chapter = chapters.find { it.number == chapterNumber }
    val topic = chapter?.topics?.find { it.title == topicTitle }

    fun goBack() {
        if (topic != null) topicTitle = null else chapterNumber = null
    }

    BackHandler(enabled = chapter != null) { goBack() }

    MaterialTheme {
        Scaffold(
            containerColor = BgColor,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            topic?.title ?: chapter?.title ?: "Laxman's GK",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    navigationIcon = {
                        if (chapter != null) {
                            IconButton(onClick = { goBack() }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = BgColor,
                        titleContentColor = NavyColor,
                        navigationIconContentColor = NavyColor
                    )
                )
            }
        ) { innerPadding ->
            Box(Modifier.padding(innerPadding).fillMaxSize()) {
                when {
                    chapter == null -> ChapterList(onSelect = { chapterNumber = it.number })
                    topic == null -> TopicList(chapter, onSelect = { topicTitle = it.title })
                    else -> QuestionList(topic)
                }
            }
        }
    }
}

@Composable
private fun ListRowCard(
    badge: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(45.dp).background(Color(0xFFE2EDFF), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(badge, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyColor)
            }
            Spacer(Modifier.width(15.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.Gray, fontSize = 13.sp)
            }
            Text("›", fontSize = 28.sp, color = NavyColor)
        }
    }
}

@Composable
private fun ChapterList(onSelect: (Chapter) -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Text("General Knowledge Learning App", color = Color.Gray)
        Spacer(Modifier.height(25.dp))
        Text("Choose Your Chapter", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(15.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(chapters, key = { it.number }) { chapter ->
                val total = chapter.topics.sumOf { it.questions.size }
                ListRowCard(
                    badge = "${chapter.number}",
                    title = chapter.title,
                    subtitle = "${chapter.topics.size} Topics • $total Questions",
                    onClick = { onSelect(chapter) }
                )
            }
        }
    }
}

@Composable
private fun TopicList(chapter: Chapter, onSelect: (Topic) -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Text("Choose a Topic", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(15.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(chapter.topics, key = { it.title }) { topic ->
                ListRowCard(
                    badge = "${chapter.topics.indexOf(topic) + 1}",
                    title = topic.title,
                    subtitle = "${topic.questions.size} Questions",
                    onClick = { onSelect(topic) }
                )
            }
        }
    }
}

@Composable
private fun QuestionList(topic: Topic) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Text("${topic.questions.size} Questions", color = Color.Gray)
        Spacer(Modifier.height(15.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            items(topic.questions, key = { it.question }) { QuestionCard(it) }
        }
    }
}

@Composable
fun QuestionCard(question: GKQuestion) {
    var showAnswer by remember(question) { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(question.question, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(
                    onClick = { showAnswer = !showAnswer },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFADD8E6),
                        contentColor = NavyColor
                    )
                ) {
                    Text(if (showAnswer) "Hide" else "Answer", fontSize = 12.sp)
                }
            }

            if (showAnswer) {
                Spacer(Modifier.height(10.dp))
                Text(
                    question.answer,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF16834A)
                )
            }
        }
    }
}
