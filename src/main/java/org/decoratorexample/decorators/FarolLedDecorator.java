package org.decoratorexample.decorators;

import org.decoratorexample.model.CarroInterface;

public class FarolLedDecorator extends AdicionalDecorator{

    public FarolLedDecorator(CarroInterface carroInterface){
        super(carroInterface);
    }

    @Override
    public String getModelo(){
        return carroInterface.getModelo() + " + Farol Led";
    }

    @Override
    public double getPreco(){
        return (carroInterface.getPreco()+600);
    }
}
