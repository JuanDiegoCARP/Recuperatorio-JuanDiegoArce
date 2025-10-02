package com.example.recuperatorio;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.recuperatorio.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        viewModel.getMutableEuroADolar().observe(this, valor -> {
            binding.etEuros.setEnabled(false);
            binding.etDolares.setEnabled(true);
            binding.etDolares.setText("");
            binding.tvConversion.setText("");
        });

        viewModel.getMutableDolarAEuro().observe(this, valor -> {
            binding.etDolares.setEnabled(false);
            binding.etEuros.setEnabled(true);
            binding.etEuros.setText("");
            binding.tvConversion.setText("");
        });

        viewModel.getMutableResultado().observe(this, resultado ->{
                binding.tvConversion.setText(String.valueOf(resultado));
            binding.tvError.setText("");
        });

        viewModel.getMutableError().observe(this, mensaje -> {
            binding.tvError.setText(mensaje);
        });

        binding.rgOpciones.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                viewModel.botonSeleccionado(checkedId);
            }
        });

        binding.btConvertir.setOnClickListener(v -> {
            String ValorDolares = binding.etDolares.getText().toString();
            String ValorEuros = binding.etEuros.getText().toString();

            viewModel.convertir(ValorDolares, ValorEuros);

        });

    }}
