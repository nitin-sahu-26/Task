package com.app.task.bottom_navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.app.task.R

@Composable
fun BottomNavBar(
    selectedTab: Int, onTabSelected: (Int) -> Unit,
) {
    val items = listOf("Home", "Messages", "Add", "Schedule", "Profile")
    val icons = listOf(
        R.drawable.ic_home,
        R.drawable.ic_message,
        R.drawable.ic_add,
        R.drawable.ic_schedule,
        R.drawable.ic_profile
    )

    androidx.compose.material3.Surface(
        tonalElevation = 8.dp, color = Color.White, shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                if (index == 2) {
                    androidx.compose.material3.Surface(
                        shape = RoundedCornerShape(50),
                        color = colorResource(id = R.color.black),
                        modifier = Modifier.size(56.dp)
                    ) {
                        androidx.compose.material3.IconButton(
                            onClick = { onTabSelected(index) }, modifier = Modifier.fillMaxSize()
                        ) {
                            androidx.compose.material3.Icon(
                                painter = painterResource(id = icons[index]),
                                contentDescription = item,
                                tint = Color.White
                            )
                        }
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { onTabSelected(index) }
                            .padding(horizontal = 8.dp)) {
                        androidx.compose.material3.Icon(
                            painter = painterResource(id = icons[index]),
                            contentDescription = item,
                            tint = if (selectedTab == index) colorResource(id = R.color.selected) else Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}