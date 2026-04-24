package com.example.myemotionsdiary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnDiario, btnRecordatorio, btnAnimo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnDiario = findViewById(R.id.btnDiario);
        btnRecordatorio = findViewById(R.id.btnRecordatorio);
        btnAnimo = findViewById(R.id.btnAnimo);

        btnDiario.setOnClickListener(v -> startActivity(new Intent(this, DiaryActivity.class)));

        btnRecordatorio.setOnClickListener(v ->
                Toast.makeText(this, "No olvides escribir tus emociones hoy 💖", Toast.LENGTH_LONG).show()
        );

        btnAnimo.setOnClickListener(v ->
                Toast.makeText(this, "¡Eres fuerte, sigue adelante! 🐱✨", Toast.LENGTH_LONG).show()
        );
    }
}

