
package com.example.citafacil.network;

import com.example.citafacil.model.LoginRequest;
import com.example.citafacil.model.LoginResponse;
import com.example.citafacil.model.UsuarioRegistroRequest;
import com.example.citafacil.model.UsuarioResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import okhttp3.ResponseBody;
import retrofit2.http.GET;

public interface ApiService {

    @GET("api/health")
    Call<ResponseBody> comprobarServidor();
    @POST("api/usuarios/login")
    Call<LoginResponse> iniciarSesion(
            @Body LoginRequest request
    );

    @POST("api/usuarios/registro")
    Call<UsuarioResponse> registrarUsuario(
            @Body UsuarioRegistroRequest request
    );
}
