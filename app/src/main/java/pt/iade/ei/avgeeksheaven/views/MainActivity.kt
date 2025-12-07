package pt.iade.ei.avgeeksheaven.views

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import pt.iade.ei.avgeeksheaven.Controllers.GameController
import pt.iade.ei.avgeeksheaven.Models.GameItem
import pt.iade.ei.avgeeksheaven.R
import pt.iade.ei.avgeeksheaven.ui.components.GameListItem
import pt.iade.ei.avgeeksheaven.ui.theme.AvgeeksHeavenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val gamesList = mutableStateListOf<GameItem>()

        setContent {
            AvgeeksHeavenTheme {
                GameController().GetListOfGames { list ->
                    // clear and addAll prevents duplication on recomposition in some cases
                    gamesList.clear()
                    gamesList.addAll(list)
                }
                MainView(gamesList)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView(
    gamesList: List<GameItem>
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            fontFamily = FontFamily.Monospace,
                            text = "Avgeek's Heaven"
                        )

                        Row {
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Notifs",
                                )
                            }
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                )
                            }
                        }
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                contentColor = MaterialTheme.colorScheme.primary,
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Featured") },
                    label = { Text("Featured") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "History") },
                    label = { Text("History") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            for (game in gamesList) {
                GameListItem(item = game) {
                    val intent = Intent(context, DLCActivity::class.java)

                    intent.putExtra("game_name", game.gamename)
                    intent.putExtra("game_desc", game.gamedesc)
                    intent.putExtra("game_img", game.gameimg)
                    intent.putExtra("game_id", game.id)

                    context.startActivity(intent)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GamePreview() {
    AvgeeksHeavenTheme {
        val gamesList = listOf(
            GameItem("MSFS 2020", "The new generation...", R.drawable.msfs_2020_cover, 1)
        )
        MainView(gamesList)
    }
}