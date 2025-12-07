package pt.iade.ei.avgeeksheaven.views

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.*
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import pt.iade.ei.avgeeksheaven.Models.*
import pt.iade.ei.avgeeksheaven.Controllers.*
import pt.iade.ei.avgeeksheaven.ui.components.*
import pt.iade.ei.avgeeksheaven.ui.theme.AvgeeksHeavenTheme
import pt.iade.ei.avgeeksheaven.R
import android.widget.Toast

class DLCActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val name = intent.getStringExtra("game_name") ?: "Simulator"
        val desc = intent.getStringExtra("game_desc") ?: "Description not available."
        // Using a safe fallback image. Ensure msfs_2020_cover exists in drawable
        val img = intent.getIntExtra("game_img", R.drawable.msfs_2020_cover)
        val id = intent.getIntExtra("game_id", 0)

        val games = GameItem(name, desc, img, id)
        val gamesList = listOf(games)

        setContent {
            AvgeeksHeavenTheme {
                val dlcList = remember { mutableStateListOf<DLCItem>() }

                DLCController().GetListOfDLCs(id) { list ->
                    if (dlcList.isEmpty()) {
                        dlcList.addAll(list)
                    }
                }

                DLCView(gamesList, dlcList, ::finish)
            }
        }
    }
}

@Composable
fun DLCBottomSheetContent(
    item: DLCItem,
    onClose: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = item.itemname,
            fontSize = 24.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.DarkGray)
            ) {
                Image(
                    painter = painterResource(item.itemimg),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = item.itemdesc,
                fontSize = 18.sp,
                color = Color.Gray,
                lineHeight = 22.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${item.itemprice}€",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    Toast.makeText(context,
                        "Acabou de comprar o item ${item.itemname} por ${item.itemprice}€",
                        Toast.LENGTH_LONG).show()

                    onClose()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6750A4)
                )
            ) {
                Text("Buy with 1-click")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun GameChangeImageSizeFunction(game: GameItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 20.dp)
        ) {
            Image(
                painter = painterResource(id = game.gameimg),
                contentDescription = game.gamename,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Description\n",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = game.gamedesc,
                fontSize = 16.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DLCView(
    gamesList: List<GameItem>,
    dlcList: List<DLCItem>,
    onClose: () -> Unit
) {
    val context = LocalContext.current

    var showSheet by remember { mutableStateOf(false) }
    var selectedDlc by remember { mutableStateOf<DLCItem?>(null) }
    val sheetState = rememberModalBottomSheetState()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? Activity)?.finish()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (gamesList.isNotEmpty()) {
                            Text(
                                text = gamesList[0].gamename,
                                fontWeight = FontWeight.ExtraBold,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 24.sp
                            )
                        }

                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite"
                            )
                        }
                    }
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            for (game in gamesList) {
                GameChangeImageSizeFunction(game)
            }

            Text(
                text = "Purchasable Items",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
            )

            for (dlc in dlcList) {
                DLCListItem(item = dlc, onClick = {
                    selectedDlc = dlc
                    showSheet = true
                })
            }
        }

        if (showSheet && selectedDlc != null) {
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },
                sheetState = sheetState
            ) {
                DLCBottomSheetContent(
                    item = selectedDlc!!,
                    onClose = { showSheet = false }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DLCPreview() {
    AvgeeksHeavenTheme {
        val gamesList = listOf(
            GameItem("MSFS 2020", "The most realistic sim...", R.drawable.msfs_2020_cover, 1)
        )
        val dlcList = listOf(
            DLCItem("PMDG 737-800", "High fidelity airliner", 69.99, R.drawable.pmdg_738, 1),
            DLCItem("Fenix A320", "Study level Airbus", 59.99, R.drawable.fenix_a320, 1)
        )
        DLCView(gamesList, dlcList, {})
    }
}