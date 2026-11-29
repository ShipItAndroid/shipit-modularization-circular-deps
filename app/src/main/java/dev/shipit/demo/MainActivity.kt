package dev.shipit.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Feature(val title: String) {
    PROFILE("Profile"),
    CART("Cart"),
    CHECKOUT("Checkout"),
    ORDERS("Orders"),
    SEARCH("Search"),
}

private sealed interface Route {
    data object Home : Route
    data object Graph : Route
    data class Open(val feature: Feature) : Route
    data class Impact(val module: String) : Route
}

private val Recompiled = Color(0xFFFF8A80)
private val Untouched = Color(0xFFB9F6CA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(Modifier.fillMaxSize()) {
                    App()
                }
            }
        }
    }
}

@Composable
private fun App() {
    var route by remember { mutableStateOf<Route>(Route.Home) }
    BackHandler(enabled = route != Route.Home) {
        route = when (route) {
            is Route.Impact -> Route.Graph
            else -> Route.Home
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = "Variant: ${Variant.LABEL}",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
        )
        when (val current = route) {
            Route.Home -> HomeScreen { next -> route = next }
            Route.Graph -> GraphScreen { next -> route = next }
            is Route.Open -> {
                Text(current.feature.title, fontSize = 26.sp)
                FeatureHost.Screen(current.feature)
            }
            is Route.Impact -> ImpactScreen(current.module)
        }
    }
}

@Composable
private fun HomeScreen(navigate: (Route) -> Unit) {
    Text(Variant.HEADLINE, fontSize = 22.sp)
    Feature.entries.forEach { feature ->
        OutlinedButton(
            onClick = { navigate(Route.Open(feature)) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(feature.title, fontSize = 22.sp)
        }
    }
    Button(
        onClick = { navigate(Route.Graph) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text("Module graph", fontSize = 22.sp)
    }
    Button(
        onClick = { navigate(Route.Impact(Variant.PROFILE_MODULE)) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text("Change profile code", fontSize = 22.sp)
    }
}

@Composable
private fun GraphScreen(navigate: (Route) -> Unit) {
    Text("Tap a module to change its API", fontSize = 20.sp)
    val graph = FeatureHost.graph
    graph.modules.forEach { module ->
        val deps = graph.dependenciesOf(module)
        val depText = if (deps.isEmpty()) {
            "depends on nothing"
        } else {
            deps.joinToString(separator = "\n") { edge ->
                "${edge.kind.name.lowercase()} → ${edge.to}"
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                OutlinedButton(onClick = { navigate(Route.Impact(module)) }) {
                    Text(module, fontSize = 20.sp)
                }
                Text(
                    text = depText,
                    fontSize = 15.sp,
                    fontFamily = FontFamily.Monospace,
                )
            }
        }
    }
}

@Composable
private fun ImpactScreen(changed: String) {
    val graph = FeatureHost.graph
    val recompiled = graph.recompiledAfterChangeTo(changed)
    Text("Public API change in", fontSize = 20.sp)
    Text(changed, fontSize = 26.sp, fontFamily = FontFamily.Monospace)
    Text(
        text = "${recompiled.size} of ${graph.modules.size} modules " +
            "recompile",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = if (recompiled.size > 2) Recompiled else Untouched,
    )
    graph.modules.forEach { module ->
        val hit = module in recompiled
        Text(
            text = if (hit) "● $module" else "○ $module",
            fontSize = 20.sp,
            fontFamily = FontFamily.Monospace,
            color = if (hit) Recompiled else Untouched,
        )
    }
    Text(
        text = "From the compile classpaths declared in Gradle. " +
            "Build times come from real runs: see measurements.json.",
        fontSize = 15.sp,
    )
}
