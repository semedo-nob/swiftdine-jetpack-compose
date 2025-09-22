package com.example.swiftdine.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.swiftdine.R
import com.example.swiftdine.data.model.MenuItem
import com.example.swiftdine.ui.AppViewModel
import com.example.swiftdine.ui.home.BottomNavigationBar
import com.example.swiftdine.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    restaurantId: String,
    onItemClick: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    // Fetch menu items for the specific restaurant
    LaunchedEffect(restaurantId) {
        viewModel.loadMenuItems(restaurantId)
    }
    val menuItems = viewModel.menuItems.observeAsState(emptyList()).value
    // State for selected tab
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val categories = listOf("Starters", "Main", "Drinks", "Desserts", "Salads")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "The Italian Place", // Replace with dynamic restaurant name
                        fontFamily = PlusJakartaSans,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Gray900,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                navigationIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = "Back",
                        tint = Gray800,
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(BackgroundColor)
                            .clickable { onBackClick() }
                            .padding(8.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundColor,
                    titleContentColor = Gray900,
                    navigationIconContentColor = Gray800
                )
            )
        },
        bottomBar = { BottomNavigationBar() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Gray50)
                .padding(padding)
        ) {
            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = BackgroundColor,
                contentColor = PrimaryColor,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                        height = 2.dp, // Use custom height instead of internal token
                        color = PrimaryColor
                    )
                }
            ) {
                categories.forEachIndexed { index, category ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = {
                            selectedTabIndex = index
                            // Add filter logic, e.g., viewModel.filterMenuItems(category)
                        },
                        text = {
                            Text(
                                text = category,
                                fontFamily = PlusJakartaSans,
                                color = if (selectedTabIndex == index) PrimaryColor else Gray500,
                                fontSize = 14.sp
                            )
                        }
                    )
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val filteredItems = if (selectedTabIndex == 0) {
                    menuItems // Show all items for "Starters" or modify based on category
                } else {
                    menuItems.filter { it.category == categories[selectedTabIndex] }
                }
                items(filteredItems.size) { index ->
                    MenuItemCard(filteredItems[index], onItemClick)
                }
            }
        }
    }
}

@Composable
fun MenuItemCard(item: MenuItem, onClick: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BackgroundColor, RoundedCornerShape(8.dp))
            .clickable { onClick(item.id) }
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.name,
                fontFamily = PlusJakartaSans,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Gray900
            )
            Text(
                text = item.description,
                fontFamily = PlusJakartaSans,
                fontSize = 14.sp,
                color = Gray600,
                maxLines = 2,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = "$${item.price}",
                fontFamily = PlusJakartaSans,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Gray800,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.name,
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MenuScreenPreview() {
    SwiftDineTheme {
        MenuScreen(
            restaurantId = "1",
            onItemClick = {},
            onBackClick = {}
        )
    }
}