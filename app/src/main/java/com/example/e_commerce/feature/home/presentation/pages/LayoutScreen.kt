package com.example.e_commerce.feature.home.presentation.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.e_commerce.core.ui.theme.mainColor
import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data object Category

@Serializable
data object Wishlist

@Serializable
data object Profile

private enum class HomeTab {
    HOME,
    CATEGORY,
    WISHLIST,
    PROFILE,
}

private data class NavigationItem(
    val tab: HomeTab,
    val label: String,
    val icon: ImageVector,
)

private val navigationItems = listOf(
    NavigationItem(HomeTab.HOME, "Home", Icons.Outlined.Home),
    NavigationItem(HomeTab.CATEGORY, "Category", Icons.Outlined.Apps),
    NavigationItem(HomeTab.WISHLIST, "Wishlist", Icons.Outlined.FavoriteBorder),
    NavigationItem(HomeTab.PROFILE, "Profile", Icons.Outlined.PersonOutline),
)

@Composable
fun LayoutScreen() {
    var selectedTab by rememberSaveable { mutableStateOf(HomeTab.HOME) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
    ) {
        Text(
            text = when (selectedTab) {
                HomeTab.HOME -> "Home"
                HomeTab.CATEGORY -> "Category"
                HomeTab.WISHLIST -> "Wishlist"
                HomeTab.PROFILE -> "Profile"
            },
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold,
            color = mainColor,
            modifier = Modifier.align(Alignment.Center),
        )

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(start = 10.dp, end = 10.dp, bottom = 5.dp)
                .height(60.dp)
                .background(mainColor, RoundedCornerShape(34.dp))
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            navigationItems.forEach { item ->
                val selected = selectedTab == item.tab

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clickable { selectedTab = item.tab },
                    contentAlignment = Alignment.Center,
                ) {
                    if (selected) {
                        Surface(
                            modifier = Modifier.size(50.dp),
                            shape = CircleShape,
                            color = Color.White,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    tint = mainColor,
                                    modifier = Modifier.size(30.dp),
                                )
                            }
                        }
                    } else {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = Color.White,
                            modifier = Modifier.size(25.dp),
                        )
                    }
                }
            }
        }
    }
}
