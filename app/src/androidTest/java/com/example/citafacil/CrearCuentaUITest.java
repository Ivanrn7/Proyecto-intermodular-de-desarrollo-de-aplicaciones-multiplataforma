
package com.example.citafacil;

import android.widget.EditText;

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
public class CrearCuentaUITest {

    @Rule
    public ActivityScenarioRule<CrearCuenta> activityRule =
            new ActivityScenarioRule<>(CrearCuenta.class);

    // Comprobar que aparecen los elementos principales
    @Test
    public void comprobarPantallaCrearCuenta() {

        Espresso.onView(withId(R.id.P2_TextoNombre))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P2_TextoCorreo))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P2_TextoContrasena))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P2_BotonCrearCuenta))
                .check(matches(isDisplayed()));
    }

    // Comprobar nombre vacío
    @Test
    public void comprobarNombreVacio() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(nombre.getError(), is("Introduce tu nombre"));
        });
    }

    // Comprobar correo vacío
    @Test
    public void comprobarCorreoVacio() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);
            EditText correo = activity.findViewById(R.id.P2_TextoCorreo);

            nombre.setText("Sergio");

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(correo.getError(), is("Introduce tu correo"));
        });
    }

    // Comprobar formato incorrecto del correo
    @Test
    public void comprobarCorreoIncorrecto() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);
            EditText correo = activity.findViewById(R.id.P2_TextoCorreo);

            nombre.setText("Sergio");
            correo.setText("correoIncorrecto");

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(correo.getError(), is("Introduce un correo válido"));
        });
    }

    // Comprobar contraseña vacía
    @Test
    public void comprobarContrasenaVacia() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);
            EditText correo = activity.findViewById(R.id.P2_TextoCorreo);
            EditText contrasena = activity.findViewById(R.id.P2_TextoContrasena);

            nombre.setText("Sergio");
            correo.setText("sergio@gmail.com");

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(contrasena.getError(), is("Introduce una contraseña"));
        });
    }

    // Comprobar contraseña inferior a 8 caracteres
    @Test
    public void comprobarContrasenaCorta() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);
            EditText correo = activity.findViewById(R.id.P2_TextoCorreo);
            EditText contrasena = activity.findViewById(R.id.P2_TextoContrasena);

            nombre.setText("Sergio");
            correo.setText("sergio@gmail.com");
            contrasena.setText("12345");

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(contrasena.getError(), is("Mínimo 8 caracteres"));
        });
    }

    // Comprobar que las contraseñas coinciden
    @Test
    public void comprobarContrasenasDiferentes() {

        activityRule.getScenario().onActivity(activity -> {

            EditText nombre = activity.findViewById(R.id.P2_TextoNombre);
            EditText correo = activity.findViewById(R.id.P2_TextoCorreo);
            EditText contrasena = activity.findViewById(R.id.P2_TextoContrasena);
            EditText contrasena2 = activity.findViewById(R.id.P2_TextoContrasena2);

            nombre.setText("Sergio");
            correo.setText("sergio@gmail.com");
            contrasena.setText("12345678");
            contrasena2.setText("87654321");

            activity.findViewById(R.id.P2_BotonCrearCuenta).performClick();

            assertThat(
                    contrasena2.getError(),
                    is("Las contraseñas no coinciden")
            );
        });
    }
}
