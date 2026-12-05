
package com.example.citafacil;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

public class MisCitas extends AppCompatActivity {

    private LinearLayout contenedorCitas;
    private Button btnInicio;
    private ImageButton btnVolver;

    private ArrayList<AlmacenamientoCitas.CitaGuardada> citas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_miscitas);

        contenedorCitas = findViewById(R.id.P8_ContenedorCitas);
        btnInicio = findViewById(R.id.P8_BotonInicio);
        btnVolver = findViewById(R.id.P8_BotonVolver);

        btnInicio.setOnClickListener(v -> volverPrincipal());
        btnVolver.setOnClickListener(v -> volverPrincipal());

        mostrarCitas();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (contenedorCitas != null) {
            mostrarCitas();
        }
    }

    private void mostrarCitas() {

        contenedorCitas.removeAllViews();

        citas = AlmacenamientoCitas.obtenerTodas(this);

        if (citas.isEmpty()) {

            TextView mensaje = new TextView(this);
            mensaje.setText("Todavía no tienes ninguna cita reservada.");
            mensaje.setTextSize(17);
            mensaje.setTextColor(Color.DKGRAY);
            mensaje.setGravity(Gravity.CENTER);
            mensaje.setPadding(20, 40, 20, 40);

            contenedorCitas.addView(mensaje);
            return;
        }

        for (int i = 0; i < citas.size(); i++) {
            crearTarjetaCita(citas.get(i), i);
        }
    }

    private void crearTarjetaCita(
            AlmacenamientoCitas.CitaGuardada cita,
            int posicion
    ) {

        LinearLayout tarjeta = new LinearLayout(this);
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(16, 16, 16, 16);

        GradientDrawable fondo = new GradientDrawable();
        fondo.setColor(Color.WHITE);
        fondo.setCornerRadius(18);
        fondo.setStroke(2, Color.LTGRAY);
        tarjeta.setBackground(fondo);

        LinearLayout.LayoutParams parametrosTarjeta =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        parametrosTarjeta.setMargins(0, 0, 0, 16);
        tarjeta.setLayoutParams(parametrosTarjeta);

        TextView nombre = new TextView(this);
        nombre.setText(cita.servicio);
        nombre.setTextSize(19);
        nombre.setTypeface(null, Typeface.BOLD);
        nombre.setTextColor(Color.rgb(63, 81, 181));

        tarjeta.addView(nombre);

        TextView fecha = new TextView(this);
        fecha.setText("Fecha: " + obtenerFecha(cita));
        fecha.setTextSize(15);
        fecha.setTextColor(Color.DKGRAY);
        fecha.setPadding(0, 10, 0, 0);

        tarjeta.addView(fecha);

        TextView hora = new TextView(this);
        hora.setText("Hora: " + obtenerHora(cita));
        hora.setTextSize(15);
        hora.setTextColor(Color.DKGRAY);

        tarjeta.addView(hora);

        TextView precio = new TextView(this);
        precio.setText("Precio: " + cita.precio);
        precio.setTextSize(15);
        precio.setTextColor(Color.DKGRAY);

        tarjeta.addView(precio);

        TextView estado = new TextView(this);
        estado.setText("Estado: Confirmado");
        estado.setTextSize(15);
        estado.setTypeface(null, Typeface.BOLD);
        estado.setTextColor(Color.rgb(46, 125, 50));
        estado.setPadding(0, 8, 0, 12);

        tarjeta.addView(estado);

        LinearLayout botones = new LinearLayout(this);
        botones.setOrientation(LinearLayout.HORIZONTAL);
        botones.setGravity(Gravity.CENTER_VERTICAL);

        Button btnDetalles = new Button(this);
        btnDetalles.setText("Ver detalles");
        btnDetalles.setTextColor(Color.WHITE);
        btnDetalles.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(3, 169, 244)
                )
        );

        Button btnCancelar = new Button(this);
        btnCancelar.setText("Cancelar");
        btnCancelar.setTextColor(Color.WHITE);
        btnCancelar.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(244, 67, 54)
                )
        );

        LinearLayout.LayoutParams parametrosBoton =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        parametrosBoton.setMargins(4, 0, 4, 0);

        botones.addView(btnDetalles, parametrosBoton);
        botones.addView(btnCancelar, parametrosBoton);

        tarjeta.addView(botones);

        btnDetalles.setOnClickListener(v ->
                abrirDetalleCita(cita)
        );

        btnCancelar.setOnClickListener(v ->
                confirmarCancelacion(posicion, cita.servicio)
        );

        contenedorCitas.addView(tarjeta);
    }

    private String obtenerFecha(
            AlmacenamientoCitas.CitaGuardada cita
    ) {

        if (cita.ano <= 0 || cita.mes <= 0 || cita.dia <= 0) {
            return "No disponible";
        }

        return String.format(
                Locale.getDefault(),
                "%02d/%02d/%04d",
                cita.dia,
                cita.mes,
                cita.ano
        );
    }

    private String obtenerHora(
            AlmacenamientoCitas.CitaGuardada cita
    ) {

        if (cita.hora < 0 || cita.minuto < 0) {
            return "No disponible";
        }

        return String.format(
                Locale.getDefault(),
                "%02d:%02d",
                cita.hora,
                cita.minuto
        );
    }

    private void abrirDetalleCita(
            AlmacenamientoCitas.CitaGuardada cita
    ) {

        Intent intent = new Intent(
                MisCitas.this,
                DetalleCita.class
        );

        intent.putExtra("SERVICIO_SELECCIONADO", cita.servicio);
        intent.putExtra("PRECIO_SELECCIONADO", cita.precio);
        intent.putExtra("LOCALIZACION_NEGOCIO", cita.localizacion);

        intent.putExtra("AÑO", cita.ano);
        intent.putExtra("MES", cita.mes);
        intent.putExtra("DIA", cita.dia);
        intent.putExtra("HORA", cita.hora);
        intent.putExtra("MINUTO", cita.minuto);

        startActivity(intent);
    }

    private void confirmarCancelacion(int posicion, String servicio) {

        new AlertDialog.Builder(this)
                .setTitle("Cancelar cita")
                .setMessage(
                        "¿Quieres cancelar la cita de " + servicio + "?"
                )
                .setPositiveButton("Sí, cancelar", (dialog, which) -> {

                    AlmacenamientoCitas.eliminar(this, posicion);
                    mostrarCitas();
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void volverPrincipal() {

        Intent intent = new Intent(
                MisCitas.this,
                PantallaPrincipal.class
        );

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
