
package com.example.citafacil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NegocioServicios extends AppCompatActivity {

    // Servicios
    private TextView txtTratamientoFacial;
    private TextView txtManicuraPedicura;
    private TextView txtCortePelo;
    private TextView txtAfeitado;

    // Botones de navegación
    private Button btnVolverInferior;
    private ImageButton btnAtrasSuperior;

    // Dirección del establecimiento
    private static final String DIRECCION =
            "Avda. Gran i General Consell, 27, CP 12164";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla_negocio_servicios);

        // 1. Vincular los cuatro servicios del XML
        txtTratamientoFacial =
                findViewById(R.id.p4_BotonTratamientoFacial);

        txtManicuraPedicura =
                findViewById(R.id.p4_BotonManicuraPedicura);

        txtCortePelo =
                findViewById(R.id.p4_BotonCorte);

        txtAfeitado =
                findViewById(R.id.p4_BotonAfeitado);

        // 2. Vincular botones de navegación
        btnVolverInferior =
                findViewById(R.id.p4_BotonVolver);

        btnAtrasSuperior =
                findViewById(R.id.P4_BotonAtras);

        // 3. Seleccionar tratamiento facial
        txtTratamientoFacial.setOnClickListener(v ->
                abrirSeleccionFecha("Tratamiento facial", "25 €")
        );

        // 4. Seleccionar manicura / pedicura
        txtManicuraPedicura.setOnClickListener(v ->
                abrirSeleccionFecha("Manicura / Pedicura", "20 €")
        );

        // 5. Seleccionar corte de pelo
        txtCortePelo.setOnClickListener(v ->
                abrirSeleccionFecha("Corte de pelo", "15 €")
        );

        // 6. Seleccionar afeitado
        txtAfeitado.setOnClickListener(v ->
                abrirSeleccionFecha("Afeitado", "10 €")
        );

        // 7. Botón inferior volver
        btnVolverInferior.setOnClickListener(v ->
                irAPantallaPrincipal()
        );

        // 8. Botón superior atrás
        btnAtrasSuperior.setOnClickListener(v ->
                irAPantallaPrincipal()
        );
    }

    // Abrir pantalla de selección de fecha y hora
    private void abrirSeleccionFecha(String servicio, String precio) {

        Intent intent = new Intent(
                NegocioServicios.this,
                NegocioHoraYFecha.class
        );

        // Enviar los datos del servicio seleccionado
        intent.putExtra("SERVICIO_SELECCIONADO", servicio);
        intent.putExtra("PRECIO_SELECCIONADO", precio);
        intent.putExtra("LOCALIZACION_NEGOCIO", DIRECCION);

        startActivity(intent);
    }

    // Volver a la pantalla principal
    private void irAPantallaPrincipal() {

        Intent intent = new Intent(
                NegocioServicios.this,
                PantallaPrincipal.class
        );

        startActivity(intent);
        finish();
    }
}
