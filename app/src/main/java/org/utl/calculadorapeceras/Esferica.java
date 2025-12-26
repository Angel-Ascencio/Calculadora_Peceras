package org.utl.calculadorapeceras;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;

public class Esferica extends AppCompatActivity {

    EditText txtRadio;
    TextView txtResultado;
    Button btnRegresar;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_esferica);

        txtRadio=findViewById(R.id.txtRadio);
        btnRegresar=findViewById(R.id.btnRegresar);
        btnCalcular=findViewById(R.id.btnCalcular);
        txtResultado=findViewById(R.id.txtResultado);

        Bundle extras = getIntent().getExtras();
        System.out.println("La pecera a calcular es: " + extras.getString("Pecera"));
        Toast.makeText(this, "La pecera a calcular es: " + extras.getString("Pecera"),
                Toast.LENGTH_SHORT).show();

        btnRegresar.setOnClickListener(view -> {
            Intent abrirPrimeraVista = new Intent(this, MainActivity.class);
            startActivity(abrirPrimeraVista);
        });
        btnCalcular.setOnClickListener(view ->{
            Calcular();
        });
    }
    public void Calcular(){
        double radio, resultado;
        radio=Double.parseDouble(txtRadio.getText().toString());
        DecimalFormat df = new DecimalFormat("#.##");
        resultado=((67*(Math.pow(radio, 3)))/16);
        resultado=(resultado*0.001);
        txtResultado.setText(String.valueOf(df.format(resultado))+ " L");
    }
}