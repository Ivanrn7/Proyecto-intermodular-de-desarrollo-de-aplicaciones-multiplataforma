
package com.example.citafacil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class DetalleCita extends AppCompatActivity {

    private Button btnReprogramar, btnCancelar;
    private ImageButton btnAtras;

    private TextView textoNombreServicio;
    private TextView textoServicio;
    private TextView textoFecha;
    private TextView textoHora;
    private TextView textoPrecio;
    private TextView textoLocalizacion;

    private String servicio;
    private String precio;
    private String localizacion;

    private int ano, mes, dia, hora, minuto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_detallecita);

        // 1. Vincular componentes
        btnReprogramar = findViewById(R.id.P9_BotonReprogramar);
        btnCancelar = findViewById(R.id.P9_BotonCancelar);
        btnAtras = findViewById(R.id.P9_BotonAtras);

        textoNombreServicio = findViewById(R.id.P9_TextoNombreServicio);
        textoServicio = findViewById(R.id.P9_TextoServicioValor);
        textoFecha = findViewById(R.id.P9_TextoFechaValor);
        textoHora = findViewById(R.id.P9_TextoHoraValor);
        textoPrecio = findViewById(R.id.P9_TextoPrecioValor);
        textoLocalizacion = findViewById(R.id.P9_TextoLocalizacionValor);

        // 2. Recibir los datos de la cita
        Intent datos = getIntent();

        servicio = datos.getStringExtra("SERVICIO_SELECCIONADO");
        precio = datos.getStringExtra("PRECIO_SELECCIONADO");
        localizacion = datos.getStringExtra("LOCALIZACION_NEGOCIO");

        ano = datos.getIntExtra("AÑO", -1);
        mes = datos.getIntExtra("MES", -1);
        dia = datos.getIntExtra("DIA", -1);
        hora = datos.getIntExtra("HORA", -1);
        minuto = datos.getIntExtra("MINUTO", -1);

        // 3. Mostrar el servicio
        if (servicio != null && !servicio.trim().isEmpty()) {
            textoNombreServicio.setText(servicio);
            textoServicio.setText(servicio);
        } else {
            textoNombreServicio.setText("Servicio no disponible");
            textoServicio.setText("Servicio no disponible");
        }

        // 4. Mostrar el precio
        if (precio != null && !precio.trim().isEmpty()) {
            textoPrecio.setText(precio);
        } else {
            textoPrecio.setText("Precio no disponible");
        }

        // 5. Mostrar la localización
        if (localizacion != null && !localizacion.trim().isEmpty()) {
            textoLocalizacion.setText(localizacion);
        } else {
            textoLocalizacion.setText(
                    "Avda. Gran i General Consell, 27, CP 12164"
            );
        }

        // 6. Mostrar la fecha
        if (ano > 0 && mes > 0 && dia > 0) {

            String fecha = String.format(
                    Locale.getDefault(),
                    "%02d/%02d/%04d",
                    dia, mes, ano
            );

            textoFecha.setText(fecha);

        } else {
            textoFecha.setText("Fecha no disponible");
        }

        // 7. Mostrar la hora
        if (hora >= 0 && hora <= 23 &&
                minuto >= 0 && minuto <= 59) {

            String horaFormato = String.format(
                    Locale.getDefault(),
                    "%02d:%02d",
                    hora, minuto
            );

            textoHora.setText(horaFormato);

        } else {
            textoHora.setText("Hora no disponible");
        }

        // 8. Reprogramar cita
        btnReprogramar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetalleCita.this,
                    NegocioHoraYFecha.class
            );

            intent.putExtra("SERVICIO_SELECCIONADO", servicio);
            intent.putExtra("PRECIO_SELECCIONADO", precio);
            intent.putExtra("LOCALIZACION_NEGOCIO", localizacion);

            intent.putExtra("AÑO", ano);
            intent.putExtra("MES", mes);
            intent.putExtra("DIA", dia);
            intent.putExtra("HORA", hora);
            intent.putExtra("MINUTO", minuto);

            startActivity(intent);
        });

        // 9. Cancelar cita
        btnCancelar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetalleCita.this,
                    CancelarCita.class
            );

            startActivity(intent);
        });

        // 10. Volver atrás
        btnAtras.setOnClickListener(v -> finish());
    }
}
