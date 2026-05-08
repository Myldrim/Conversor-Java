package com.example.conversor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsuario;
    EditText etSenha;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsuario = findViewById(R.id.etUsuario);
        etSenha = findViewById(R.id.etSenha);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String usuario = etUsuario.getText().toString();
                String senha = etSenha.getText().toString();

                if (usuario.equals("Teste") && senha.equals("123")) {

                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);

                    startActivity(intent);

                    finish();

                } else {

                    Toast.makeText(
                            LoginActivity.this,
                            "Usuário ou senha inválidos",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}