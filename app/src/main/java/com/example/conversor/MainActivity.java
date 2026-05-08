package com.example.conversor;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ListView;
import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spTipo;
    Spinner spOrigem;
    Spinner spDestino;
    EditText etValor;
    Button btnConverter;
    TextView tvResultado;
    ListView listHistorico;
    ArrayList<String> historico;
    ArrayAdapter<String> historicoAdapter;

    String[] tipos = {"Distância", "Temperatura"};
    String[] unidadesDistancia = {"mm", "cm", "m", "km"};
    String[] unidadesTemperatura = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spTipo = findViewById(R.id.spTipo);
        spOrigem = findViewById(R.id.spUnidadeOrigem);
        spDestino = findViewById(R.id.spUnidadeDestino);
        etValor = findViewById(R.id.etValor);
        btnConverter = findViewById(R.id.btnConverter);
        tvResultado = findViewById(R.id.tvResultado);
        listHistorico = findViewById(R.id.listHistorico);
        historico = new ArrayList<>();
        historicoAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                historico
        );
        listHistorico.setAdapter(historicoAdapter);

        ArrayAdapter<String> adapterTipos = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                tipos
        );

        spTipo.setAdapter(adapterTipos);

        atualizarUnidades();

        spTipo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                atualizarUnidades();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        btnConverter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                converter();
            }
        });
    }

    public void atualizarUnidades() {

        String[] unidades;

        if (spTipo.getSelectedItem().toString().equals("Distância")) {
            unidades = unidadesDistancia;
        } else {
            unidades = unidadesTemperatura;
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                unidades
        );

        spOrigem.setAdapter(adapter);
        spDestino.setAdapter(adapter);
    }

    public void converter() {

        String textoValor = etValor.getText().toString();

        if (textoValor.isEmpty()) {
            tvResultado.setText("Digite um valor válido");
            return;
        }

        double valor;

        try {
            valor = Double.parseDouble(textoValor);
        } catch (Exception e) {
            tvResultado.setText("Digite um valor válido");
            return;
        }

        String tipo = spTipo.getSelectedItem().toString();
        String origem = spOrigem.getSelectedItem().toString();
        String destino = spDestino.getSelectedItem().toString();

        double resultado;

        if (tipo.equals("Distância")) {
            resultado = converterDistancia(valor, origem, destino);
        } else {
            resultado = converterTemperatura(valor, origem, destino);
        }

        tvResultado.setText("Resultado: " + resultado);

        String itemHistorico =
                valor + " " + origem +
                        " -> " +
                        destino +
                        " = " +
                        resultado;

        historico.add(itemHistorico);

        historicoAdapter.notifyDataSetChanged();
    }

    public double converterDistancia(double valor, String origem, String destino) {

        double emMetros;

        switch (origem) {
            case "mm":
                emMetros = valor / 1000;
                break;

            case "cm":
                emMetros = valor / 100;
                break;

            case "m":
                emMetros = valor;
                break;

            case "km":
                emMetros = valor * 1000;
                break;

            default:
                emMetros = valor;
                break;
        }

        switch (destino) {
            case "mm":
                return emMetros * 1000;

            case "cm":
                return emMetros * 100;

            case "m":
                return emMetros;

            case "km":
                return emMetros / 1000;

            default:
                return emMetros;
        }
    }

    public double converterTemperatura(double valor, String origem, String destino) {

        double celsius;

        switch (origem) {

            case "Celsius":
                celsius = valor;
                break;

            case "Fahrenheit":
                celsius = (valor - 32) * 5 / 9;
                break;

            case "Kelvin":
                celsius = valor - 273.15;
                break;

            default:
                celsius = valor;
                break;
        }

        switch (destino) {

            case "Celsius":
                return celsius;

            case "Fahrenheit":
                return (celsius * 9 / 5) + 32;

            case "Kelvin":
                return celsius + 273.15;

            default:
                return celsius;
        }
    }
}