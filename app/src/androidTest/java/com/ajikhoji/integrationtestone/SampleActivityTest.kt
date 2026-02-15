package com.ajikhoji.integrationtestone

import android.util.Log
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.filterToOne
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.isNotDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onChildren
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onParent
import androidx.compose.ui.test.onSibling
import androidx.compose.ui.test.onSiblings
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.printToString
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SampleActivityTest {

    @get:Rule
    val c = createAndroidComposeRule<MainActivity>()

    @Test
    fun incrementCounterValue() {
        c.onNodeWithTag("increase").performClick()
        c.onNodeWithTag("count").assertTextEquals("1")
    }

    @Test
    fun ensureNonNegativeCounterValue() {
        repeat(5) {
            c.onNodeWithTag("increase").performClick()
            Thread.sleep(400)
        }
        c.onNodeWithTag("count").assertTextEquals("5")
        repeat(8) {
            c.onNodeWithTag("decrease").performClick()
            Thread.sleep(400)
        }
        c.onNodeWithTag("count").assertTextEquals("0")
    }

    @Test
    fun ensureMaxLimitBoundIsRespected() {
        repeat(25) {
            c.onNodeWithTag("increase").performClick()
            Thread.sleep(400)
        }
        c.onNodeWithTag("count").assertTextEquals("20")
    }

    @Test
    fun incrementColdDrinkToFour() {
        val itemName = "Cold drink"
        c.onNodeWithTag("goto cart").performClick()
        c.waitForIdle()
        Thread.sleep(2000)

        c.onNodeWithTag("ordered item list").performScrollToNode(hasText(itemName))
        c.waitForIdle()
        Thread.sleep(2000)

        c.onNodeWithText(itemName).assertIsDisplayed()
        Thread.sleep(400)

        repeat(4) {
            c.onNodeWithText(itemName)
                .onSiblings()
                .filterToOne(hasTestTag("adjuster"))
                .onChildren()
                .filterToOne(hasTestTag("increase"))
                .performClick()
            c.waitForIdle()
            Thread.sleep(400)
        }

        c.onNodeWithText(itemName)
            .onSiblings()
            .filterToOne(hasTestTag("adjuster"))
            .onChildren()
            .filterToOne(hasTestTag("count"))
            .assertTextEquals("4")
        Thread.sleep(400)
    }

}