
package com.example.citafacil;

import android.widget.EditText;
import android.widget.Button;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@RunWith(AndroidJUnit4.class)
public class InicioSesionUITest {

    @Rule
    public ActivityScenarioRule<InicioSesion> activityRule =
            new ActivityScenarioRule<>(InicioSesion.class);

    // Comprobar que aparece la pantalla de inicio de sesión
    @Test
    public void comprobarPantallaInicioSesion() {

        Espresso.onView(withId(R.id.P1_TextoCorreo))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P1_TextoContrasena))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P1_BotonIniciar))
                .check(matches(isDisplayed()));
    }

    // Comprobar error cuando el correo está vacío
    @Test
    public void comprobarCorreoVacio() {

        activityRule.getScenario().onActivity(activity -> {

            EditText correo =
                    activity.findViewById(R.id.P1_TextoCorreo);

            Button boton =
                    activity.findViewById(R.id.P1_BotonIniciar);

            correo.setText("");

            boton.performClick();

            assertThat(
                    correo.getError(),
                    is("Introduce tu correo electrónico")
            );
        });
    }

    // Comprobar error cuando el correo tiene un formato incorrecto
    @Test
    public void comprobarCorreoIncorrecto() {

        activityRule.getScenario().onActivity(activity -> {

            EditText correo =
                    activity.findViewById(R.id.P1_TextoCorreo);

            Button boton =
                    activity.findViewById(R.id.P1_BotonIniciar);

            correo.setText("correoIncorrecto");

            boton.performClick();

            assertThat(
                    correo.getError(),
                    is("Introduce un correo válido")
            );
        });
    }

    // Comprobar error cuando la contraseña está vacía
    @Test
    public void comprobarContrasenaVacia() {

        activityRule.getScenario().onActivity(activity -> {

            EditText correo =
                    activity.findViewById(R.id.P1_TextoCorreo);

            EditText contrasena =
                    activity.findViewById(R.id.P1_TextoContrasena);

            Button boton =
                    activity.findViewById(R.id.P1_BotonIniciar);

            correo.setText("sergio@gmail.com");
            contrasena.setText("");

            boton.performClick();

            assertThat(
                    contrasena.getError(),
                    is("Introduce tu contraseña")
            );
        });
    }
}
