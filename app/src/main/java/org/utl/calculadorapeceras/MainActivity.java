package org.utl.calculadorapeceras;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioButton;

public class MainActivity extends AppCompatActivity {

    RadioButton rbCuadrada;
    RadioButton rbCilindrica;
    RadioButton rbEsferica;
    RadioButton rbRectangular;
    RadioButton rbTriangular;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rbCuadrada = findViewById(R.id.rbCuadrada);
        rbCilindrica = findViewById(R.id.rbCilindrica);
        rbEsferica = findViewById(R.id.rbEsferica);
        rbRectangular = findViewById(R.id.rbRectangular);
        rbTriangular = findViewById(R.id.rbTriangular);

        rbCuadrada.setOnClickListener(view ->{
            Intent abrirSegundaVista=new Intent(this, Cuadrada.class);
            abrirSegundaVista.putExtra("Pecera","CUADRADA");
            startActivity(abrirSegundaVista);
        });
        rbCilindrica.setOnClickListener(view ->{
            Intent abrirTerceraVista=new Intent(this, Cilindrica.class);
            abrirTerceraVista.putExtra("Pecera","CILÍNDRICA");
            startActivity(abrirTerceraVista);
        });
        rbEsferica.setOnClickListener(view ->{
            Intent abrirCuartaVista=new Intent(this, Esferica.class);
            abrirCuartaVista.putExtra("Pecera","ESFÉRICA");
            startActivity(abrirCuartaVista);
        });
        rbTriangular.setOnClickListener(view ->{
            Intent abrirQuintaVista=new Intent(this, Triangular.class);
            abrirQuintaVista.putExtra("Pecera","TRIANGULAR");
            startActivity(abrirQuintaVista);
        });
        rbRectangular.setOnClickListener(view ->{
            Intent abrirSextaVista=new Intent(this, Rectangular.class);
            abrirSextaVista.putExtra("Pecera","RECTANGULAR");
            startActivity(abrirSextaVista);
        });
    }
}