
package com.example.citafacil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmarCita extends AppCompatActivity {

    private Button btnVolver, btnConfirmar;
    private ImageButton btnAtras;

    private TextView textoServicio, textoFecha, textoHora;
    private TextView textoPrecio, textoLocalizacion;

    private String servicio;
    private String precio;
    private String localizacion;

    private int ano, mes, dia;
    private int hora, minuto;

    private static final String DIRECCION =
            "Avda. Gran i General Consell, 27, CP 12164";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_confirmarcita);

        btnVolver = findViewById(R.id.P6_BotonVolver);
        btnConfirmar = findViewById(R.id.P6_BotonConfirmar);
        btnAtras = findViewById(R.id.P6_BotonAtras);

        textoServicio = findViewById(R.id.textView18);
        textoFecha = findViewById(R.id.textView20);
        textoHora = findViewById(R.id.textView22);
        textoPrecio = findViewById(R.id.textView24);
        textoLocalizacion = findViewById(R.id.textView26);

        Intent datos = getIntent();

        servicio = datos.getStringExtra("SERVICIO_SELECCIONADO");
        precio = datos.getStringExtra("PRECIO_SELECCIONADO");
        localizacion = datos.getStringExtra("LOCALIZACION_NEGOCIO");

        ano = datos.getIntExtra("AÑO", -1);
        mes = datos.getIntExtra("MES", -1);
        dia = datos.getIntExtra("DIA", -1);
        hora = datos.getIntExtra("HORA", -1);
        minuto = datos.getIntExtra("MINUTO", -1);

        if (servicio == null || servicio.trim().isEmpty()) {
            servicio = "Servicio no disponible";
        }

        localizacion = DIRECCION;

        // Mostrar el servicio en el resumen.
        textoServicio.setText(servicio);

        // Actualizar también el texto situado encima de la fotografía.
        int idTitulo = getResources().getIdentifier(
                "textView13",
                "id",
                getPackageName()
        );

        if (idTitulo != 0) {
            TextView tituloServicio = findViewById(idTitulo);

            if (tituloServicio != null) {
                tituloServicio.setText(servicio);
            }
        }

        if (ano > 0 && mes > 0 && dia > 0) {

            String fecha = String.format(
                    java.util.Locale.getDefault(),
                    "%02d/%02d/%04d",
                    dia, mes, ano
            );

            textoFecha.setText(fecha);

        } else {
            textoFecha.setText("Fecha no disponible");
        }

        if (hora >= 0 && hora <= 23 &&
                minuto >= 0 && minuto <= 59) {

            String horaFormato = String.format(
                    java.util.Locale.getDefault(),
                    "%02d:%02d",
                    hora, minuto
            );

            textoHora.setText(horaFormato);

        } else {
            textoHora.setText("Hora no disponible");
        }

        textoPrecio.setText(
                precio != null && !precio.trim().isEmpty()
                        ? precio
                        : "Precio no disponible"
        );

        textoLocalizacion.setText(localizacion);

        btnVolver.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfirmarCita.this,
                    NegocioHoraYFecha.class
            );

            enviarDatos(intent);

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
        });

        btnConfirmar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfirmarCita.this,
                    CitaConfirmada.class
            );

            enviarDatos(intent);
            startActivity(intent);
        });

        btnAtras.setOnClickListener(v -> finish());
    }

    private void enviarDatos(Intent intent) {

        intent.putExtra("SERVICIO_SELECCIONADO", servicio);
        intent.putExtra("PRECIO_SELECCIONADO", precio);
        intent.putExtra("LOCALIZACION_NEGOCIO", localizacion);

        intent.putExtra("AÑO", ano);
        intent.putExtra("MES", mes);
        intent.putExtra("DIA", dia);

        intent.putExtra("HORA", hora);
        intent.putExtra("MINUTO", minuto);
    }
}
