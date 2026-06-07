package org.example;

public class BanhoDecorator extends ServicoDecorator {
    public BanhoDecorator(ServicoVeterinario servicoWrapped) {
        super(servicoWrapped);
    }

    @Override
    public double getValor() {
        return servicoWrapped.getValor() + 40.0;
    }

    @Override
    public String getDescricao() {
        return servicoWrapped.getDescricao() + " (+ Banho)";
    }
}