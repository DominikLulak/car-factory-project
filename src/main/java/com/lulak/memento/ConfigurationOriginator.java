package com.lulak.memento;

import com.lulak.model.CarComponent;

public class ConfigurationOriginator {
    private CarComponent currentComponent;

    public ConfigurationOriginator(CarComponent initialComponent) {
        this.currentComponent = initialComponent;
    }

    public CarComponent getCurrentComponent(){
        return currentComponent;
    }

    public void setCurrentComponent(CarComponent currentComponent){
        if(currentComponent == null){
            throw new IllegalArgumentException("Aktuální vozidlo nesmí být null.");
        }
        this.currentComponent = currentComponent;
    }

    public ConfigurationMemento createMemento(){
        return new ConfigurationMemento(currentComponent);
    }

    public void restore(ConfigurationMemento memento){
        if(memento == null){
            throw new IllegalArgumentException("Memento nesmí být null.");
        }
        this.currentComponent = memento.getSavedComponent();
    }
}
