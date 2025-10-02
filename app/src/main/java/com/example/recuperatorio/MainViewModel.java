package com.example.recuperatorio;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {

   private boolean botonEuro = false;
   private boolean botonDolar = false;

   private MutableLiveData<Boolean> mutableDolarAEuro;
   private MutableLiveData<Boolean> mutableEuroADolar;
   private MutableLiveData<Double> mutableResultado;
   private MutableLiveData<String> mutableError;



   public LiveData<Boolean> getMutableDolarAEuro() {
      if (mutableDolarAEuro == null) {
         mutableDolarAEuro = new MutableLiveData<>();
      }
      return mutableDolarAEuro;
   }

   public LiveData<Boolean> getMutableEuroADolar() {
      if (mutableEuroADolar == null) {
         mutableEuroADolar = new MutableLiveData<>();
      }
      return mutableEuroADolar;
   }

   public LiveData<Double> getMutableResultado() {
      if (mutableResultado == null) {
         mutableResultado = new MutableLiveData<>();
      }
      return mutableResultado;
   }

   public LiveData<String> getMutableError() {
      if (mutableError == null) {
         mutableError = new MutableLiveData<>();
      }
      return mutableError;
   }


   public void botonSeleccionado(int id){

      if (id == R.id.rbDolares) {
         mutableDolarAEuro.setValue(true);
         mutableEuroADolar.setValue(false);
         botonDolar = true;
         botonEuro = false;
      } else {
         mutableEuroADolar.setValue(true);
         mutableDolarAEuro.setValue(false);
         botonEuro = true;
         botonDolar = false;
      }
   }



   public void convertir(String Dolar, String Euro){
      double EuroDouble = 0;
      double DolarDouble = 0;

      if(!Euro.isEmpty()){
         EuroDouble = Double.parseDouble(Euro);
      }
      if(!Dolar.isEmpty()){
         DolarDouble = Double.parseDouble(Dolar);
      }

      if(botonEuro == true ){
         EuroDouble = EuroDouble * 1.17;
         mutableResultado.setValue(EuroDouble);

      } else if(botonDolar == true){
         DolarDouble = DolarDouble * 0.85;
         mutableResultado.setValue(DolarDouble);

      }
      }
   }



