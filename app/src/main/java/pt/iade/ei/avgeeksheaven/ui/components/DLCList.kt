package pt.iade.ei.avgeeksheaven.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.iade.ei.avgeeksheaven.R
import pt.iade.ei.avgeeksheaven.Models.*
import pt.iade.ei.avgeeksheaven.ui.theme.AvgeeksHeavenTheme

@Composable
fun DLCListItem(
    itemname: String,
    itemdesc: String,
    itemprice: Double,
    @DrawableRes itemimg : Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
    ) {

        Image(
            painter = painterResource(itemimg),
            contentDescription = "$itemname",
            modifier = Modifier
                .padding(end = 16.dp)
                .height(120.dp)
        )

        Column(
            modifier = Modifier
                .height(100.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$itemname",
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp
                )

                Text("$itemdesc",
                    color = Color.Gray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    softWrap = true
                )
            }

            Column {
                Text(
                    text = "${itemprice}€",
                )
            }
        }
    }
}

@Composable
fun DLCListItem(
    item: DLCItem,
    onClick: () -> Unit
) {
    DLCListItem(
        itemname = item.itemname,
        itemdesc = item.itemdesc,
        itemprice = item.itemprice,
        itemimg = item.itemimg,
        onClick = onClick
    )
}

@Preview(showBackground = true)
@Composable
fun DLCListItemPreview() {
    // UPDATED PREVIEW DATA
    val item = DLCItem(
        itemname = "PMDG 737-800",
        itemdesc = "Highly accurate flight model, custom ground services, comprehensive FMC.",
        itemprice = 69.99,
        itemimg = R.drawable.pmdg_738
    )
    AvgeeksHeavenTheme {
        DLCListItem(item, onClick = {})
    }
}