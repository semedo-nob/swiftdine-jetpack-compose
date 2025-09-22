package com.example.swiftdine.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.swiftdine.R
import com.example.swiftdine.ui.AppViewModel
import com.example.swiftdine.ui.theme.BackgroundColor
import com.example.swiftdine.ui.theme.Gray50
import com.example.swiftdine.ui.theme.Gray500
import com.example.swiftdine.ui.theme.Gray600
import com.example.swiftdine.ui.theme.Gray800
import com.example.swiftdine.ui.theme.Gray900
import com.example.swiftdine.ui.theme.PrimaryColor
import com.example.swiftdine.ui.theme.SwiftDineTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onBackClick: () -> Unit = {},
    viewModel: AppViewModel = hiltViewModel()
) {
    var darkTheme by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundColor)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onBackClick() },
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Gray800
                    )
                }
                Text(
                    text = "Profile",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray900,
                    modifier = Modifier.weight(1f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(modifier = Modifier.size(40.dp))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Gray50)
                .padding(padding)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = "https://...",
                        contentDescription = "Profile picture",
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(BackgroundColor),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 16.dp)
                    ) {
                        Text(
                            text = "John Doe",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gray900
                        )
                        Text(
                            text = "john.doe@example.com",
                            fontSize = 14.sp,
                            color = Gray600,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = "Edit profile",
                        tint = Gray500,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { /* Edit profile */ }
                    )
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileOption(
                        icon = R.drawable.ic_location_on,
                        text = "Addresses",
                        onClick = { /* Navigate to addresses */ }
                    )
                    ProfileOption(
                        icon = R.drawable.ic_credit_card,
                        text = "Payment Methods",
                        onClick = { /* Navigate to payment methods */ }
                    )
                    ProfileOption(
                        icon = R.drawable.ic_notifications,
                        text = "Notifications",
                        onClick = { /* Navigate to notifications */ }
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { darkTheme = !darkTheme }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_dark_mode),
                            contentDescription = "Dark theme",
                            tint = Gray600,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = "Dark Theme",
                            fontSize = 16.sp,
                            color = Gray800,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 16.dp)
                        )
                        Switch(
                            checked = darkTheme,
                            onCheckedChange = { darkTheme = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = PrimaryColor)
                        )
                    }
                    ProfileOption(
                        icon = R.drawable.ic_logout,
                        text = "Logout",
                        textColor = PrimaryColor,
                        iconColor = PrimaryColor,
                        onClick = { /* Handle logout */ }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileOption(
    icon: Int,
    text: String,
    textColor: Color = Gray800,
    iconColor: Color = Gray600,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = text,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            fontSize = 16.sp,
            color = textColor,
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        )
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = "Navigate",
            tint = Gray600,
            modifier = Modifier.size(24.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    SwiftDineTheme {
        ProfileScreen()
    }
}