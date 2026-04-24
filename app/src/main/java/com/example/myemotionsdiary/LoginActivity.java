package com.example.myemotionsdiary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtUsuario, edtPassword;
    Button btnIngresar, btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtPassword = findViewById(R.id.edtPassword);
        btnIngresar = findViewById(R.id.btnIngresar);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnIngresar.setOnClickListener(v -> {
            String user = edtUsuario.getText().toString();
            String pass = edtPassword.getText().toString();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Bienvenido " + user + " 🐱", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, HomeActivity.class));
            }
        });

        btnRegistrar.setOnClickListener(v ->
                Toast.makeText(this, "Registro exitoso para " + edtUsuario.getText().toString(), Toast.LENGTH_SHORT).show()
        );
    }
}
