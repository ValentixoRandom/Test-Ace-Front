package com.ispc.testace.ui.login;

import androidx.test.espresso.accessibility.AccessibilityChecks;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.ispc.testace.ui.home.HomeScreen;

import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Flujo crítico 1: Login.
 * Los dos tests son deterministas: no dependen del servidor ni de internet.
 * Patrón AAA (Arrange - Act - Assert) y nombres condicion_resultadoEsperado.
 */
@RunWith(AndroidJUnit4.class)
public class LoginFlujosUiTest {

    @BeforeClass
    public static void habilitarAccesibilidad() {
        AccessibilityChecks.enable();
    }

    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Test
    public void ingresarConCamposVacios_permaneceEnLogin() {
        // Arrange
        LoginScreen login = new LoginScreen();
        HomeScreen home = new HomeScreen();
        login.verificarCamposVisibles();

        // Act: se toca "Ingresar" sin completar nada
        login.hacerClickIngresar();

        // Assert: seguimos en Login y NO se abrió Home
        login.verificarCamposVisibles();
        home.verificarNoVisible();
    }

    @Test
    public void omitirLogin_abreHomeComoInvitado() {
        // Arrange
        LoginScreen login = new LoginScreen();
        HomeScreen home = new HomeScreen();
        login.verificarCamposVisibles();

        // Act
        login.hacerClickOmitir();

        // Assert
        home.verificarVisible();
    }
}
