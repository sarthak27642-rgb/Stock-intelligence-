package com.stockradar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF172033)
private val Muted = Color(0xFF687386)
private val Blue = Color(0xFF2457D6)
private val Canvas = Color(0xFFF5F7FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StockRadarApp() }
    }
}

@Composable
fun StockRadarApp() {
    var tab by remember { mutableIntStateOf(0) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = Canvas, surface = Color.White)) {
        Scaffold(
            containerColor = Canvas,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    val labels = listOf("Home", "Screener", "News", "Watchlist")
                    val icons = listOf(Icons.Default.Dashboard, Icons.Default.FilterAlt, Icons.Default.Newspaper, Icons.Default.Bookmark)
                    labels.forEachIndexed { i, label ->
                        NavigationBarItem(selected = tab == i, onClick = { tab = i },
                            icon = { Icon(icons[i], contentDescription = label) }, label = { Text(label, fontSize = 11.sp) })
                    }
                }
            }
        ) { pad ->
            Box(Modifier.padding(pad).fillMaxSize()) {
                when (tab) {
                    0 -> HomeScreen(onScreener = { tab = 1 })
                    1 -> ScreenerScreen()
                    2 -> NewsScreen()
                    else -> WatchlistScreen()
                }
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().padding(bottom = 18.dp)) {
        Text(title, fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(4.dp))
        Text(subtitle, fontSize = 13.sp, color = Muted)
    }
}

@Composable
fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(18.dp)).padding(16.dp), content = content)
}

@Composable
fun HomeScreen(onScreener: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 18.dp), contentPadding = PaddingValues(top = 24.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Header("Stock Radar", "Your personal Indian market intelligence desk") }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("Market", "NSE + BSE", "Coverage planned", Modifier.weight(1f))
                MetricCard("Alerts", "Ready to set", "Push setup pending", Modifier.weight(1f))
            }
        }
        item {
            Panel {
                Text("Market intelligence", fontWeight = FontWeight.Bold, color = Ink, fontSize = 17.sp)
                Spacer(Modifier.height(8.dp))
                Text("Live market prices, company financials and verified news will appear here after connecting licensed data providers.", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(12.dp))
                StatusLine("Market data", "Not connected", Color(0xFFB7791F))
                StatusLine("Live news feed", "Not connected", Color(0xFFB7791F))
                StatusLine("Push notifications", "Setup required", Color(0xFFB7791F))
            }
        }
        item {
            Panel {
                Text("Quick screener", fontWeight = FontWeight.Bold, color = Ink, fontSize = 17.sp)
                Spacer(Modifier.height(6.dp))
                Text("Find low-priced companies with consistent revenue and profit growth.", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(12.dp))
                Button(onClick = onScreener, modifier = Modifier.fillMaxWidth()) { Text("Open stock filters") }
            }
        }
        item {
            Panel {
                Text("Important", fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(6.dp))
                Text("This first private build is an app foundation. It does not display invented prices, headlines or investment signals. Real-time feeds need provider credentials and a secure backend.", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun MetricCard(title: String, value: String, foot: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Color.White, RoundedCornerShape(16.dp)).padding(14.dp)) {
        Text(title, color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(8.dp))
        Text(value, color = Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Spacer(Modifier.height(4.dp))
        Text(foot, color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun StatusLine(label: String, status: String, color: Color) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(7.dp).background(color, RoundedCornerShape(50)))
        Spacer(Modifier.width(8.dp))
        Text(label, color = Ink, fontSize = 13.sp, modifier = Modifier.weight(1f))
        Text(status, color = color, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ScreenerScreen() {
    var maxPrice by remember { mutableStateOf("5") }
    var minYears by remember { mutableStateOf("5") }
    var listingYears by remember { mutableStateOf("2") }
    var minRevenueGrowth by remember { mutableStateOf("0") }
    var minProfitGrowth by remember { mutableStateOf("0") }
    var exchange by remember { mutableStateOf("Both") }
    var positiveProfit by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf("Connect financial data to run this screen against verified companies.") }

    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 18.dp), contentPadding = PaddingValues(top = 24.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Header("Stock Screener", "Build a filter using business fundamentals") }
        item {
            Panel {
                Text("Market", fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Both", "NSE", "BSE").forEach { opt ->
                        FilterChip(selected = exchange == opt, onClick = { exchange = opt }, label = { Text(opt) })
                    }
                }
                Field("Maximum share price (₹)", maxPrice) { maxPrice = it }
                Field("Financial history (years)", minYears) { minYears = it }
                Field("Listed within last (years)", listingYears) { listingYears = it }
                Field("Minimum revenue growth %", minRevenueGrowth) { minRevenueGrowth = it }
                Field("Minimum profit growth %", minProfitGrowth) { minProfitGrowth = it }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = positiveProfit, onCheckedChange = { positiveProfit = it })
                    Text("Require positive net profit", color = Ink, fontSize = 13.sp)
                }
                Button(onClick = { message = "Filter saved locally. Results will be calculated once a verified NSE/BSE + financial-data feed is connected." }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Search, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Apply filters")
                }
            }
        }
        item { Panel { Text("Screen status", fontWeight = FontWeight.Bold, color = Ink); Spacer(Modifier.height(6.dp)); Text(message, color = Muted, fontSize = 13.sp) } }
        item { Text("No sample stocks are shown as results because unverified or fabricated financial data would be misleading.", color = Muted, fontSize = 11.sp) }
    }
}

@Composable
fun Field(label: String, value: String, onChange: (String) -> Unit) {
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(value = value, onValueChange = onChange, label = { Text(label) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
}

@Composable
fun NewsScreen() {
    LazyColumn(Modifier.fillMaxSize().padding(18.dp), contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Header("Live Intelligence", "India, global markets and geopolitics") }
        item { NewsPlaceholder("Indian business & policy", "Budget, RBI, taxation, regulation, government decisions and sector updates.") }
        item { NewsPlaceholder("India + global geopolitics", "Trade deals, tariffs, sanctions, conflict, energy routes and diplomatic developments.") }
        item { NewsPlaceholder("Company & market news", "Results, orders, management changes, exchange filings, bulk/block deals and promoter activity.") }
        item {
            Panel {
                Text("Timestamp integrity", fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(6.dp))
                Text("Each future news item must show source publication time, last-updated time and app-ingestion time separately. Delayed feeds will be clearly labelled.", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(6.dp))
                Text("No live feed connected", color = Color(0xFFB7791F), fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun NewsPlaceholder(title: String, description: String) {
    Panel {
        Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(Modifier.height(5.dp))
        Text(description, color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(10.dp))
        StatusLine("Feed connection", "Pending", Color(0xFFB7791F))
    }
}

@Composable
fun WatchlistScreen() {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Header("My Watchlist", "Your private list of companies to track")
        Panel {
            Icon(Icons.Default.BookmarkBorder, contentDescription = null, tint = Blue, modifier = Modifier.size(30.dp))
            Spacer(Modifier.height(8.dp))
            Text("Your watchlist is empty", fontWeight = FontWeight.Bold, color = Ink)
            Spacer(Modifier.height(5.dp))
            Text("After market data is connected, add NSE/BSE companies and configure price, news and financial alerts.", color = Muted, fontSize = 13.sp)
        }
    }
}
