package com.example.racetracker
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
class RaceControlsTest {
    @get:Rule val rule=createAndroidComposeRule<MainActivity>()
    @Test fun startPauseAndReset() {
        rule.onNodeWithText("Start").performClick()
        rule.onNodeWithText("Pause").assertIsDisplayed().performClick()
        rule.onNodeWithText("Reset").performClick()
        rule.onNodeWithText("Start").assertIsDisplayed()
        rule.onAllNodesWithText("0%").assertCountEquals(2)
    }
}
