package org.decoratorexample.decorators;

import org.decoratorexample.model.CarroInterface;

public abstract class AdicionalDecorator implements CarroInterface {

    protected CarroInterface carroInterface;

    public AdicionalDecorator(CarroInterface carro){
        this.carroInterface = carro;
    }

    @Override
    public String getModelo(){
        return carroInterface.getModelo();
    }

    @Override
    public double getPreco(){
        return carroInterface.getPreco();
    }
}
