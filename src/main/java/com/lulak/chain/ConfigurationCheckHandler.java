package com.lulak.chain;

import com.lulak.model.Car;

public abstract class ConfigurationCheckHandler {
    private ConfigurationCheckHandler next;

    public ConfigurationCheckHandler linkWith(ConfigurationCheckHandler next){
        this.next = next;
        return next;
    }

    public final void check(Car car, String owner){
        validate(car, owner);
        if(next != null){
            next.check(car, owner);
        }
    }

    protected abstract void validate(Car car, String owner);
}
