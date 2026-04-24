package com.example.myemotionsdiary;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DiaryActivity extends AppCompatActivity {

    EditText edtDiario;
    Button btnGuardar;

    // Nombre del archivo de preferencias
    private static final String PREFS_NAME = "DiarioPrefs";
    private static final String KEY_DIARIO = "texto_diario";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diary);

        edtDiario = findViewById(R.id.edtDiario);
        btnGuardar = findViewById(R.id.btnGuardar);

        // 🔹 Cargar el texto guardado si existe
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String textoGuardado = prefs.getString(KEY_DIARIO, "");
        edtDiario.setText(textoGuardado);

        btnGuardar.setOnClickListener(v -> {
            String texto = edtDiario.getText().toString();

            if (texto.isEmpty()) {
                Toast.makeText(this, "Escribe algo antes de guardar 📝", Toast.LENGTH_SHORT).show();
            } else {
                // 🔹 Guardar el texto en SharedPreferences
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString(KEY_DIARIO, texto);
                editor.apply();

                Toast.makeText(this, "Tu entrada fue guardada 💖", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
