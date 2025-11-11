package com.example.Aplicacion1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    Button botonLogin;
    Button botonInvitado;
    TextInputEditText campoUsuario;
    TextInputEditText campoPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        botonLogin = findViewById(R.id.botonLogin);
        botonInvitado = findViewById(R.id.botonInvitado);
        campoUsuario = findViewById(R.id.editTextUsuario);
        campoPassword = findViewById(R.id.editTextPassword);


        botonInvitado.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
        });


        botonLogin.setOnClickListener(v -> {


            String usuario = campoUsuario.getText().toString().trim();
            String password = campoPassword.getText().toString().trim();


            if (usuario.isEmpty()) {

                campoUsuario.setError("El usuario es obligatorio");
                return;
            } else {
                campoUsuario.setError(null);
            }


            if (password.isEmpty()) {
                campoPassword.setError("La contraseña es obligatoria");
                return;
            } else {
                campoPassword.setError(null);
            }


            Intent intent = new Intent(LoginActivity.this, LoggedInActivity.class);
            startActivity(intent);
        });
    }
}