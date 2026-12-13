package com.example.tapgame_alejandro;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tapgame_alejandro.datos.GestorPuntuaciones;
import java.util.ArrayList;

/**
 * Pantalla que muestra la lista con las puntuaciones guardadas ordenadas de mayor a menor
 * @author Alejandro Cuellar
 */
public class RankingActivity extends AppCompatActivity {

    private ListView lista_visual_ranking;
    private Button boton_volver;
    private GestorPuntuaciones gestor_puntuaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ranking);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lista_visual_ranking = findViewById(R.id.lista_visual_ranking);
        boton_volver = findViewById(R.id.boton_volver_ranking);

        // cargamos las puntuaciones guardadas y las metemos en la lista
        gestor_puntuaciones = new GestorPuntuaciones(this);
        ArrayList<String> lista_puntuaciones = gestor_puntuaciones.obtenerRanking();

        ArrayAdapter<String> adaptador_lista = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista_puntuaciones);
        lista_visual_ranking.setAdapter(adaptador_lista);

        boton_volver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
