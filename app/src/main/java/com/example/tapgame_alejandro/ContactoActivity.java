package com.example.tapgame_alejandro;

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
 * Pantalla con los datos de la empresa y un formulario validado para enviar mensajes
 * @author Alejandro Cuellar
 */
public class ContactoActivity extends AppCompatActivity {

    private EditText campo_correo;
    private EditText campo_asunto;
    private EditText campo_mensaje;
    private Button boton_enviar;
    private Button boton_volver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contacto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        campo_correo = findViewById(R.id.campo_correo);
        campo_asunto = findViewById(R.id.campo_asunto);
        campo_mensaje = findViewById(R.id.campo_mensaje);
        boton_enviar = findViewById(R.id.boton_enviar);
        boton_volver = findViewById(R.id.boton_volver_contacto);

        boton_enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String correo_usuario = campo_correo.getText().toString().trim();
                String asunto_usuario = campo_asunto.getText().toString().trim();
                String mensaje_usuario = campo_mensaje.getText().toString().trim();

                // comprobamos que todos los campos esten rellenos correctamente
                if (correo_usuario.isEmpty() || !correo_usuario.contains("@") || !correo_usuario.contains(".")) {
                    campo_correo.setError("Pon un correo valido");
                } else if (asunto_usuario.isEmpty()) {
                    campo_asunto.setError("Tienes que poner un asunto");
                } else if (mensaje_usuario.isEmpty()) {
                    campo_mensaje.setError("Escribe algo en el mensaje");
                } else {
                    Toast.makeText(ContactoActivity.this, "Mensaje enviado, gracias por contactar", Toast.LENGTH_SHORT).show();
                    campo_correo.setText("");
                    campo_asunto.setText("");
                    campo_mensaje.setText("");
                }
            }
        });

        boton_volver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
