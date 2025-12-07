package pt.iade.ei.avgeeksheaven.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.iade.ei.avgeeksheaven.Models.GameItem
import pt.iade.ei.avgeeksheaven.ui.theme.AvgeeksHeavenTheme
import pt.iade.ei.avgeeksheaven.R

@Composable
fun GameListItem(
    gamename: String,
    gamedesc: String,
    @DrawableRes gameimg: Int,
    onClick: () -> Unit
) {
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(
                elevation = 8.dp,
            )
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = gameimg),
                contentDescription = gamename,
                contentScale = ContentScale.Crop, // Fixes distortion
                modifier = Modifier
                    .fillMaxSize(),
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
                    .background(
                        color = Color.Black.copy(alpha = 0.6f),
                    )
            ) {
                Text(
                    text = gamename,
                    fontWeight = FontWeight.Bold,
                    color = Color.Yellow,
                    fontSize = 20.sp,
                )
            }
        }
    }
}

@Composable
fun GameListItem(
    item: GameItem,
    onClick: () -> Unit
) {
    GameListItem(
        gamename = item.gamename,
        gamedesc = item.gamedesc,
        gameimg = item.gameimg,
        onClick = onClick
    )
}

@Preview(showBackground = true)
@Composable
fun GameListItemPreview() {
    val item1 = GameItem(
        gamename = "MSFS 2020",
        gamedesc = "The new generation of the most beloved flight simulator.",
        gameimg = R.drawable.msfs_2020_cover
    )
    AvgeeksHeavenTheme {
        GameListItem(item1, onClick = {})
    }
}