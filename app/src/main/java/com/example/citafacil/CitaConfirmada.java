
package com.example.citafacil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class CitaConfirmada extends AppCompatActivity {

    private Button btnVolverInicio, btnVolverCitas;
    private ImageButton btnAtras;

    private String servicio;
    private String precio;
    private String localizacion;

    private int ano, mes, dia, hora, minuto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_citaconfirmada);

        btnVolverInicio = findViewById(R.id.P7_BotonInicio);
        btnVolverCitas = findViewById(R.id.P7_BotonCitas);
        btnAtras = findViewById(R.id.P7_BotonAtras);

        Intent datos = getIntent();

        servicio = datos.getStringExtra("SERVICIO_SELECCIONADO");
        precio = datos.getStringExtra("PRECIO_SELECCIONADO");
        localizacion = datos.getStringExtra("LOCALIZACION_NEGOCIO");

        ano = datos.getIntExtra("AÑO", -1);
        mes = datos.getIntExtra("MES", -1);
        dia = datos.getIntExtra("DIA", -1);
        hora = datos.getIntExtra("HORA", -1);
        minuto = datos.getIntExtra("MINUTO", -1);

        if (servicio == null) servicio = "Servicio no disponible";
        if (precio == null) precio = "Precio no disponible";
        if (localizacion == null) {
            localizacion = "Avda. Gran i General Consell, 27, CP 12164";
        }

        // Guardar la reserva una sola vez durante esta creación de pantalla.
        if (savedInstanceState == null) {

            AlmacenamientoCitas.CitaGuardada cita =
                    new AlmacenamientoCitas.CitaGuardada(
                            servicio,
                            precio,
                            localizacion,
                            ano,
                            mes,
                            dia,
                            hora,
                            minuto
                    );

            AlmacenamientoCitas.guardar(this, cita);
        }

        btnVolverInicio.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CitaConfirmada.this,
                    PantallaPrincipal.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);
            finish();
        });

        btnVolverCitas.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CitaConfirmada.this,
                    MisCitas.class
            );

            startActivity(intent);
            finish();
        });

        btnAtras.setOnClickListener(v -> finish());
    }
}
