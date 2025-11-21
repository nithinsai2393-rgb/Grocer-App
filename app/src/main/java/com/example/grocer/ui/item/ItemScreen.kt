package com.example.grocer.ui.item

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import com.example.grocer.data.local.Item

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemScreen(
    onNavigateUp: () -> Unit,
    backStackEntry: NavBackStackEntry
) {
    val viewModel: ItemViewModel = hiltViewModel(backStackEntry)
    val items by viewModel.items.collectAsState()
    val category by viewModel.category.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmationDialog by remember { mutableStateOf<Item?>(null) }
    var itemName by remember { mutableStateOf("") }
    var itemQuantity by remember { mutableStateOf("") }
    var itemPrice by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(category?.name ?: "Items") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(imageVector = Icons.Default.ArrowBackIosNew, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                shape = RoundedCornerShape(60.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Item")
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(items) { item ->
                ItemCard(item = item, onDelete = { showDeleteConfirmationDialog = it })
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Add Item") },
                text = {
                    Column {
                        OutlinedTextField(
                            modifier = Modifier.padding(4.dp),
                            value = itemName,
                            onValueChange = { itemName = it },
                            placeholder = { Text("Item Name") },
                            shape = RoundedCornerShape(60.dp),
                            singleLine = true,
                            maxLines = 1,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black
                            ),
                        )
                        OutlinedTextField(
                            modifier = Modifier.padding(4.dp),
                            value = itemQuantity,
                            onValueChange = { itemQuantity = it },
                            placeholder = { Text("Quantity") },
                            shape = RoundedCornerShape(60.dp),
                            singleLine = true,
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black
                            ),
                        )
                        OutlinedTextField(
                            modifier = Modifier.padding(4.dp),
                            value = itemPrice,
                            onValueChange = { itemPrice = it },
                            placeholder = { Text("Price") },
                            shape = RoundedCornerShape(60.dp),
                            singleLine = true,
                            maxLines = 1,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black
                            ),
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (itemName.isNotBlank()) {
                                viewModel.addItem(
                                    name = itemName,
                                    quantity = itemQuantity.toIntOrNull() ?: 1,
                                    price = itemPrice.toDoubleOrNull() ?: 0.0
                                )
                                itemName = ""
                                itemQuantity = ""
                                itemPrice = ""
                                showDialog = false
                            }
                        }
                    ) {
                        Text("Add")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }

        showDeleteConfirmationDialog?.let { item ->
            AlertDialog(
                onDismissRequest = { showDeleteConfirmationDialog = null },
                title = { Text("Delete Item") },
                text = { Text("Are you sure you want to delete '${item.name}'?") },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.deleteItem(item)
                            showDeleteConfirmationDialog = null
                        }
                    ) {
                        Text("Yes")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDeleteConfirmationDialog = null }) {
                        Text("No")
                    }
                }
            )
        }
    }
}

@Composable
fun ItemCard(item: Item, onDelete: (Item) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = item.name)
                Text(text = "Quantity: ${item.quantity}")
                Text(text = "Price: $${item.price}")
            }
            IconButton(onClick = { onDelete(item) }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete Item")
            }
        }
    }
}