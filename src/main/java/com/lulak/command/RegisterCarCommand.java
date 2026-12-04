package com.lulak.command;

import com.lulak.adapter.RegistryTarget;
import com.lulak.chain.ConfigurationCheckHandler;
import com.lulak.model.Car;

public class RegisterCarCommand implements Command{
    private final RegistryTarget registryTarget;
    private final ConfigurationCheckHandler checkChain;
    private final String owner;
    private final Car car;

    public RegisterCarCommand(
            RegistryTarget registryTarget,
            ConfigurationCheckHandler checkChain,
            String owner,
            Car car
    ) {
        if(registryTarget == null){
            throw new IllegalArgumentException("Cílový registr nesmí být null");
        }
        if(car == null){
            throw new IllegalArgumentException("Vozidlo nesmí být null");
        }
        this.registryTarget = registryTarget;
        this.checkChain = checkChain;
        this.owner = owner;
        this.car = car;
    }

    @Override
    public void execute(){
        if(checkChain != null){
            checkChain.check(car, owner);
        }
        registryTarget.registerCar(owner, car);
    }
}
