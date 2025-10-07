package com.app.task.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.task.R
import com.app.task.data.Doctor

@Composable
fun CalendarWithDoctorsCard(
    selectedDate: Int,
    onSelectDate: (Int) -> Unit,
    doctors: List<Doctor>
) {
    var selectedDoctor by remember { mutableStateOf(doctors.firstOrNull()) }

    Card(
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                val days = (15..21).toList()
                items(days) { day ->
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(30.dp))
                            .background(
                                if (day == selectedDate) colorResource(R.color.selected) else colorResource(
                                    R.color.unselected
                                )
                            )
                            .clickable { onSelectDate(day) }
                            .padding(5.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = when (day) {
                                15 -> "Sun"
                                16 -> "Mon"
                                17 -> "Tue"
                                18 -> "Wed"
                                19 -> "Thu"
                                20 -> "Fri"
                                else -> "Sat"
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (day == selectedDate) Color.Black else Color.Gray
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(if (day == selectedDate) Color.White else Color.Transparent)
                                .padding(5.dp)
                        ) {
                            Text(
                                text = "$day",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (day == selectedDate) Color.Black else Color.Black
                            )
                        }
                    }
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(doctors) { doctor ->
                    val isSelected = doctor == selectedDoctor

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) colorResource(
                                R.color.selected_dr
                            ) else colorResource(R.color.unSelected_dr)
                        ),
                        modifier = Modifier
                            .width(120.dp)
                            .clip(RoundedCornerShape(15.dp))
                            .clickable { selectedDoctor = doctor }
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(top = 8.dp, start = 8.dp, bottom = 8.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.Start
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.user),
                                    contentDescription = "Profile Image",
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Color.LightGray),
                                    contentScale = ContentScale.Crop
                                )

                                Box(
                                    modifier = Modifier
                                        .background(
                                            Color.White,
                                            RoundedCornerShape(
                                                topStart = 12.dp,
                                                bottomStart = 12.dp
                                            )
                                        )
                                        .padding(vertical = 1.dp, horizontal = 8.dp)
                                ) {
                                    Text(
                                        text = "⭐ ${doctor.rating}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = doctor.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Start,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = doctor.role,
                                fontSize = 12.sp,
                                color = Color.Gray,
                                textAlign = TextAlign.Start,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}
