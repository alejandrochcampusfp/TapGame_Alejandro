package com.example.tapgame_alejandro;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tapgame_alejandro.datos.GestorPuntuaciones;

/**
 * Pantalla del juego donde se suman lineas de codigo, se compran mejoras y se sube de nivel
 * @author Alejandro Cuellar
 */
public class JuegoActivity extends AppCompatActivity {

    // elementos de la pantalla
    private TextView texto_jugador;
    private TextView texto_nivel;
    private TextView texto_puntos;
    private ProgressBar barra_progreso;
    private Button boton_picar_codigo;
    private Button boton_comprar_cafe;
    private Button boton_comprar_teclado;
    private Button boton_guardar_salir;

    private TextView texto_tiempo;
    private int segundos_jugando = 0;
    private boolean juego_activo = true;


    // datos del juego
    private GestorPuntuaciones gestor_puntuaciones;
    private String nombre_jugador;
    private int puntos_actuales = 0;
    private int puntos_por_tap = 1;
    private int nivel_actual = 1;
    private int puntos_objetivo_nivel = 25;
    private int precio_mejora_cafe = 15;
    private int precio_mejora_teclado = 40;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_juego);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        gestor_puntuaciones = new GestorPuntuaciones(this);

        // recogemos el nombre que nos llega desde el menu principal
        nombre_jugador = getIntent().getStringExtra("nombre_jugador");

        // enlazamos los elementos del xml
        texto_jugador = findViewById(R.id.texto_jugador);

        texto_tiempo = findViewById(R.id.texto_tiempo);
        iniciarContadorTiempo();


        texto_nivel = findViewById(R.id.texto_nivel);
        texto_puntos = findViewById(R.id.texto_puntos);
        barra_progreso = findViewById(R.id.barra_progreso);
        boton_picar_codigo = findViewById(R.id.boton_picar_codigo);
        boton_comprar_cafe = findViewById(R.id.boton_comprar_cafe);
        boton_comprar_teclado = findViewById(R.id.boton_comprar_teclado);
        boton_guardar_salir = findViewById(R.id.boton_guardar_salir);

        texto_jugador.setText("Jugador: " + nombre_jugador);
        actualizarPantalla();

        // boton principal para sumar puntos al hacer tap
        boton_picar_codigo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                puntos_actuales = puntos_actuales + puntos_por_tap;
                comprobarSubidaNivel();
                actualizarPantalla();
            }
        });

        // MEJORAS DEL PERSONAJE

        // boton comprar mejora de cafe
        boton_comprar_cafe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (puntos_actuales >= precio_mejora_cafe) {
                    puntos_actuales = puntos_actuales - precio_mejora_cafe;
                    puntos_por_tap = puntos_por_tap + 1;
                    Toast.makeText(JuegoActivity.this, "Cafe comprado, ahora sumas +1 por tap", Toast.LENGTH_SHORT).show();
                    actualizarPantalla();
                } else {
                    Toast.makeText(JuegoActivity.this, "No tienes suficientes puntos, necesitas " + precio_mejora_cafe, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // boton comprar mejora del teclado
        boton_comprar_teclado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (puntos_actuales >= precio_mejora_teclado) {
                    puntos_actuales = puntos_actuales - precio_mejora_teclado;
                    puntos_por_tap = puntos_por_tap + 3;
                    Toast.makeText(JuegoActivity.this, "Teclado comprado, ahora sumas +3 por tap", Toast.LENGTH_SHORT).show();
                    actualizarPantalla();
                } else {
                    Toast.makeText(JuegoActivity.this, "No tienes suficientes puntos, necesitas " + precio_mejora_teclado, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // boton guardar partida y volver atras
        boton_guardar_salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                gestor_puntuaciones.guardarPuntuacion(nombre_jugador, puntos_actuales);
                Toast.makeText(JuegoActivity.this, "Puntuacion guardada", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    // comprobamos si el jugador ha llegado a los puntos para pasar de pantalla
    private void comprobarSubidaNivel() {
        if (nivel_actual == 1 && puntos_actuales >= puntos_objetivo_nivel) {
            nivel_actual = 2;
            puntos_objetivo_nivel = 80;
            Toast.makeText(this, "Nivel 1 superado, pasas al examen", Toast.LENGTH_SHORT).show();
        } else if (nivel_actual == 2 && puntos_actuales >= puntos_objetivo_nivel) {
            nivel_actual = 3;
            puntos_objetivo_nivel = 200;
            Toast.makeText(this, "Nivel 2 superado, pasas al proyecto final", Toast.LENGTH_SHORT).show();
        } else if (nivel_actual == 3 && puntos_actuales >= puntos_objetivo_nivel) {
            nivel_actual = 4;
            puntos_objetivo_nivel = 350;
            Toast.makeText(this, "Nivel 3 superado, empiezas las practicas en empresa", Toast.LENGTH_SHORT).show();
        } else if (nivel_actual == 4 && puntos_actuales >= puntos_objetivo_nivel) {
            nivel_actual = 5;
            Toast.makeText(this, "Practicas terminadas, entras en modo senior friki sin limite", Toast.LENGTH_SHORT).show();
        }
    }


    // actualizamos los textos y la barra de progreso
    private void actualizarPantalla() {
        if (nivel_actual == 1) {
            texto_nivel.setText("Nivel 1: Practicas (Meta: " + puntos_objetivo_nivel + ")");
            barra_progreso.setMax(puntos_objetivo_nivel);
            barra_progreso.setProgress(puntos_actuales);
        } else if (nivel_actual == 2) {
            texto_nivel.setText("Nivel 2: Examen (Meta: " + puntos_objetivo_nivel + ")");
            barra_progreso.setMax(puntos_objetivo_nivel);
            barra_progreso.setProgress(puntos_actuales);
        } else if (nivel_actual == 3) {
            texto_nivel.setText("Nivel 3: Proyecto Final (Meta: " + puntos_objetivo_nivel + ")");
            barra_progreso.setMax(puntos_objetivo_nivel);
            barra_progreso.setProgress(puntos_actuales);
        } else if (nivel_actual == 4) {
            texto_nivel.setText("Nivel 4: Practicas empresa (Meta: " + puntos_objetivo_nivel + ")");
            barra_progreso.setMax(puntos_objetivo_nivel);
            barra_progreso.setProgress(puntos_actuales);
        } else {
            // dejamos la barra llena porque en este nivel ya no hay meta
            texto_nivel.setText("Nivel 5: Modo senior friki (sin limite)");
            barra_progreso.setMax(100);
            barra_progreso.setProgress(100);
        }


        texto_puntos.setText("Lineas de codigo: " + puntos_actuales + " (Por tap: +" + puntos_por_tap + ")");
    }


    // hilo secundario para contar los segundos sin bloquear la pantalla
    private void iniciarContadorTiempo() {
        Thread hilo_tiempo = new Thread(new Runnable() {
            @Override
            public void run() {
                while (juego_activo) {
                    try {
                        Thread.sleep(1000);
                        segundos_jugando++;

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                texto_tiempo.setText("Tiempo jugando: " + segundos_jugando + " s");
                            }
                        });

                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        hilo_tiempo.start();
    }

    // paramos el hilo al cerrar la pantalla para evitar fugas de memoria
    @Override
    protected void onDestroy() {
        super.onDestroy();
        juego_activo = false;
    }

}
