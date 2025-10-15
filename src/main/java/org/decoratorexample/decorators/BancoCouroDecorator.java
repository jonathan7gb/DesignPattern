package org.decoratorexample.decorators;

import org.decoratorexample.model.CarroInterface;

public class BancoCouroDecorator extends AdicionalDecorator {

    public BancoCouroDecorator(CarroInterface carroInterface){
        super(carroInterface);
    }

    @Override
    public String getModelo(){
        return carroInterface.getModelo() + " + Bancos de Couro";
    }

    @Override
    public double getPreco(){
        return (carroInterface.getPreco() + 2000);
    }
}
