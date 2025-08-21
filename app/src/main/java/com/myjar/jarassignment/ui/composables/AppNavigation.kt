package com.myjar.jarassignment.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.myjar.jarassignment.data.model.ComputerItem
import com.myjar.jarassignment.ui.vm.JarViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    viewModel: JarViewModel,
) {
    val navController = rememberNavController()
   // val navigate = remember { mutableStateOf<String>("") }

    NavHost(modifier = modifier, navController = navController, startDestination = "item_list") {
        composable("item_list") {
            ItemListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { navController.navigate("item_detail/$it") },
               // navigate = navigate,
                navController = navController
            )
        }
        composable("item_detail/{itemId}") { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")
            ItemDetailScreen(
                itemId = itemId,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun ItemListScreen(
    viewModel: JarViewModel,
    onNavigateToDetail: (String) -> Unit,
    //navigate: MutableState<String>,
    navController: NavHostController
) {
    val items = viewModel.listStringData.collectAsState()
    val query by viewModel.searchQuery.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.fetchData()
    }


//    if (navigate.value.isNotBlank()) {
//        val currRoute = navController.currentDestination?.route.orEmpty()
//        if (!currRoute.contains("item_detail")) {
//            navController.navigate("item_detail/${navigate.value}")
//        }
//    }

    val filteredItems = if (query.isBlank()) {
        items.value
    } else {
        items.value.filter { it.name.contains(query, ignoreCase = true) }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search bar
        TextField(
            value = query,
            onValueChange = { viewModel.updateSearchQuery(it) },
            label = { Text("Search...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(filteredItems) { item ->
                ItemCard(
                    item = item,
                    onClick = { onNavigateToDetail(item.id) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun ItemCard(item: ComputerItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Text(text = item.name, fontWeight = FontWeight.Bold, color = Color.Black
        )
        //color.transparent
    }
}

@Composable
fun ItemDetailScreen(
    itemId: String?,
    viewModel: JarViewModel
) {
    val items by viewModel.listStringData.collectAsState()
    val litem by viewModel.llistStringData.collectAsState()

    // find the item with this id
    val selectedItem = items.find { it.id == itemId }
    val sitem = items.find{it.id==itemId}

    if (selectedItem != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "ID: ${sitem?.id}",
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Name: ${selectedItem.name}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Description: ${selectedItem.data?.description}") // assuming you have description
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Price: ${selectedItem.data?.price}") // assuming you have price
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Price: ${selectedItem.data?.color}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Price: ${selectedItem.data?.capacity}")

        }
    } else {
        Text(
            text = "Item not found for ID: $itemId",
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        )
    }
}

