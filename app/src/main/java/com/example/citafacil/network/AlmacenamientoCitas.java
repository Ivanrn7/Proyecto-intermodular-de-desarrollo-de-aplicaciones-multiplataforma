
package com.example.citafacil;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class AlmacenamientoCitas {

    private static final String PREFERENCIAS = "CitaFacilPreferencias";
    private static final String CLAVE_CITAS = "lista_citas";

    public static class CitaGuardada {
        public String servicio;
        public String precio;
        public String localizacion;
        public int ano;
        public int mes;
        public int dia;
        public int hora;
        public int minuto;

        public CitaGuardada(
                String servicio,
                String precio,
                String localizacion,
                int ano,
                int mes,
                int dia,
                int hora,
                int minuto
        ) {
            this.servicio = servicio;
            this.precio = precio;
            this.localizacion = localizacion;
            this.ano = ano;
            this.mes = mes;
            this.dia = dia;
            this.hora = hora;
            this.minuto = minuto;
        }
    }

    public static void guardar(Context context, CitaGuardada cita) {

        ArrayList<CitaGuardada> citas = obtenerTodas(context);
        citas.add(cita);

        guardarLista(context, citas);
    }

    public static ArrayList<CitaGuardada> obtenerTodas(Context context) {

        ArrayList<CitaGuardada> citas = new ArrayList<>();

        SharedPreferences preferencias =
                context.getSharedPreferences(PREFERENCIAS, Context.MODE_PRIVATE);

        String contenido = preferencias.getString(CLAVE_CITAS, "[]");

        try {
            JSONArray array = new JSONArray(contenido);

            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                CitaGuardada cita = new CitaGuardada(
                        objeto.optString("servicio"),
                        objeto.optString("precio"),
                        objeto.optString("localizacion"),
                        objeto.optInt("ano", -1),
                        objeto.optInt("mes", -1),
                        objeto.optInt("dia", -1),
                        objeto.optInt("hora", -1),
                        objeto.optInt("minuto", -1)
                );

                citas.add(cita);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return citas;
    }

    public static void eliminar(Context context, int posicion) {

        ArrayList<CitaGuardada> citas = obtenerTodas(context);

        if (posicion >= 0 && posicion < citas.size()) {
            citas.remove(posicion);
            guardarLista(context, citas);
        }
    }

    private static void guardarLista(
            Context context,
            ArrayList<CitaGuardada> citas
    ) {

        JSONArray array = new JSONArray();

        try {
            for (CitaGuardada cita : citas) {

                JSONObject objeto = new JSONObject();

                objeto.put("servicio", cita.servicio);
                objeto.put("precio", cita.precio);
                objeto.put("localizacion", cita.localizacion);
                objeto.put("ano", cita.ano);
                objeto.put("mes", cita.mes);
                objeto.put("dia", cita.dia);
                objeto.put("hora", cita.hora);
                objeto.put("minuto", cita.minuto);

                array.put(objeto);
            }

            SharedPreferences preferencias =
                    context.getSharedPreferences(PREFERENCIAS, Context.MODE_PRIVATE);

            preferencias.edit()
                    .putString(CLAVE_CITAS, array.toString())
                    .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
