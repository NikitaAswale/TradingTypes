package com.example.tradingtypes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TradingTypeUI() {
    Card(
        modifier = Modifier
            .fillMaxSize(),
        elevation = CardDefaults.cardElevation(12.dp),
        shape = CardDefaults.shape,
        colors = CardDefaults.cardColors(containerColor = Color.Black)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, color = Color.Gray),
            ) {
                Text(
                    text = "Delete",
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
            Button(
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE040FB))
            ) {
                Text(
                    text = "Upload",
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        Text(
            "Stock Name",
            modifier = Modifier.padding(horizontal = 20.dp),
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )

        Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            OutlinedButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "Tata Steel",
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Trading type(Buying/ Selling)",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.White
                )

                Switch(
                    checked = true,
                    onCheckedChange = {},
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.Magenta,
                        checkedTrackColor = Color.Green
                    )
                )

            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Buy Price",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.White
                )

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, color = Color.Gray),
                ) {
                    Text(
                        text = "Rs. 0000",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Sell Price",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.White
                )

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, color = Color.Gray),
                ) {
                    Text(
                        text = "Rs. 0000",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Quality",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.White
                )

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, color = Color.Gray),
                ) {
                    Text(
                        text = "Rs. 0000",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Profit",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.White
                )

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, color = Color.Gray),
                ) {
                    Text(
                        text = "Rs. 0000",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                "Mistake",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White
            )

            Spacer(Modifier.height(10.dp))

            OutlinedButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, color = Color.Gray),
            ) {
                Row(modifier = Modifier.fillMaxWidth()
                    .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = "Overtrading",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 16.sp
                    )

                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    "Make this post Public",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.White
                )

                Switch(
                    checked = true,
                    onCheckedChange = {},
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.Magenta,
                        checkedTrackColor = Color.Gray
                    )
                )

            }

            Card(
                modifier = Modifier.padding(8.dp)
                    .fillMaxWidth(),
                elevation = CardDefaults.cardElevation(12.dp),
                shape = CardDefaults.shape,
                border = BorderStroke(2.dp, color = Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color.Black)

            ) {
                Column(modifier = Modifier
                    .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
                    Image(painter = painterResource(id = R.drawable.ic_launcher_background)
                    , contentDescription = "",
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                    )

                    Text("Upload from local storage",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White)

                    Text("All files types allowed. Max file size 10MB ",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Add Notes",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White,
                textAlign = TextAlign.Start
            )


            Card(
                modifier = Modifier.padding(8.dp)
                    .fillMaxSize(),
                elevation = CardDefaults.cardElevation(12.dp),
                shape = CardDefaults.shape,
                border = BorderStroke(2.dp, color = Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color.Black)

            ) {
                Text("Mention any further details here....",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray,
                    modifier = Modifier.padding(12.dp))
            }

        }
    }
}
