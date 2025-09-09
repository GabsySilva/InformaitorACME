package com.example.informaitoracme;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DadosActivity extends AppCompatActivity {

    TextView txtNome, txtCelular, txtEmail;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dados);

        txtNome = (TextView) findViewById(R.id.txtNome);
        txtCelular = (TextView) findViewById(R.id.txtCelular);
        txtEmail = (TextView) findViewById(R.id.txtEmail);

        btnVoltar = (Button) findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DadosActivity.this.finish();
            }
        });


    }
}