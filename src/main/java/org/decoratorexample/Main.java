package org.decoratorexample;

import org.decoratorexample.decorators.AdicionalDecorator;
import org.decoratorexample.decorators.BancoCouroDecorator;
import org.decoratorexample.decorators.FarolLedDecorator;
import org.decoratorexample.decorators.SistemaMultiMidiaDecorator;
import org.decoratorexample.model.Carro;
import org.decoratorexample.model.CarroInterface;

public class Main {
    public static void main(String[] args) {

        CarroInterface carro = new Carro("Astra", 29999);
        System.out.println("Modelo: "+ carro.getModelo() + " | Valor: R$"+carro.getPreco());

        carro = new BancoCouroDecorator(carro);
        System.out.println("Modelo: "+ carro.getModelo() + " | Valor: R$"+carro.getPreco());

        carro = new FarolLedDecorator(carro);
        System.out.println("Modelo: "+ carro.getModelo() + " | Valor: R$"+carro.getPreco());

        carro = new SistemaMultiMidiaDecorator(carro);
        System.out.println("Modelo: "+ carro.getModelo() + " | Valor: R$"+carro.getPreco());
    }
}