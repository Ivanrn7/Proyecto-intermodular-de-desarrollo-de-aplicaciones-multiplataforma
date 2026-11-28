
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
public class PantallaPrincipalUITest {

    @Rule
    public ActivityScenarioRule<PantallaPrincipal> activityRule =
            new ActivityScenarioRule<>(PantallaPrincipal.class);

    // Comprobar que aparecen los elementos principales
    @Test
    public void comprobarPantallaPrincipal() {

        Espresso.onView(withId(R.id.P3_TextoBienvenida))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_TextoBuscar))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonBuscar))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_Notificacion))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_Listado))
                .check(matches(isDisplayed()));
    }

    // Comprobar que aparecen las ocho categorías
    @Test
    public void comprobarCategorias() {

        Espresso.onView(withId(R.id.P3_BotonPeluqueria))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonSalud))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonEstetica))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonDeporte))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonOtros))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonRestauracion))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonMascotas))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonMas))
                .check(matches(isDisplayed()));
    }

    // Comprobar que aparecen los botones de navegación inferior
    @Test
    public void comprobarBarraNavegacion() {

        Espresso.onView(withId(R.id.P3_BotonHome))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonCalendario))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonFavoritos))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P3_BotonUsuario))
                .check(matches(isDisplayed()));
    }

    // Comprobar que el buscador no permite realizar búsquedas vacías
    @Test
    public void comprobarBusquedaVacia() {

        activityRule.getScenario().onActivity(activity -> {

            EditText buscador =
                    activity.findViewById(R.id.P3_TextoBuscar);

            buscador.setText("");

            activity.findViewById(R.id.P3_BotonBuscar).performClick();

            assertThat(
                    buscador.getError(),
                    is("Escribe qué estás buscando")
            );
        });
    }
}
