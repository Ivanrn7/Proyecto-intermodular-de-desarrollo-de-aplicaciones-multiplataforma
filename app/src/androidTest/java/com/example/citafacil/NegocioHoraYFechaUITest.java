package com.example.citafacil;

import android.widget.CalendarView;
import android.widget.TimePicker;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.Intents;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Calendar;

import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@RunWith(AndroidJUnit4.class)
public class NegocioHoraYFechaUITest {

    @Rule
    public ActivityScenarioRule<NegocioHoraYFecha> activityRule =
            new ActivityScenarioRule<>(NegocioHoraYFecha.class);

    // 1. Comprobar que aparecen los elementos principales
    @Test
    public void comprobarPantallaFechaHora() {

        Espresso.onView(withId(R.id.P5_Calendario))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P5_Hora))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P5_BotonContinuar))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.P5_BotonAtras))
                .check(matches(isDisplayed()));
    }

    // 2. Comprobar que el calendario muestra la fecha actual
    @Test
    public void comprobarFechaInicial() {

        activityRule.getScenario().onActivity(activity -> {

            CalendarView calendario =
                    activity.findViewById(R.id.P5_Calendario);

            Calendar fechaActual = Calendar.getInstance();
            Calendar fechaCalendario = Calendar.getInstance();

            fechaCalendario.setTimeInMillis(calendario.getDate());

            assertThat(
                    fechaCalendario.get(Calendar.YEAR),
                    is(fechaActual.get(Calendar.YEAR))
            );

            assertThat(
                    fechaCalendario.get(Calendar.MONTH),
                    is(fechaActual.get(Calendar.MONTH))
            );

            assertThat(
                    fechaCalendario.get(Calendar.DAY_OF_MONTH),
                    is(fechaActual.get(Calendar.DAY_OF_MONTH))
            );
        });
    }

    // 3. Comprobar que se puede seleccionar otra fecha
    @Test
    public void comprobarSeleccionFecha() {

        Intents.init();

        try {
            Calendar fecha = Calendar.getInstance();
            fecha.add(Calendar.DAY_OF_MONTH, 7);

            int ano = fecha.get(Calendar.YEAR);
            int mes = fecha.get(Calendar.MONTH);
            int dia = fecha.get(Calendar.DAY_OF_MONTH);

            activityRule.getScenario().onActivity(activity -> {

                CalendarView calendario =
                        activity.findViewById(R.id.P5_Calendario);

                calendario.setDate(fecha.getTimeInMillis());

                activity.findViewById(R.id.P5_BotonContinuar).performClick();
            });

            intended(hasComponent(ConfirmarCita.class.getName()));
            intended(hasExtra("AÑO", ano));
            intended(hasExtra("MES", mes));
            intended(hasExtra("DIA", dia));

        } finally {
            Intents.release();
        }
    }

    // 4. Comprobar que se puede seleccionar una hora
    @Test
    public void comprobarSeleccionHora() {

        Intents.init();

        try {
            int hora = 15;
            int minuto = 30;

            activityRule.getScenario().onActivity(activity -> {

                TimePicker selector =
                        activity.findViewById(R.id.P5_Hora);

                selector.setHour(hora);
                selector.setMinute(minuto);

                activity.findViewById(R.id.P5_BotonContinuar).performClick();
            });

            intended(hasComponent(ConfirmarCita.class.getName()));
            intended(hasExtra("HORA", hora));
            intended(hasExtra("MINUTO", minuto));

        } finally {
            Intents.release();
        }
    }

    // 5. Comprobar que se envían todos los datos de fecha y hora
    @Test
    public void comprobarDatosEnviadosConfirmarCita() {

        Intents.init();

        try {
            Calendar fecha = Calendar.getInstance();
            fecha.add(Calendar.DAY_OF_MONTH, 3);

            int ano = fecha.get(Calendar.YEAR);
            int mes = fecha.get(Calendar.MONTH);
            int dia = fecha.get(Calendar.DAY_OF_MONTH);

            int hora = 16;
            int minuto = 45;

            activityRule.getScenario().onActivity(activity -> {

                CalendarView calendario =
                        activity.findViewById(R.id.P5_Calendario);

                TimePicker selector =
                        activity.findViewById(R.id.P5_Hora);

                calendario.setDate(fecha.getTimeInMillis());

                selector.setHour(hora);
                selector.setMinute(minuto);

                activity.findViewById(R.id.P5_BotonContinuar).performClick();
            });

            intended(hasComponent(ConfirmarCita.class.getName()));

            intended(hasExtra("AÑO", ano));
            intended(hasExtra("MES", mes));
            intended(hasExtra("DIA", dia));
            intended(hasExtra("HORA", hora));
            intended(hasExtra("MINUTO", minuto));

        } finally {
            Intents.release();
        }
    }

    // 6. Comprobar que el botón atrás cierra la pantalla
    @Test
    public void comprobarBotonAtras() {

        activityRule.getScenario().onActivity(activity -> {

            activity.findViewById(R.id.P5_BotonAtras).performClick();

            assertThat(activity.isFinishing(), is(true));
        });
    }
}
