package com.ispc.testace.ui.registro;

import androidx.test.espresso.accessibility.AccessibilityChecks;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Flujo crítico 2: Registro con datos inválidos (prueba negativa).
 * La validación ocurre en el cliente, antes de llamar a la API:
 * el test no necesita servidor ni internet.
 */
@RunWith(AndroidJUnit4.class)
public class RegisterUiTest {

    @BeforeClass
    public static void habilitarAccesibilidad() {
        AccessibilityChecks.enable();
    }

    @Rule
    public ActivityScenarioRule<RegisterActivity> activityRule =
            new ActivityScenarioRule<>(RegisterActivity.class);

    @Test
    public void registrarConDatosInvalidos_muestraErroresYNoAvanza() {
        // Arrange
        RegisterScreen registro = new RegisterScreen();
        registro.verificarFormularioVisible();

        // Act: nombre y apellido vacíos, email mal formado,
        // contraseña de 7 caracteres y confirmación distinta
        registro.escribirEmail("correo-invalido")
                .escribirPassword("1234567")
                .escribirConfirmarPassword("abcdefg")
                .hacerClickRegistrarse();

        // Assert: aparece cada mensaje en su campo y seguimos en el formulario
        registro.verificarErrorNombre("Ingresá tu nombre")
                .verificarErrorApellido("Ingresá tu apellido")
                .verificarErrorEmail("Email inválido")
                .verificarErrorPassword("Mínimo 8 caracteres")
                .verificarErrorConfirmarPassword("Las contraseñas no coinciden")
                .verificarFormularioVisible();
    }
}
