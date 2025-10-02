package com.example.recuperatorio;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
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


        binding.rbEuros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.cambiarConversion(true);
                binding.etDolares.setEnabled(viewModel.getmutableActivar().getValue());
                binding.rbDolares.setChecked(viewModel.getmutableActivar().getValue());
                binding.etEuros.setEnabled(viewModel.getmutableDesactivar().getValue());
                viewModel.botonSeleccionado(R.id.rbEuros);

            }


        });
        binding.rbDolares.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.cambiarConversion(false);
                binding.etEuros.setEnabled(viewModel.getmutableActivar().getValue());
                binding.rbEuros.setChecked(viewModel.getmutableActivar().getValue());
                binding.etDolares.setEnabled(viewModel.getmutableDesactivar().getValue());
                viewModel.botonSeleccionado(R.id.rbDolares);

            }
        });
        binding.btConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.convertir(binding.etEuros.getText().toString(),binding.etDolares.getText().toString());
                binding.tvConversion.setText(viewModel.getmutableResultado().getValue().toString());

            }

        });

    }}
