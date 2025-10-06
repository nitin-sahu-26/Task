package com.app.task.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.app.task.R
import com.app.task.bottom_navigation.BottomNavBar
import com.app.task.data.Doctor
import com.app.task.data.Schedule

@Composable
fun Home(
    modifier: Modifier = Modifier,
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    var selectedDate by remember { mutableStateOf(18) }

    val doctors = listOf(
        Doctor("Ralph Edward", "Dentist Specialist", 4.8),
        Doctor("Bessie Cooper", "Surgery Specialist", 4.6),
        Doctor("Annette Black", "Urology Specialist", 4.2)
    )

    val schedules = listOf(
        Schedule(
            Doctor("Dr. Lailas Russell", "Dermatologist Specialist", 4.9),
            "20 September",
            "12:30 - 10:30 PM"
        ),
        Schedule(Doctor("Dr. Cries Jacks", "Cardiologist", 4.5), "22 September", "2:00 - 5:30 PM")
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        bottomBar = {
            BottomNavBar(selectedTab = selectedTab, onTabSelected = onTabSelected)
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(colorResource(R.color.background))
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            TopBar()
            Spacer(modifier = Modifier.height(10.dp))
            SearchBar()
            Spacer(modifier = Modifier.height(10.dp))
            CalendarWithDoctorsCard(
                selectedDate = selectedDate,
                onSelectDate = { day -> selectedDate = day },
                doctors = doctors
            )
            Spacer(modifier = Modifier.height(10.dp))
            CategoryCard()
            Spacer(modifier = Modifier.height(10.dp))
            UpcomingScheduleHeader()
            Spacer(modifier = Modifier.height(10.dp))
            ScheduleCard(schedules)
        }
    }
}