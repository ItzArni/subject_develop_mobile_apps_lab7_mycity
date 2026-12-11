package ru.kemsu.mobile.lab7.city
import org.junit.Test
import org.junit.Assert.*
class CityViewModelTest {
 @Test fun categoriesContainThreePlacesAndUniqueIds() { assertEquals(5,CityData.categories.size);CityData.categories.forEach{c->assertEquals(3,CityData.places.count{it.category==c})};assertEquals(15,CityData.places.map{it.id}.toSet().size) }
 @Test fun switchingCategorySelectsFirstPlaceAndIgnoresForeignSelection() { val vm=CityViewModel();vm.selectCategory("Парки");assertEquals("Парки",vm.uiState.value.place.category);val before=vm.uiState.value;vm.selectPlace(CityData.places.first());assertEquals(before,vm.uiState.value);vm.selectCategory("invalid");assertEquals(before,vm.uiState.value) }
}
