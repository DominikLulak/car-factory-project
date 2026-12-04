package com.lulak.chain;

import com.lulak.model.Car;

public class OwnerValidationHandler extends ConfigurationCheckHandler{

    @Override
    protected void validate(Car car, String owner){
        if(owner == null || owner.isBlank()){
            throw new IllegalArgumentException("Jméno majitele nesmí být prázdné");
        }
    }
}
