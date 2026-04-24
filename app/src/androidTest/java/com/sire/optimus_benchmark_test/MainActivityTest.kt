package com.sire.optimus_benchmark_test

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class MainActivityTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun cashAppButtonClick_keepsScreenResponsive() {
        composeTestRule.onNodeWithText("CashApp").performClick()
        composeTestRule.onNodeWithText("CashApp").performClick()
    }
}
