package com.example.swiftdine.ui.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.swiftdine.data.model.CartItem
import com.example.swiftdine.ui.AppViewModel
import com.example.swiftdine.ui.theme.*

@Composable
fun ItemDetailsScreen(
    itemId: String,
    onAddToCart: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    var quantity by remember { mutableIntStateOf(1) }
    // Fetch item details using itemId (example, replace with actual logic)
    val item = viewModel.getMenuItem(itemId) // Assume AppViewModel has this method

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SecondaryColor)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = "Back",
                    tint = Gray800,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(BackgroundColor)
                        .clickable { onBackClick() }
                        .padding(8.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    painter = painterResource(id = R.drawable.ic_favorite_border),
                    contentDescription = "Favorite",
                    tint = Gray800,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(BackgroundColor)
                        .clickable { /* Toggle favorite */ }
                        .padding(8.dp)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SecondaryColor)
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = item?.imageUrl ?: "https://...",
                contentDescription = item?.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = item?.name ?: "The Classic Burger",
                    fontFamily = PlusJakartaSans,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray800
                )
                Text(
                    text = item?.description ?: "Our signature burger...",
                    fontFamily = PlusJakartaSans,
                    fontSize = 16.sp,
                    color = Gray600,
                    modifier = Modifier.padding(top = 8.dp)
                )
                // Quantity Selector
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { if (quantity > 1) quantity-- },
                            colors = ButtonDefaults.buttonColors(containerColor = Gray100),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Text("-", fontSize = 20.sp, color = Gray800)
                        }
                        Text(
                            text = quantity.toString(),
                            fontFamily = PlusJakartaSans,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gray800,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        Button(
                            onClick = { quantity++ },
                            colors = ButtonDefaults.buttonColors(containerColor = Gray100),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Text("+", fontSize = 20.sp, color = Gray800)
                        }
                    }
                    Text(
                        text = "$${item?.price ?: 12.99}",
                        fontFamily = PlusJakartaSans,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Gray800
                    )
                }
                // Size Selection
                Text(
                    text = "Choose your size",
                    fontFamily = PlusJakartaSans,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray800,
                    modifier = Modifier.padding(top = 24.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    var selectedSize by remember { mutableStateOf("Small") }
                    listOf("Small", "Medium", "Large").forEach { size ->
                        OutlinedButton(
                            onClick = { selectedSize = size },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (selectedSize == size) SecondaryColor else BackgroundColor,
                                contentColor = Gray800
                            ),
                            border = BorderStroke(
                                1.dp,
                                if (selectedSize == size) PrimaryColor else Gray200
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text(
                                text = size,
                                fontFamily = PlusJakartaSans,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
                // Add-ons
                Text(
                    text = "Add-ons",
                    fontFamily = PlusJakartaSans,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray800,
                    modifier = Modifier.padding(top = 24.dp)
                )
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    listOf("Extra Cheese", "Bacon", "Avocado").forEach { addon ->
                        var checked by remember { mutableStateOf(false) }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    if (checked) SecondaryColor else BackgroundColor,
                                    RoundedCornerShape(12.dp)
                                )
                                .border(1.dp, if (checked) PrimaryColor else Gray200, RoundedCornerShape(12.dp))
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { checked = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = PrimaryColor,
                                    uncheckedColor = Gray200
                                )
                            )
                            Text(
                                text = addon,
                                fontFamily = PlusJakartaSans,
                                fontSize = 16.sp,
                                color = Gray800,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        viewModel.addToCart(
                            CartItem(
                                userId = "user_id", // Replace with actual user ID from viewModel
                                menuItemId = itemId,
                                restaurantId = item?.restaurantId ?: "1",
                                name = item?.name ?: "The Classic Burger",
                                price = item?.price ?: 12.99,
                                quantity = quantity
                            )
                        )
                        onAddToCart()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "Add to Cart",
                        fontFamily = PlusJakartaSans,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ItemDetailsScreenPreview() {
    SwiftDineTheme {
        ItemDetailsScreen(
            itemId = "1",
            onAddToCart = {},
            onBackClick = {}
        )
    }
}