package com.example.adivinaelnumero;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;


public class MainActivity extends AppCompatActivity {
    private TextView txt_msgRango;
    private EditText input_resp;
    private Button btn_generar;
    private Button btn_comprobar;
    private TextView txt_msgResul;
    private Button btn_reiniciar;
    int numeroRandom=0;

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

        input_resp=(EditText) findViewById(R.id.input_resp);
        txt_msgRango = findViewById(R.id.txt_msgRango);
        txt_msgResul = findViewById(R.id.txt_resul);
        btn_generar = findViewById(R.id.btn_generar);
        btn_comprobar = findViewById(R.id.btn_comprobar);
        btn_reiniciar = findViewById(R.id.btn_reiniciar);


    }

    public void generar(View view){

        int nivelAlto=0;
        int nivelBajo=0;
        boolean generado=false;
        Random ran=new Random();
        do {
            numeroRandom=ran.nextInt(50)+1;
            nivelAlto = Math.min(numeroRandom + 2, 50);
            nivelBajo = Math.max(numeroRandom - 2, 1);

            if(nivelAlto<50&&nivelBajo>0){
                txt_msgRango.setText("El número está entre "+nivelBajo+" y "+nivelAlto);
                generado=true;
            }
        }while(!generado);
    }

    public void comprobar(View view){
        String texto = input_resp.getText().toString().trim();
        if (texto.isEmpty()) {
            txt_msgResul.setText("Ingresa un número");
            return;
        }
        int res = Integer.parseInt(texto);


        if (res==numeroRandom){
            txt_msgResul.setText("Correcto!\n" +
                    "el numero es: "+numeroRandom);
        }

        if (res>numeroRandom){
            txt_msgResul.setText("Te pasaste \n" +
                    "el numero era: "+numeroRandom);
        }

        if (res<numeroRandom){
            txt_msgResul.setText("Muy bajo \n" +
                    "el numero era: "+numeroRandom);
        }
    }

    public void reiniciar(View view){
        txt_msgRango.setText("- - - - -");
        txt_msgResul.setText("Esperando resultado");
        input_resp.setText(null);
    }
}