package com.ajikhoji.integrationtestone

import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ajikhoji.integrationtestone.ui.theme.IntegrationTestOneTheme
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.max
import kotlin.math.min

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntegrationTestOneTheme {
                val nav = rememberNavController()
                NavHost(navController = nav, startDestination = Screen.Home.route) {
                    composable(Screen.Home.route) {
                        Home(onViewListButtonClick = {
                            nav.navigate(Screen.ViewCart.route)
                        })
                    }
                    composable(Screen.ViewCart.route) {
                        Cart(onBackButtonPressed = {
                            nav.navigate(Screen.Home.route) {
                                popUpTo(Screen.ViewCart.route, popUpToBuilder = {
                                    inclusive = true
                                })
                            }
                        })
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("Home page")
    object ViewCart : Screen("View Cart")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(onViewListButtonClick:() -> Unit = {}) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Home")
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Counter()
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onViewListButtonClick,
                modifier = Modifier.testTag("goto cart")
            ) {
                Text("View Cart")
            }
        }
    }
}

@Composable
fun Counter(modifier: Modifier = Modifier) {
    var count by remember { mutableIntStateOf(0) }
    Row(
        modifier = modifier.testTag("adjuster"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            modifier = Modifier.testTag("decrease"),
            onClick = { count = max(0, count - 1) }
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "decrease quantity"
            )
        }
        Text(
            modifier = Modifier.testTag("count"),
            text = "$count",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        IconButton(
            modifier = Modifier.testTag("increase"),
            onClick = { count = min(20, count + 1) }
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowUp,
                contentDescription = "increase quantity"
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cart(onBackButtonPressed:() -> Unit = { }) {
    val orderedItems = listOf(
        CartItem(name = "Chocolate", cost = 10.0),
        CartItem(name = "Note book", cost = 60.0),
        CartItem(name = "Biscuit", cost = 30.0),
        CartItem(name = "Ice cream", cost = 50.0),
        CartItem(name = "Pen", cost = 10.0),
        CartItem(name = "Detergent", cost = 120.0),
        CartItem(name = "Sweet", cost = 400.0),
        CartItem(name = "Milk", cost = 25.0),
        CartItem(name = "Sugar", cost = 75.0),
        CartItem(name = "Salt", cost = 20.0),
        CartItem(name = "Cold drink", cost = 90.0)
    )
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick =onBackButtonPressed
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "go to home page"
                        )
                    }
                },
                title = {
                    Text("Cart Page")
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).fillMaxSize().testTag("ordered item list")
        ) {
            items(orderedItems) {
                CartItemCard(it)
            }
        }
    }
}

data class CartItem(
    val name: String,
    val cost: Double
)

@Composable
fun CartItemCard(item: CartItem) {
    val formatter = remember { NumberFormat.getCurrencyInstance(Locale("en", "IN")) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
            .border(width = 1.23.dp, color = Color(26, 22, 22, 70))
    ) {
        Column(
            modifier = Modifier.align(Alignment.CenterStart).padding(8.dp)
        ) {
            Text(
                text = item.name,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "${formatter.format(item.cost)} / item",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
            )
        }
        Counter(
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

