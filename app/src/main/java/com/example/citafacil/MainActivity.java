
package com.example.citafacil;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citafacil.network.ApiClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private Button registro;
    private Button iniciar;
    private TextView invitado;
    private TextView mensajeServidor;
    private ProgressBar progresoServidor;

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private Call<ResponseBody> llamadaServidor;

    private boolean servidorConectado = false;
    private boolean comprobacionEnCurso = false;

    private final Runnable reintentarConexion = () -> {
        comprobarServidor();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        registro = findViewById(R.id.main_BotonRegistrarse);
        iniciar = findViewById(R.id.main_botonIniciar);
        invitado = findViewById(R.id.main_BotonInvitado);

        mensajeServidor = findViewById(R.id.mensajeServidor);
        progresoServidor = findViewById(R.id.progresoServidor);

        // Bloquear todos los accesos inicialmente
        bloquearAccesos();

        // Ir a registro
        registro.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    CrearCuenta.class
            );
            startActivity(intent);
        });

        // Ir a inicio de sesión
        iniciar.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    InicioSesion.class
            );
            startActivity(intent);
        });

        // Entrar como invitado
        invitado.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    PantallaPrincipal.class
            );

            intent.putExtra("modo_invitado", true);
            startActivity(intent);
        });

        // Adaptación a los márgenes del sistema
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Despertar servidor al iniciar la aplicación
        comprobarServidor();
    }

    private void bloquearAccesos() {

        registro.setEnabled(false);
        iniciar.setEnabled(false);

        invitado.setEnabled(false);
        invitado.setClickable(false);

        registro.setAlpha(0.5f);
        iniciar.setAlpha(0.5f);
        invitado.setAlpha(0.5f);
    }

    private void activarAccesos() {

        registro.setEnabled(true);
        iniciar.setEnabled(true);

        invitado.setEnabled(true);
        invitado.setClickable(true);

        registro.setAlpha(1f);
        iniciar.setAlpha(1f);
        invitado.setAlpha(1f);
    }

    private void comprobarServidor() {

        if (servidorConectado || comprobacionEnCurso) {
            return;
        }

        comprobacionEnCurso = true;

        mensajeServidor.setText(
                "Conectando con el servidor, espere por favor..."
        );

        mensajeServidor.setTextColor(
                getColor(
                        com.google.android.material.R.color
                                .design_default_color_primary
                )
        );

        progresoServidor.setVisibility(View.VISIBLE);

        llamadaServidor = ApiClient.getApiService()
                .comprobarServidor();

        llamadaServidor.enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(
                    Call<ResponseBody> call,
                    Response<ResponseBody> response) {

                comprobacionEnCurso = false;

                if (isFinishing() || isDestroyed()) {
                    return;
                }

                if (response.isSuccessful()) {

                    servidorConectado = true;

                    progresoServidor.setVisibility(View.GONE);

                    mensajeServidor.setText(
                            "¡Conexión establecida! Ya puedes continuar."
                    );

                    activarAccesos();

                } else {

                    programarReintento();
                }
            }

            @Override
            public void onFailure(
                    Call<ResponseBody> call,
                    Throwable t) {

                comprobacionEnCurso = false;

                if (isFinishing() || isDestroyed()) {
                    return;
                }

                programarReintento();
            }
        });
    }

    private void programarReintento() {

        mensajeServidor.setText(
                "El servidor está iniciándose. Espere por favor..."
        );

        // Volver a comprobar dentro de 5 segundos
        handler.removeCallbacks(reintentarConexion);
        handler.postDelayed(reintentarConexion, 5000);
    }

    @Override
    protected void onDestroy() {

        handler.removeCallbacksAndMessages(null);

        if (llamadaServidor != null) {
            llamadaServidor.cancel();
        }

        super.onDestroy();
    }
}
