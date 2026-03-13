package com.example.androiduitesting;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.is;

import androidx.test.espresso.action.ViewActions;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class ShowActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> scenario =
            new ActivityScenarioRule<>(MainActivity.class);

    // Helper: adds a city via the UI
    private void addCity(String cityName) {
        onView(withId(R.id.button_add)).perform(click());
        onView(withId(R.id.editText_name)).perform(ViewActions.typeText(cityName));
        onView(withId(R.id.button_confirm)).perform(click());
    }

    /**
     * Test 1: Check whether the activity correctly switches to ShowActivity
     * when a city is tapped in the list.
     * We verify that the back button (unique to ShowActivity) is displayed.
     */
    @Test
    public void testActivitySwitch() {
        addCity("Lahore");

        // Click the city item in the ListView
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // button_back only exists in ShowActivity — if it's visible, we switched successfully
        onView(withId(R.id.button_back)).check(matches(isDisplayed()));
    }

    /**
     * Test 2: Check whether the city name displayed in ShowActivity
     * matches the city that was clicked.
     */
    @Test
    public void testCityNameConsistency() {
        addCity("Karachi");

        // Navigate to ShowActivity by clicking the list item
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // The TextView in ShowActivity should display the exact city name
        onView(withId(R.id.text_city_name)).check(matches(withText("Karachi")));
    }

    /**
     * Test 3: Check that the back button in ShowActivity returns to MainActivity.
     * We verify by checking that the city list (unique to MainActivity) is visible again.
     */
    @Test
    public void testBackButton() {
        addCity("Islamabad");

        // Navigate to ShowActivity
        onData(is(instanceOf(String.class)))
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // Press the BACK button in ShowActivity
        onView(withId(R.id.button_back)).perform(click());

        // city_list only exists in MainActivity — visible means we're back
        onView(withId(R.id.city_list)).check(matches(isDisplayed()));
    }
}