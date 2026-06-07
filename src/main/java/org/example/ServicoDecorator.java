package org.example;

public abstract class ServicoDecorator implements ServicoVeterinario {
    protected ServicoVeterinario servicoWrapped;

    public ServicoDecorator(ServicoVeterinario servicoWrapped) {
        this.servicoWrapped = servicoWrapped;
    }
}