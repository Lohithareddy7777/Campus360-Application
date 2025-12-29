package com.example.campus360

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.campus360.MainActivity
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun homeScreen_isVisibleOnLaunch() {
        composeTestRule.onNodeWithText("Campus360")
            .assertExists()
    }
}
