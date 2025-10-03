package com.example.triangulo4b.View

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contract.ContractTriangulo
import com.example.triangulo4b.Presenter.PresenterTriangulo
import com.example.triangulo4b.R

class MainActivity : AppCompatActivity(), ContractTriangulo.vistaTriangulo {
    //Declaramos el txtResultado para poder usarlo
   private lateinit var txtResultado: TextView;
   private lateinit var  presentador: ContractTriangulo.presenterTriangulo


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //inicializamos los componentes que vamos a utilizar.

        val txtL1 = findViewById<EditText>(R.id.edtl1);
        val txtl2 = findViewById<EditText>(R.id.edtl2);
        val txtl3 = findViewById<EditText>(R.id.edtl3);
        val btnArea = findViewById<Button>(R.id.btnArea);
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro);
        val btnTipo = findViewById<Button>(R.id.btnTipo);
        txtResultado = findViewById<TextView>(R.id.edtlResultado);

        //Inicializamos al presentador

        presentador = PresenterTriangulo(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener {
            val l1 = txtL1.text.toString().toFloat();
            val l2 = txtl2.text.toString().toFloat();
            val l3 = txtl3.text.toString().toFloat();
            presentador.perimetro(l1,l2,l3);

        }
        btnArea.setOnClickListener {
            val l1 = txtL1.text.toString().toFloat();
            val l2 = txtl2.text.toString().toFloat();
            val l3 = txtl3.text.toString().toFloat();

          presentador.area(l1,l2,l3);
        }
        btnTipo.setOnClickListener {
            val l1 = txtL1.text.toString().toFloat();
            val l2 = txtl2.text.toString().toFloat();
            val l3 = txtl3.text.toString().toFloat();
            presentador.tipo(l1,l2,l3);

        }
    }
        override fun ShowArea(area: Float)
        {
            txtResultado.text = "El área es: ${area}"
        }

        override fun ShowPerimetro(perimetro: Float) {
            txtResultado.text = "El perimetro es: ${perimetro}"
        }

        override fun ShowTipo(tipo: String) {
            txtResultado.text = "El triangulo: ${tipo}"
        }

        override fun ShowError(msg: String) {
            txtResultado.text = msg;
        }

}