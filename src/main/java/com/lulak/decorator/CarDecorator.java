package com.lulak.decorator;

import com.lulak.model.CarComponent;

public abstract class CarDecorator implements CarComponent {
    private final CarComponent decoratedCar;

    protected CarDecorator(CarComponent decoratedCar){
        if(decoratedCar == null){
            throw new IllegalArgumentException("Obalované vozidlo nesmí být null");
        }
        this.decoratedCar = decoratedCar;
    }

    @Override
    public String getDescription(){
        return decoratedCar.getDescription();
    }

    @Override
    public double getPrice(){
        return decoratedCar.getPrice();
    }
}
