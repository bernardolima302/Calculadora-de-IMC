package com.example.calculadoradeimc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Configura insets da tela
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Conectando componentes
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        btnCalcular = findViewById(R.id.btnCalcular)
        tvResultado = findViewById(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            calcularIMC()
        }
    }

    private fun calcularIMC() {
        val pesoStr = etPeso.text.toString()
        val alturaStr = etAltura.text.toString()

        if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
            tvResultado.text = "Por favor, preencha todos os campos."
            return
        }

        val peso = pesoStr.toFloatOrNull()
        val altura = alturaStr.toFloatOrNull()

        if (peso == null || altura == null || altura <= 0f) {
            tvResultado.text = "Valores inválidos. Tente novamente."
            return
        }

        val imc = peso / (altura * altura)

        val classificacao = when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 24.9 -> "Peso normal"
            imc < 29.9 -> "Sobrepeso"
            imc < 34.9 -> "Obesidade Grau I"
            imc < 39.9 -> "Obesidade Grau II"
            else -> "Obesidade Grau III"
        }

        tvResultado.text = "IMC: %.2f\nClassificação: %s".format(imc, classificacao)
    }
}
