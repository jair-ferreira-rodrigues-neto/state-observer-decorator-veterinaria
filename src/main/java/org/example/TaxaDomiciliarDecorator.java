package org.example;

public class TaxaDomiciliarDecorator extends ServicoDecorator {
    public TaxaDomiciliarDecorator(ServicoVeterinario servicoWrapped) {
        super(servicoWrapped);
    }

    @Override
    public double getValor() {
        return servicoWrapped.getValor() + 50.0;
    }

    @Override
    public String getDescricao() {
        return servicoWrapped.getDescricao() + " (+ Taxa Domiciliar)";
    }
}