package com.example.conversor

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var spTipo: Spinner
    lateinit var spOrigem: Spinner
    lateinit var spDestino: Spinner
    lateinit var etValor: EditText
    lateinit var btnConverter: Button
    lateinit var tvResultado: TextView

    val tipos = arrayOf("Distância", "Temperatura")
    val unidadesDistancia = arrayOf("mm", "cm", "m", "km")
    val unidadesTemperatura = arrayOf("Celsius", "Fahrenheit", "Kelvin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spTipo = findViewById(R.id.spTipo)
        spOrigem = findViewById(R.id.spUnidadeOrigem)
        spDestino = findViewById(R.id.spUnidadeDestino)
        etValor = findViewById(R.id.etValor)
        btnConverter = findViewById(R.id.btnConverter)
        tvResultado = findViewById(R.id.tvResultado)

        spTipo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipos)

        atualizarUnidades()

        spTipo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                atualizarUnidades()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnConverter.setOnClickListener {
            converter()
        }
    }

    fun atualizarUnidades() {
        val unidades = if (spTipo.selectedItem == "Distância") {
            unidadesDistancia
        } else {
            unidadesTemperatura
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, unidades)

        spOrigem.adapter = adapter
        spDestino.adapter = adapter
    }

    fun converter() {
        val valor = etValor.text.toString().toDoubleOrNull()

        if (valor == null) {
            tvResultado.text = "Digite um valor válido"
            return
        }

        val tipo = spTipo.selectedItem.toString()
        val origem = spOrigem.selectedItem.toString()
        val destino = spDestino.selectedItem.toString()

        val resultado = if (tipo == "Distância") {
            converterDistancia(valor, origem, destino)
        } else {
            converterTemperatura(valor, origem, destino)
        }

        tvResultado.text = "Resultado: $resultado"
    }

    fun converterDistancia(valor: Double, origem: String, destino: String): Double {
        val emMetros = when (origem) {
            "mm" -> valor / 1000
            "cm" -> valor / 100
            "m" -> valor
            "km" -> valor * 1000
            else -> valor
        }

        return when (destino) {
            "mm" -> emMetros * 1000
            "cm" -> emMetros * 100
            "m" -> emMetros
            "km" -> emMetros / 1000
            else -> emMetros
        }
    }

    fun converterTemperatura(valor: Double, origem: String, destino: String): Double {
        val celsius = when (origem) {
            "Celsius" -> valor
            "Fahrenheit" -> (valor - 32) * 5 / 9
            "Kelvin" -> valor - 273.15
            else -> valor
        }

        return when (destino) {
            "Celsius" -> celsius
            "Fahrenheit" -> (celsius * 9 / 5) + 32
            "Kelvin" -> celsius + 273.15
            else -> celsius
        }
    }
}