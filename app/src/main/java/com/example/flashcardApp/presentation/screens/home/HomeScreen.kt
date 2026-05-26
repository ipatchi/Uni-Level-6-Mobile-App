package com.example.flashcardApp.presentation.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.components.BottomNavBar
import com.example.flashcardApp.presentation.components.SmallSpacer

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               text: String,
               vm: HomeScreenViewModel = hiltViewModel(),
               userRole: UserRole,
               navController: NavHostController,
               selectCardFromList: (Card, List<Card>) -> Unit,
               onClickGoToViewScreen: () -> Unit
) {
    val items by vm.items.collectAsStateWithLifecycle()
    var selectedIndexToHighlight by remember { mutableIntStateOf(-1) }

    Scaffold(
            modifier = modifier,
            bottomBar = {
                BottomNavBar(userRole, navController = navController)
            }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                                .padding(innerPadding),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = text,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )

            SmallSpacer()
            LazyColumn {
                itemsIndexed(items) { index, item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        ItemView(
                            index = index,
                            item = item,
                            selected = selectedIndexToHighlight == index,
                            onClick = {
                                selectCardFromList(item, items)
                                vm.selectedCard = item
                                onClickGoToViewScreen()
                            }
                        )
                    }
                }
            }

        }
    }
}