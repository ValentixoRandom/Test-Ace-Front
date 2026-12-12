package com.ispc.testace.ui.examenes.catalogo;

import androidx.test.espresso.accessibility.AccessibilityChecks;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.ispc.testace.ui.home.HomeScreen;
import com.ispc.testace.ui.login.LoginActivity;
import com.ispc.testace.ui.login.LoginScreen;

import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Flujo crítico 3: Invitado -> Home -> Catálogo -> filtrar por creador -> limpiar -> volver.
 * Recorre tres Activities (Login, Home y Catálogo) y comprueba la navegación hija -> padre.
 * No valida los datos que vienen de la API (eso corresponde a los tests de red con MockWebServer).
 */
@RunWith(AndroidJUnit4.class)
public class CatalogoUiTest {

    @BeforeClass
    public static void habilitarAccesibilidad() {
        AccessibilityChecks.enable();
    }

    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Test
    public void invitadoFiltraCatalogoPorCreador_limpiaYVuelveAHome() {
        // Arrange
        LoginScreen login = new LoginScreen();
        HomeScreen home = new HomeScreen();
        CatalogoScreen catalogo = new CatalogoScreen();

        // Act 1: entrar como invitado y abrir el Catálogo desde el menú lateral
        login.hacerClickOmitir();
        home.verificarVisible()
                .abrirMenuLateral()
                .irACatalogo();

        // Assert 1
        catalogo.verificarPantallaVisible();

        // Act 2 + Assert 2: filtrar por creador y comprobar el texto del chip
        catalogo.elegirCreador("Estudiante")
                .verificarFiltroCreador("Estudiante");

        // Act 3 + Assert 3: limpiar filtros restaura el texto original
        catalogo.limpiarFiltros()
                .verificarFiltroCreador("Creador");

        // Act 4 + Assert 4: el botón "arriba" vuelve a Home (Activity padre)
        catalogo.volverAlInicio();
        home.verificarVisible();
    }
}
