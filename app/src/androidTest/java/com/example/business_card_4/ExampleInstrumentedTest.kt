package com.example.business_card_4

import androidx.activity.ComponentActivity
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.domain.repository.TodoRepository
import com.example.business_card_4.domain.usecase.GetTodosUseCase
import com.example.business_card_4.domain.usecase.ToggleTodoUseCase
import com.example.business_card_4.presentation.ui.screen.HomeScreen
import com.example.business_card_4.presentation.viewmodel.TodoViewModel
import com.example.business_card_4.ui.theme.Business_card_4Theme
import org.json.JSONArray

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Rule

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun readTitlesFromJson(): List<String> {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val text = context.assets.open("todos.json").bufferedReader().use { it.readText() }
        val array = JSONArray(text)
        return List(array.length()) { index -> array.getJSONObject(index).getString("title") }
    }

    private fun checkboxCount(): Int =
        composeTestRule.onAllNodes(isToggleable()).fetchSemanticsNodes().size

    private fun firstCheckboxIsOn(): Boolean {
        val node = composeTestRule.onAllNodes(isToggleable())[0].fetchSemanticsNode()
        return node.config[SemanticsProperties.ToggleableState] == ToggleableState.On
    }

    private fun waitForListLoaded(expectedCount: Int) {
        composeTestRule.waitUntil(timeoutMillis = 5_000) { checkboxCount() == expectedCount }
    }

    @Test
    fun list_showsAllThreeTodosFromJson() {
        val titles = readTitlesFromJson()
        assertEquals(3, titles.size)

        waitForListLoaded(titles.size)

        titles.forEach { title ->
            composeTestRule.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test
    fun checkbox_togglesStatus() {
        waitForListLoaded(readTitlesFromJson().size)

        val before = firstCheckboxIsOn()

        composeTestRule.onAllNodes(isToggleable())[0].performClick()
        composeTestRule.waitUntil(timeoutMillis = 5_000) { firstCheckboxIsOn() != before }
        assertEquals(!before, firstCheckboxIsOn())

        composeTestRule.onAllNodes(isToggleable())[0].performClick()
        composeTestRule.waitUntil(timeoutMillis = 5_000) { firstCheckboxIsOn() == before }
        assertEquals(before, firstCheckboxIsOn())
    }

    @Test
    fun navigateToDetailAndBack() {
        val titles = readTitlesFromJson()
        val title = titles.first()
        waitForListLoaded(titles.size)

        // нажимаем на задачу
        composeTestRule.onNodeWithText(title).performClick()

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            checkboxCount() == 0 &&
                    composeTestRule.onAllNodesWithText(title).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText(title).assertIsDisplayed()
        composeTestRule.onNodeWithText("Описание:", substring = true).assertIsDisplayed()


        composeTestRule.onNode(hasClickAction()).performClick()

        waitForListLoaded(titles.size)
        titles.forEach { composeTestRule.onNodeWithText(it).assertIsDisplayed() }
        composeTestRule.onNodeWithText("Описание:", substring = true).assertDoesNotExist()
    }
}