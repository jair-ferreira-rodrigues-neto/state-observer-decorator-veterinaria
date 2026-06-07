package org.example;

public class DescontoAdotadoDecorator extends ServicoDecorator {
    public DescontoAdotadoDecorator(ServicoVeterinario servicoWrapped) {
        super(servicoWrapped);
    }

    @Override
    public double getValor() {
        return servicoWrapped.getValor() * 0.90;
    }

    @Override
    public String getDescricao() {
        return servicoWrapped.getDescricao() + " (Desconto Pet Adotado)";
    }
}