package com.example.recuperatorio;

import android.widget.Toast;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {



   private MutableLiveData<Double> mutableResultado = new MutableLiveData<>(0.0);

   private boolean botonEuro = false;

   private boolean botonDolar = false;



   private MutableLiveData<Boolean> mutableDesactivar = new MutableLiveData<>(false);
   private MutableLiveData<Boolean> mutableActivar = new MutableLiveData<>(true);
   MutableLiveData<Integer> mutableConversion = new MutableLiveData<Integer>();


   public LiveData<Double> getmutableResultado(){
      if(mutableResultado == null){

         mutableResultado = new MutableLiveData<Double>();
      }
      return mutableResultado;
   }

   public LiveData<Boolean> getmutableDesactivar(){

      if(mutableDesactivar == null){

         mutableDesactivar = new MutableLiveData<Boolean>();
      }
      return mutableDesactivar;
   }

   public LiveData<Integer> getMutableConversion() {
      if(mutableConversion == null){

         mutableConversion = new MutableLiveData<Integer>();

      } return mutableConversion;
   }

   public LiveData<Boolean> getmutableActivar(){
      if(mutableActivar == null){

         mutableActivar = new MutableLiveData<Boolean>();
      }
      return mutableActivar;
   }
   public void cambiarConversion(boolean rbEuros) {
      if(rbEuros == true){
      mutableActivar.setValue(false);
      mutableDesactivar.setValue(true);
      }
   }
   public void botonSeleccionado(int id){

      if(id == R.id.rbEuros){
         botonEuro = true;
         botonDolar = false;
      }else if(id == R.id.rbDolares){
         botonEuro = false;
         botonDolar = true;
      }
   }


   public void convertir(String Euro, String Dolar){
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

      }}
   }



