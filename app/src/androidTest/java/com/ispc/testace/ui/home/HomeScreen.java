package com.ispc.testace.ui.home;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.contrib.DrawerActions;
import androidx.test.espresso.contrib.NavigationViewActions;

import com.ispc.testace.R;

/**
 * Screen Object de Home (Activity con menú lateral / Navigation Drawer).
 * Usa espresso-contrib para abrir el drawer y elegir una opción del menú.
 */
public class HomeScreen {

    public HomeScreen verificarVisible() {
        onView(withId(R.id.drawer_layout)).check(matches(isDisplayed()));
        return this;
    }

    /** Sirve para comprobar que NO se navegó a Home (por ejemplo, tras un login inválido). */
    public HomeScreen verificarNoVisible() {
        onView(withId(R.id.drawer_layout)).check(doesNotExist());
        return this;
    }

    public HomeScreen abrirMenuLateral() {
        onView(withId(R.id.drawer_layout)).perform(DrawerActions.open());
        return this;
    }

    public HomeScreen irACatalogo() {
        onView(withId(R.id.nav_view)).perform(NavigationViewActions.navigateTo(R.id.nav_catalogo));
        return this;
    }
}
