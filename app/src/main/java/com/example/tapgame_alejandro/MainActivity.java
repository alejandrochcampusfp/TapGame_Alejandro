package com.example.tapgame_alejandro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Pantalla principal de la aplicacion donde el jugador pone su nombre y navega por el menu
 * @author Alejandro Cuellar
 */
public class MainActivity extends AppCompatActivity {

    // elementos pantalla
    private EditText campo_nombre;
    private Button boton_jugar;
    private Button boton_ranking;
    private Button boton_contacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // enlazamos los elementos del xml con java
        campo_nombre = findViewById(R.id.campo_nombre);
        boton_jugar = findViewById(R.id.boton_jugar);
        boton_ranking = findViewById(R.id.boton_ranking);
        boton_contacto = findViewById(R.id.boton_contacto);

        boton_jugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre_usuario = campo_nombre.getText().toString().trim();

                // comprobamos que el nombre no este vacio y tenga minimo 3 letras
                if (nombre_usuario.isEmpty()) {
                    campo_nombre.setError("Tienes que escribir tu nombre");
                    Toast.makeText(MainActivity.this, "Pon un nombre para jugar", Toast.LENGTH_SHORT).show();

                } else if (nombre_usuario.length() < 3) {
                    campo_nombre.setError("El nombre tiene que tener al menos 3 letras");

                } else {
                    // pasamos el nombre a la pantalla del juego
                    Intent abrir_juego = new Intent(MainActivity.this, JuegoActivity.class);
                    abrir_juego.putExtra("nombre_jugador", nombre_usuario);
                    startActivity(abrir_juego);
                }
            }
        });

        boton_ranking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent abrir_ranking = new Intent(MainActivity.this, RankingActivity.class);
                startActivity(abrir_ranking);
            }
        });

        boton_contacto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent abrir_contacto = new Intent(MainActivity.this, ContactoActivity.class);
                startActivity(abrir_contacto);
            }
        });
    }
}
