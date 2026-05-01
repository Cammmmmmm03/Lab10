package com.example.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.data.Item
import com.example.inventory.data.InventoryDatabase
import kotlinx.coroutines.flow.Flow

// ViewModel đơn giản
class InventoryViewModel : ViewModel() {

    private val dao = InventoryDatabase
        .getDatabase(App.instance)
        .itemDao()

    val allItems: Flow<List<Item>> = dao.getAllItems()
}

// Application instance để lấy context
class App : android.app.Application() {
    companion object {
        lateinit var instance: App
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}

@Composable
fun SimpleInventoryScreen(viewModel: InventoryViewModel = viewModel()) {

    val items by viewModel.allItems.collectAsState(initial = emptyList())

    if (items.isEmpty()) {
        Text("No items in the inventory")
    } else {
        LazyColumn {
            items(items) { item ->
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Name: ${item.name}")
                    Text(text = "Price: ${item.price}")
                    Text(text = "Quantity: ${item.quantity}")
                }
            }
        }
    }
}