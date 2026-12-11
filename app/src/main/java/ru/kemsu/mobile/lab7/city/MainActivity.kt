package ru.kemsu.mobile.lab7.city

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*

class MainActivity: ComponentActivity() {
 @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState)
  androidx.core.view.WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
  setContent { MaterialTheme { CityApp(calculateWindowSizeClass(this).widthSizeClass) } }
 }
}
enum class CityScreen { Categories, Places, Details }
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun CityApp(width:WindowWidthSizeClass, vm:CityViewModel=viewModel()) {
 val state by vm.uiState.collectAsStateWithLifecycle()
 val nav=rememberNavController(); val entry by nav.currentBackStackEntryAsState()
 val route=entry?.destination?.route ?: CityScreen.Categories.name
 val wide=width==WindowWidthSizeClass.Expanded
 val rail=width!=WindowWidthSizeClass.Compact
 fun choose(c:String) { vm.selectCategory(c); nav.navigate(CityScreen.Places.name) { popUpTo(CityScreen.Categories.name); launchSingleTop=true } }
 Scaffold(topBar={ TopAppBar(title={Text(if(route==CityScreen.Categories.name) "Мой Кемерово" else if(route==CityScreen.Details.name) state.place.title else state.category)}, navigationIcon={if(nav.previousBackStackEntry!=null) IconButton(onClick={nav.navigateUp()}) {Icon(Icons.AutoMirrored.Filled.ArrowBack,"Назад")}}) }) { pad ->
 Row(Modifier.fillMaxSize().padding(pad)) {
 if(rail) NavigationRail(modifier=Modifier.width(128.dp)) { CityData.categories.forEach { c-> NavigationRailItem(selected=state.category==c,onClick={choose(c)},icon={Icon(Icons.Default.Place,null)},label={Text(c)}) } }
 NavHost(nav,CityScreen.Categories.name,Modifier.weight(1f)) {
 composable(CityScreen.Categories.name) { LazyColumn(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {item {Text("Выберите, куда сходить",style=MaterialTheme.typography.headlineSmall)};items(CityData.categories){c-> ElevatedCard(onClick={choose(c)},modifier=Modifier.fillMaxWidth()){ Column(Modifier.padding(24.dp)){Text(c,style=MaterialTheme.typography.titleLarge);Text("3 места")}}} } }
 composable(CityScreen.Places.name) { Row(Modifier.fillMaxSize()) { Places(state,Modifier.weight(1f)){vm.selectPlace(it);if(!wide)nav.navigate(CityScreen.Details.name)};if(wide) {VerticalDivider();Details(state.place,Modifier.weight(1.3f))} } }
 composable(CityScreen.Details.name) { if(wide) {Row {Places(state,Modifier.weight(1f)){vm.selectPlace(it)};Details(state.place,Modifier.weight(1.3f))}} else Details(state.place,Modifier.fillMaxSize()) }
 }
 }
 }
}
@Composable fun Places(state:CityUiState,modifier:Modifier,onClick:(Place)->Unit) { LazyColumn(modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {items(CityData.places.filter{it.category==state.category},key={it.id}) {p-> ElevatedCard(onClick={onClick(p)},modifier=Modifier.fillMaxWidth()) {Image(painterResource(p.photo),p.title,Modifier.fillMaxWidth().height(150.dp),contentScale=ContentScale.Crop);Column(Modifier.padding(16.dp)){Text(p.title,style=MaterialTheme.typography.titleLarge);Text(p.address)}}} } }
@Composable fun Details(p:Place,modifier:Modifier) { LazyColumn(modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {item {Image(painterResource(p.photo),p.title,Modifier.fillMaxWidth().height(240.dp),contentScale=ContentScale.Crop)};item {Text(p.title,style=MaterialTheme.typography.headlineMedium)};item{Text(p.address)};item{Text(p.description)};item{Text("Источник: "+p.source,style=MaterialTheme.typography.bodySmall)} } }
