package com.ispc.testace.ui.registro;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

import com.ispc.testace.R;

/**
 * Screen Object de Registro.
 * El formulario está dentro de un ScrollView, por eso se usa scrollTo() antes de interactuar.
 */
public class RegisterScreen {

    // ---- Acciones ----
    public RegisterScreen escribirNombre(String texto) {
        return escribir(R.id.etNombre, texto);
    }

    public RegisterScreen escribirApellido(String texto) {
        return escribir(R.id.etApellido, texto);
    }

    public RegisterScreen escribirEmail(String texto) {
        return escribir(R.id.etEmail, texto);
    }

    public RegisterScreen escribirPassword(String texto) {
        return escribir(R.id.etPassword, texto);
    }

    public RegisterScreen escribirConfirmarPassword(String texto) {
        return escribir(R.id.etConfirmarPassword, texto);
    }

    public RegisterScreen hacerClickRegistrarse() {
        onView(withId(R.id.btnRegistrarse)).perform(scrollTo(), click());
        return this;
    }

    // ---- Verificaciones ----
    public RegisterScreen verificarFormularioVisible() {
        onView(withId(R.id.btnRegistrarse)).perform(scrollTo()).check(matches(isDisplayed()));
        return this;
    }

    public RegisterScreen verificarErrorNombre(String mensaje) {
        return verificarError(R.id.tilNombre, mensaje);
    }

    public RegisterScreen verificarErrorApellido(String mensaje) {
        return verificarError(R.id.tilApellido, mensaje);
    }

    public RegisterScreen verificarErrorEmail(String mensaje) {
        return verificarError(R.id.tilEmail, mensaje);
    }

    public RegisterScreen verificarErrorPassword(String mensaje) {
        return verificarError(R.id.tilPassword, mensaje);
    }

    public RegisterScreen verificarErrorConfirmarPassword(String mensaje) {
        return verificarError(R.id.tilConfirmarPassword, mensaje);
    }

    // ---- Auxiliares privados ----
    private RegisterScreen escribir(int idCampo, String texto) {
        onView(withId(idCampo)).perform(scrollTo(), typeText(texto), closeSoftKeyboard());
        return this;
    }

    /**
     * Busca el mensaje de error SOLO dentro del TextInputLayout indicado.
     * Así no se confunde con otro texto igual en otra parte de la pantalla.
     */
    private RegisterScreen verificarError(int idTextInputLayout, String mensaje) {
        onView(allOf(withText(mensaje), isDescendantOfA(withId(idTextInputLayout))))
                .perform(scrollTo())
                .check(matches(isDisplayed()));
        return this;
    }
}
