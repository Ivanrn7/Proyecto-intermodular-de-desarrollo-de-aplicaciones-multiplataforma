
package com.example.citafacil;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.citafacil.model.LoginRequest;
import com.example.citafacil.model.LoginResponse;
import com.example.citafacil.model.UsuarioRegistroRequest;
import com.example.citafacil.model.UsuarioResponse;
import com.example.citafacil.network.ApiClient;
import com.example.citafacil.network.ApiService;

import org.json.JSONObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CrearCuenta extends AppCompatActivity {

    private static final String TAG = "CITAFACIL_REGISTRO";

    // Componentes de la interfaz
    private ImageButton P2_BotonAtras;
    private EditText P2_TextoNombre;
    private EditText P2_TextoCorreo;
    private EditText P2_TextoContrasena;
    private EditText P2_TextoContrasena2;
    private CheckBox P2_check;
    private Button P2_BotonCrearCuenta;
    private TextView P2_TextoIniciar;

    // Servicio de comunicación con el backend
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.pantalla_crear_cuenta);

        // Inicializar API
        apiService = ApiClient.getApiService();

        // Referencias a los elementos XML
        P2_BotonAtras = findViewById(R.id.P2_BotonAtras);
        P2_TextoNombre = findViewById(R.id.P2_TextoNombre);
        P2_TextoCorreo = findViewById(R.id.P2_TextoCorreo);
        P2_TextoContrasena = findViewById(R.id.P2_TextoContrasena);
        P2_TextoContrasena2 = findViewById(R.id.P2_TextoContrasena2);
        P2_check = findViewById(R.id.P2_check);
        P2_BotonCrearCuenta = findViewById(R.id.P2_BotonCrearCuenta);
        P2_TextoIniciar = findViewById(R.id.P2_TextoIniciar);

        // Volver atrás
        P2_BotonAtras.setOnClickListener(v -> finish());

        // Crear cuenta
        P2_BotonCrearCuenta.setOnClickListener(v -> registrarUsuario());

        // Ir a iniciar sesión
        P2_TextoIniciar.setOnClickListener(v -> {
            Intent intent = new Intent(
                    CrearCuenta.this,
                    InicioSesion.class
            );
            startActivity(intent);
        });
    }

    /**
     * Valida los datos y registra al usuario en el backend.
     */
    private void registrarUsuario() {

        String nombreCompleto =
                P2_TextoNombre.getText().toString().trim();

        String correo =
                P2_TextoCorreo.getText().toString().trim();

        String contrasena =
                P2_TextoContrasena.getText().toString();

        String confirmarContrasena =
                P2_TextoContrasena2.getText().toString();

        // Validar nombre completo
        if (nombreCompleto.isEmpty()) {
            P2_TextoNombre.setError("Introduce tu nombre completo");
            P2_TextoNombre.requestFocus();
            return;
        }

        // Separar nombre y apellidos
        String[] partesNombre = nombreCompleto.split("\\s+", 2);

        if (partesNombre.length < 2 ||
                partesNombre[1].trim().isEmpty()) {

            P2_TextoNombre.setError("Introduce también tus apellidos");
            P2_TextoNombre.requestFocus();
            return;
        }

        String nombre = partesNombre[0];
        String apellidos = partesNombre[1].trim();

        // Validar correo
        if (correo.isEmpty()) {
            P2_TextoCorreo.setError("Introduce tu correo electrónico");
            P2_TextoCorreo.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            P2_TextoCorreo.setError("Introduce un correo válido");
            P2_TextoCorreo.requestFocus();
            return;
        }

        // Validar contraseña
        if (contrasena.isEmpty()) {
            P2_TextoContrasena.setError("Introduce una contraseña");
            P2_TextoContrasena.requestFocus();
            return;
        }

        if (contrasena.length() < 8) {
            P2_TextoContrasena.setError("Mínimo 8 caracteres");
            P2_TextoContrasena.requestFocus();
            return;
        }

        // Confirmar contraseña
        if (!contrasena.equals(confirmarContrasena)) {
            P2_TextoContrasena2.setError("Las contraseñas no coinciden");
            P2_TextoContrasena2.requestFocus();
            return;
        }

        // Aceptar términos
        if (!P2_check.isChecked()) {
            Toast.makeText(
                    this,
                    "Debes aceptar los términos y condiciones",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // Crear petición de registro
        UsuarioRegistroRequest request =
                new UsuarioRegistroRequest(
                        nombre,
                        apellidos,
                        correo,
                        null,
                        contrasena
                );

        // Evitar pulsaciones repetidas
        P2_BotonCrearCuenta.setEnabled(false);
        P2_BotonCrearCuenta.setText("Registrando...");

        Log.d(TAG, "Enviando petición de registro");

        // Enviar petición al backend
        apiService.registrarUsuario(request).enqueue(
                new Callback<UsuarioResponse>() {

                    @Override
                    public void onResponse(
                            Call<UsuarioResponse> call,
                            Response<UsuarioResponse> response
                    ) {

                        Log.d(TAG, "Código HTTP: " + response.code());

                        if (response.isSuccessful()
                                && response.body() != null) {

                            Log.d(TAG, "Registro completado correctamente");

                            Toast.makeText(
                                    CrearCuenta.this,
                                    "Cuenta creada. Entrando...",
                                    Toast.LENGTH_SHORT
                            ).show();

                            // Iniciar sesión automáticamente
                            iniciarSesionAutomatica(correo, contrasena);

                        } else {

                            P2_BotonCrearCuenta.setEnabled(true);
                            P2_BotonCrearCuenta.setText("Crear cuenta");

                            String mensaje = obtenerMensajeError(response);

                            Log.e(TAG, "Error de registro: " + mensaje);

                            Toast.makeText(
                                    CrearCuenta.this,
                                    mensaje,
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<UsuarioResponse> call,
                            Throwable t
                    ) {

                        Log.e(TAG, "Error de conexión durante el registro", t);

                        P2_BotonCrearCuenta.setEnabled(true);
                        P2_BotonCrearCuenta.setText("Crear cuenta");

                        Toast.makeText(
                                CrearCuenta.this,
                                "No se pudo conectar con el servidor.",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    /**
     * Inicia sesión automáticamente después del registro.
     */
    private void iniciarSesionAutomatica(
            String correo,
            String contrasena
    ) {

        Log.d(TAG, "Iniciando autenticación automática");

        LoginRequest request =
                new LoginRequest(correo, contrasena);

        apiService.iniciarSesion(request).enqueue(
                new Callback<LoginResponse>() {

                    @Override
                    public void onResponse(
                            Call<LoginResponse> call,
                            Response<LoginResponse> response
                    ) {

                        Log.d(TAG, "Respuesta del login: "
                                + response.code());

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getToken() != null) {

                            LoginResponse loginResponse = response.body();

                            Log.d(TAG, "Autenticación automática correcta");

                            // Guardar sesión con las mismas claves
                            // que utiliza InicioSesion.java
                            SharedPreferences preferences =
                                    getSharedPreferences(
                                            "CitaFacil",
                                            MODE_PRIVATE
                                    );

                            preferences.edit()
                                    .putString(
                                            "token",
                                            loginResponse.getToken()
                                    )
                                    .putString(
                                            "tipo",
                                            loginResponse.getTipo()
                                    )
                                    .putLong(
                                            "expiraEn",
                                            loginResponse.getExpiraEn()
                                    )
                                    .putString(
                                            "nombre",
                                            loginResponse.getNombre()
                                    )
                                    .apply();

                            Toast.makeText(
                                    CrearCuenta.this,
                                    "¡Bienvenido a CitaFácil!",
                                    Toast.LENGTH_SHORT
                            ).show();

                            // Ir directamente a la pantalla principal
                            Intent intent = new Intent(
                                    CrearCuenta.this,
                                    PantallaPrincipal.class
                            );

                            intent.putExtra("modo_invitado", false);
                            intent.putExtra("correo_usuario", correo);

                            // Eliminar las pantallas anteriores
                            // de la pila de navegación
                            intent.addFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK
                                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
                            );

                            startActivity(intent);

                            finish();

                        } else {

                            Log.e(TAG, "No se pudo completar el login automático");

                            volverAInicioSesion(correo);
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<LoginResponse> call,
                            Throwable t
                    ) {

                        Log.e(TAG,
                                "Error durante el login automático",
                                t);

                        volverAInicioSesion(correo);
                    }
                }
        );
    }

    /**
     * Si falla el login automático, permite iniciar sesión manualmente.
     */
    private void volverAInicioSesion(String correo) {

        Toast.makeText(
                CrearCuenta.this,
                "Cuenta creada. Inicia sesión para continuar.",
                Toast.LENGTH_LONG
        ).show();

        Intent intent = new Intent(
                CrearCuenta.this,
                InicioSesion.class
        );

        intent.putExtra("correo", correo);

        startActivity(intent);
        finish();
    }

    /**
     * Interpreta los errores devueltos por el backend.
     */
    private String obtenerMensajeError(
            Response<UsuarioResponse> response
    ) {

        if (response.errorBody() != null) {

            try {

                String contenido = response.errorBody().string();

                JSONObject json = new JSONObject(contenido);

                if (json.has("message")) {
                    return json.getString("message");
                }

                if (json.has("mensaje")) {
                    return json.getString("mensaje");
                }

                if (json.has("error")) {
                    return json.getString("error");
                }

            } catch (Exception e) {
                Log.e(TAG, "Error interpretando respuesta", e);
            }
        }

        switch (response.code()) {

            case 400:
                return "Los datos enviados no son válidos.";

            case 409:
                return "Este correo electrónico ya está registrado.";

            case 500:
                return "Error interno del servidor.";

            default:
                return "No se pudo crear la cuenta. Código: "
                        + response.code();
        }
    }
}
