package com.ajikhoji.integrationtestone

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.filterToOne
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onChildren
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SampleTesting {

    @get:Rule
    val c = createComposeRule()

    @Test
    fun testCountIncreasedToTwo() {
        c.setContent {
            Home()
        }
        c.onNodeWithTag("adjuster")
            .onChildren()
            .filterToOne(hasTestTag("increase"))
            .assertIsDisplayed()
            .performClick()
            .performClick()
        c.onNodeWithTag("adjuster")
            .onChildren()
            .filterToOne(hasTestTag("count"))
            .assertTextEquals("2")
    }

    @Test
    fun testCountIsNonNegative() {
        c.setContent {
            Home()
        }
        repeat(7) {
            c.onNodeWithTag("adjuster", useUnmergedTree = true)
                .onChildren()
                .filterToOne(hasTestTag("increase"))
                .performClick()
            Thread.sleep(500)
        }
        c.onNodeWithTag("count").assertTextEquals("7")
        repeat(11) {
            c.onNodeWithTag("adjuster", useUnmergedTree = true)
                .onChildren()
                .filterToOne(hasTestTag("decrease"))
                .performClick()
            Thread.sleep(500)
        }
        c.onNodeWithTag("adjuster")
            .onChildren()
            .filterToOne(hasTestTag("count"))
            .assertTextEquals("0")
    }

    @Test
    fun testCountIs20AtMax() {
        c.setContent {
            Home()
        }
        repeat(25) {
            c.onNodeWithTag("adjuster")
                .onChildren()
                .filterToOne(hasTestTag("increase"))
                .performClick()
            Thread.sleep(300)
        }
        c.onNodeWithTag("count").assertTextEquals("20")
    }

}