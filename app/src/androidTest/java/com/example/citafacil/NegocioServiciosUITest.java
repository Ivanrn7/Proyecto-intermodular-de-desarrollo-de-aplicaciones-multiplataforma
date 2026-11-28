
package com.example.citafacil;

import android.widget.TextView;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.Intents;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@RunWith(AndroidJUnit4.class)
public class NegocioServiciosUITest {

    @Rule
    public ActivityScenarioRule<NegocioServicios> activityRule =
            new ActivityScenarioRule<>(NegocioServicios.class);

    // Comprobar que aparecen los elementos principales
    @Test
    public void comprobarPantallaNegocioServicios() {

        Espresso.onView(withId(R.id.P4_BotonAtras))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.p4_BotonCorte))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.p4_BotonAfeitado))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.p4_BotonVolver))
                .check(matches(isDisplayed()));
    }

    // Comprobar navegación al seleccionar Corte de pelo
    @Test
    public void comprobarServicioCortePelo() {

        Intents.init();

        try {
            activityRule.getScenario().onActivity(activity -> {
                TextView corte =
                        activity.findViewById(R.id.p4_BotonCorte);

                corte.performClick();
            });

            intended(hasComponent(NegocioHoraYFecha.class.getName()));

            intended(hasExtra(
                    "SERVICIO_SELECCIONADO",
                    "Corte de pelo"
            ));

        } finally {
            Intents.release();
        }
    }

    // Comprobar navegación al seleccionar Afeitado
    @Test
    public void comprobarServicioAfeitado() {

        Intents.init();

        try {
            activityRule.getScenario().onActivity(activity -> {
                TextView afeitado =
                        activity.findViewById(R.id.p4_BotonAfeitado);

                afeitado.performClick();
            });

            intended(hasComponent(NegocioHoraYFecha.class.getName()));

            intended(hasExtra(
                    "SERVICIO_SELECCIONADO",
                    "Afeitado"
            ));

        } finally {
            Intents.release();
        }
    }

    // Comprobar que el botón inferior vuelve a la pantalla principal
    @Test
    public void comprobarBotonVolverInferior() {

        Intents.init();

        try {
            activityRule.getScenario().onActivity(activity -> {
                activity.findViewById(R.id.p4_BotonVolver).performClick();
            });

            intended(hasComponent(PantallaPrincipal.class.getName()));

        } finally {
            Intents.release();
        }
    }

    // Comprobar que la flecha superior vuelve a la pantalla principal
    @Test
    public void comprobarBotonAtrasSuperior() {

        Intents.init();

        try {
            activityRule.getScenario().onActivity(activity -> {
                activity.findViewById(R.id.P4_BotonAtras).performClick();
            });

            intended(hasComponent(PantallaPrincipal.class.getName()));

        } finally {
            Intents.release();
        }
    }
}
