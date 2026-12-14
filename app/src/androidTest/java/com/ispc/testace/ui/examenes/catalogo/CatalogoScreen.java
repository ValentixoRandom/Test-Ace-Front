package com.ispc.testace.ui.examenes.catalogo;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import com.ispc.testace.R;

/**
 * Screen Object del Catálogo de exámenes.
 * Se prueba lo que NO depende del servidor: el filtro "Creador" usa una lista local
 * (R.array.creador_array) y el botón "Limpiar" restaura los textos de los chips.
 */
public class CatalogoScreen {

    public CatalogoScreen verificarPantallaVisible() {
        onView(withText("Buscar Exámenes")).check(matches(isDisplayed()));
        onView(withId(R.id.chipCategoria)).check(matches(isDisplayed()));
        onView(withId(R.id.chipNivel)).check(matches(isDisplayed()));
        onView(withId(R.id.chipCreador)).check(matches(isDisplayed()));
        onView(withId(R.id.rvExamenes)).check(matches(isDisplayed()));
        return this;
    }

    /** Abre el menú del chip "Creador" y elige una opción (el menú es un PopupMenu de la plataforma). */
    public CatalogoScreen elegirCreador(String opcion) {
        onView(withId(R.id.chipCreador)).perform(scrollTo(), click());
        onView(withText(opcion)).inRoot(isPlatformPopup()).perform(click());
        return this;
    }

    public CatalogoScreen verificarFiltroCreador(String textoEsperado) {
        onView(withId(R.id.chipCreador)).check(matches(withText(textoEsperado)));
        return this;
    }

    public CatalogoScreen limpiarFiltros() {
        onView(withId(R.id.chipLimpiar)).perform(scrollTo(), click());
        return this;
    }

    /** Botón "Navegar hacia arriba" de la Toolbar (vuelve a la Activity padre). */
    public CatalogoScreen volverAlInicio() {
        onView(withContentDescription(androidx.appcompat.R.string.abc_action_bar_up_description))
                .perform(click());
        return this;
    }
}
