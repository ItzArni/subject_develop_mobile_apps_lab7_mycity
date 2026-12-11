package ru.kemsu.mobile.lab7.city
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CityUiState(val category:String=CityData.categories.first(),val place:Place=CityData.places.first())
class CityViewModel:ViewModel() {
 private val _uiState=MutableStateFlow(CityUiState())
 val uiState=_uiState.asStateFlow()
 fun selectCategory(category:String) { if(category !in CityData.categories)return
  _uiState.value=CityUiState(category,CityData.places.first{it.category==category}) }
 fun selectPlace(place:Place) { if(place.category==_uiState.value.category)_uiState.value=_uiState.value.copy(place=place) }
}
