package com.example.informaitoracme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtCelular, edtEmail;
    Button btnNovo,btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = (EditText) findViewById(R.id.edtNome);
        edtCelular = (EditText) findViewById(R.id.edtCelular);
        edtEmail = (EditText) findViewById(R.id.edtEmail);

        btnNovo = (Button) findViewById(R.id.btnNovo);
        btnEnviar = (Button) findViewById(R.id.btnEnviar);

        btnNovo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtNome.setText("");
                edtEmail.setText("");
                edtCelular.setText("");
                edtNome.requestFocus();
            }
        });

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent enviarDados = new Intent(MainActivity.this, DadosActivity.class);

                Bundle bundle = new Bundle();
                bundle.putString("varNome", edtNome.getText().toString());
                bundle.putString("varCelular", edtCelular.getText().toString());
                bundle.putString("varEmail", edtEmail.getText().toString());

                enviarDados.putExtras(bundle);
                startActivity(enviarDados);
            }
        });



    }
}