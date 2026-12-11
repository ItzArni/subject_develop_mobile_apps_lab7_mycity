package ru.kemsu.mobile.lab7.city
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
class CityNavigationTest {
 @get:Rule val rule=createAndroidComposeRule<MainActivity>()
 @Test fun categorySelectionDetailsAndRecreation() { rule.onAllNodesWithText("Парки").onLast().performClick();rule.onAllNodesWithText("Парк Ангелов").onFirst().performClick();rule.onAllNodesWithText("Парк Ангелов").onFirst().assertIsDisplayed();rule.activityRule.scenario.recreate();rule.onAllNodesWithText("Парк Ангелов").onFirst().assertIsDisplayed() }
}
