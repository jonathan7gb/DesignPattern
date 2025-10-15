package org.decoratorexample.decorators;

import org.decoratorexample.model.CarroInterface;

public class SistemaMultiMidiaDecorator extends AdicionalDecorator{

    public SistemaMultiMidiaDecorator(CarroInterface carroInterface){
        super(carroInterface);
    }

    @Override
    public String getModelo(){
        return carroInterface.getModelo() + " + Sistema Multi Mídia";
    }

    @Override
    public double getPreco(){
        return (carroInterface.getPreco() + 1000);
    }
}
