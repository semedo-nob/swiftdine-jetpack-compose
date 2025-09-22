package com.example.swiftdine.ui.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.swiftdine.R
import com.example.swiftdine.data.model.Restaurant
import com.example.swiftdine.ui.AppViewModel
import com.example.swiftdine.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onRestaurantClick: (String) -> Unit = {},
    viewModel: AppViewModel = hiltViewModel()
) {
    val restaurants = viewModel.restaurants.observeAsState(emptyList()).value

    Scaffold(
        bottomBar = { BottomNavigationBar() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Gray50)
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundColor)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_fastfood),
                        contentDescription = "SwiftDine Logo",
                        tint = PrimaryColor,
                        modifier = Modifier.size(32.dp)
                    )
                    Text(
                        text = "SwiftDine",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Gray900,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
                Box {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Shopping Cart",
                        tint = Gray600,
                        modifier = Modifier
                            .size(40.dp)
                            .background(BackgroundColor, CircleShape)
                            .padding(8.dp)
                    )
                    Text(
                        text = "3",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = BackgroundColor,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(20.dp)
                            .background(PrimaryColor, CircleShape)
                            .wrapContentSize(Alignment.Center)
                    )
                }
            }

            // Search Bar
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search restaurants or cuisines", color = Gray500) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Gray500
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedContainerColor = Gray100,
                    unfocusedContainerColor = Gray100,
                    focusedTextColor = Gray900,
                    unfocusedTextColor = Gray900
                ),
                shape = RoundedCornerShape(24.dp)
            )

            // Categories
            LazyRow(
                modifier = Modifier.padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(listOf("All", "Pizza", "Sushi", "Burgers", "Desserts")) { category ->
                    FilterChip(
                        selected = category == "All",
                        onClick = { /* Filter logic */ },
                        label = {
                            Text(
                                text = category,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryColor,
                            selectedLabelColor = BackgroundColor,
                            containerColor = Gray100,
                            labelColor = Gray600
                        ),
                        modifier = Modifier.height(40.dp)
                    )
                }
            }

            // Featured Restaurants
            Text(
                text = "Featured Restaurants",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Gray900,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp)
            )
            LazyRow(
                modifier = Modifier.padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(restaurants.take(3)) { restaurant ->
                    RestaurantCard(restaurant, onRestaurantClick)
                }
            }

            // All Restaurants
            Text(
                text = "All Restaurants",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Gray900,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(restaurants) { restaurant ->
                    RestaurantCard(restaurant, onRestaurantClick)
                }
            }
        }
    }
}

@Composable
fun RestaurantCard(restaurant: Restaurant, onClick: (String) -> Unit) {
    Card(
        modifier = Modifier
            .width(288.dp)
            .clickable { onClick(restaurant.id) },
        shape = RoundedCornerShape(8.dp)
    ) {
        Column {
            AsyncImage(
                model = restaurant.imageUrl,
                contentDescription = restaurant.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(128.dp)
                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = restaurant.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray800
                )
                Text(
                    text = restaurant.category,
                    fontSize = 14.sp,
                    color = Gray500,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "Rating",
                        tint = Yellow500,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = restaurant.rating.toString(),
                        fontSize = 14.sp,
                        color = Gray600,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Text(
                        text = "•",
                        fontSize = 14.sp,
                        color = Gray600,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    Text(
                        text = restaurant.deliveryTime,
                        fontSize = 14.sp,
                        color = Gray600
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_home), contentDescription = "Home") },
            label = { Text("Home") },
            selected = true,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_shopping_cart), contentDescription = "Cart") },
            label = { Text("Cart") },
            selected = false,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_receipt_long), contentDescription = "Orders") },
            label = { Text("Orders") },
            selected = false,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { Icon(painterResource(R.drawable.ic_person), contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = false,
            onClick = { /* Navigate */ }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    SwiftDineTheme {
        HomeScreen()
    }
}