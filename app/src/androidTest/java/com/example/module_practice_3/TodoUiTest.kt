package com.example.module_practice_3

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.espresso.Espresso.pressBack
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    // Task 8.3: All 3 tasks from JSON are displayed
    @Test
    fun allThreeTasksFromJsonAreDisplayed() {
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // Task 8.4: Checkbox toggles status
    @Test
    fun checkboxTogglesStatus() {
        // "Купить молоко" starts as NOT completed
        composeRule.onNodeWithTag("checkbox_1").performClick()

        // Open detail and verify it now says "Выполнено"
        composeRule.onNodeWithText("Купить молоко").performClick()
        composeRule.onNodeWithText("Выполнено").assertIsDisplayed()
    }

    // Task 8.5: Navigation List -> Detail -> List
    @Test
    fun navigationListToDetailToList() {
        // List -> Detail
        composeRule.onNodeWithText("Купить молоко").performClick()
        composeRule.onNodeWithTag("detail_title").assertIsDisplayed()
        composeRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()

        // Detail -> List
        pressBack()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
