package com.example.calculadoradeimc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText editPeso;
    private EditText editAltura;
    private TextView textResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editAltura = findViewById(R.id.inputAltura);
        editPeso = findViewById(R.id.inputPeso);
        textResultado = findViewById(R.id.resultado);
    }

    public void calcularIMC(View v){
        Double peso = Double.parseDouble(editPeso.getText().toString());
        Double altura = Double.parseDouble(editAltura.getText().toString());
        Double imcNumero = peso / Math.pow(altura, 2);
        String imcString;

        if (imcNumero < 18.5) {
            imcString = "Abaixo do peso";
        } else if (imcNumero < 25) {
            imcString = "Peso normal";
        } else if (imcNumero < 30) {
            imcString = "Sobrepeso";
        } else if (imcNumero < 35) {
            imcString = "Obesidade grau I";
        } else if (imcNumero < 40) {
            imcString = "Obesidade grau II";
        } else {
            imcString = "Obesidade grau III (mórbida)";
        }
        textResultado.setText("Resultado: " + imcNumero + "("+imcString+")");
    }
}