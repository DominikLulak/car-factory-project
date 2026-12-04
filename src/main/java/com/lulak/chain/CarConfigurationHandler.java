package com.lulak.chain;

import com.lulak.model.Car;

public class CarConfigurationHandler extends ConfigurationCheckHandler{

    @Override
    protected void validate(Car car, String owner){
        if(car == null){
            throw new IllegalArgumentException("Vozidlo nesmí být null");
        }
        if(car.getModelName() == null || car.getModelName().isBlank()){
            throw new IllegalStateException("Vozidlo musí mít platný název modelu");
        }
        if(car.getColor() == null || car.getColor().isBlank()){
            throw new IllegalStateException("Vozidlo musí mít platnou barvu");
        }
    }
}
