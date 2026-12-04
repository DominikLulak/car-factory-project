package com.lulak.memento;

import com.lulak.model.CarComponent;

public class ConfigurationMemento {
    private final CarComponent savedComponent;

    public ConfigurationMemento(CarComponent savedComponent) {
        if(savedComponent == null){
            throw new IllegalArgumentException("Ukládaná komponenta vozidla nesmí být null.");
        }
        this.savedComponent = savedComponent;
    }

    CarComponent getSavedComponent(){
        return savedComponent;
    }
}
