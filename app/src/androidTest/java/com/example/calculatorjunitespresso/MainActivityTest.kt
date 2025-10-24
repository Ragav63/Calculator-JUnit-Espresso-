package com.example.calculatorjunitespresso

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Test
    fun testAddition() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.etNumber1)).perform(typeText("5"), closeSoftKeyboard())
        onView(withId(R.id.etNumber2)).perform(typeText("3"), closeSoftKeyboard())
        onView(withId(R.id.btnAdd)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("8")))
    }

    @Test
    fun testSubtraction() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.etNumber1)).perform(typeText("10"), closeSoftKeyboard())
        onView(withId(R.id.etNumber2)).perform(typeText("4"), closeSoftKeyboard())
        onView(withId(R.id.btnSubtract)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("6")))
    }

    @Test
    fun testMultiplication() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.etNumber1)).perform(typeText("3"), closeSoftKeyboard())
        onView(withId(R.id.etNumber2)).perform(typeText("7"), closeSoftKeyboard())
        onView(withId(R.id.btnMultiply)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("21")))
    }

    @Test
    fun testDivision() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.etNumber1)).perform(typeText("10"), closeSoftKeyboard())
        onView(withId(R.id.etNumber2)).perform(typeText("2"), closeSoftKeyboard())
        onView(withId(R.id.btnDivide)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("5")))
    }

    @Test
    fun testDivisionByZeroShowsError() {
        ActivityScenario.launch(MainActivity::class.java)
        onView(withId(R.id.etNumber1)).perform(typeText("5"), closeSoftKeyboard())
        onView(withId(R.id.etNumber2)).perform(typeText("0"), closeSoftKeyboard())
        onView(withId(R.id.btnDivide)).perform(click())
        // Expect that some error text is displayed, adjust this to your UI (e.g., a Toast or TextView)
        onView(withId(R.id.tvResult)).check(matches(withText("Cannot divide by zero")))
    }
}
