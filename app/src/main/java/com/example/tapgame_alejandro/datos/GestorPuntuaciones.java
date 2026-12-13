package com.example.tapgame_alejandro.datos;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/**
 * Clase auxiliar para guardar, leer y ordenar las puntuaciones usando SharedPreferences
 * @author Alejandro Cuellar
 */
public class GestorPuntuaciones {

    // preferencias para guardar los datos en el movil
    private SharedPreferences preferencias_juego;

    public GestorPuntuaciones(Context contexto) {
        preferencias_juego = contexto.getSharedPreferences("ranking_tapgame", Context.MODE_PRIVATE);
    }

    // guardamos la puntuacion nueva juntandola con las anteriores
    public void guardarPuntuacion(String nombre_jugador, int puntos_conseguidos) {
        String puntuaciones_guardadas = preferencias_juego.getString("lista_puntos", "");
        String nueva_partida = nombre_jugador + ":" + puntos_conseguidos + ";";

        SharedPreferences.Editor editor_preferencias = preferencias_juego.edit();
        editor_preferencias.putString("lista_puntos", puntuaciones_guardadas + nueva_partida);
        editor_preferencias.apply();
    }

    // leemos los datos los ordenamos de mayor a menor y devolvemos la lista
    public ArrayList<String> obtenerRanking() {
        String puntuaciones_guardadas = preferencias_juego.getString("lista_puntos", "");
        ArrayList<String> lista_final_ranking = new ArrayList<>();

        if (puntuaciones_guardadas.isEmpty()) {
            lista_final_ranking.add("Aun no hay puntuaciones guardadas");
        } else {
            ArrayList<String> lista_nombres = new ArrayList<>();
            ArrayList<Integer> lista_puntos = new ArrayList<>();

            // separamos cada partida guardada
            String[] partidas_separadas = puntuaciones_guardadas.split(";");
            for (int i = 0; i < partidas_separadas.length; i++) {
                if (!partidas_separadas[i].isEmpty()) {
                    String[] datos_partida = partidas_separadas[i].split(":");
                    lista_nombres.add(datos_partida[0]);
                    lista_puntos.add(Integer.parseInt(datos_partida[1]));
                }
            }

            // ordenamos las listas de mayor a menor puntuacion
            for (int i = 0; i < lista_puntos.size(); i++) {
                for (int j = i + 1; j < lista_puntos.size(); j++) {
                    if (lista_puntos.get(j) > lista_puntos.get(i)) {
                        int puntos_temporales = lista_puntos.get(i);
                        lista_puntos.set(i, lista_puntos.get(j));
                        lista_puntos.set(j, puntos_temporales);

                        String nombre_temporal = lista_nombres.get(i);
                        lista_nombres.set(i, lista_nombres.get(j));
                        lista_nombres.set(j, nombre_temporal);
                    }
                }
            }

            // montamos el texto final que se vera en pantalla
            for (int i = 0; i < lista_nombres.size(); i++) {
                lista_final_ranking.add((i + 1) + ". " + lista_nombres.get(i) + " - " + lista_puntos.get(i) + " lineas");
            }
        }

        return lista_final_ranking;
    }
}
