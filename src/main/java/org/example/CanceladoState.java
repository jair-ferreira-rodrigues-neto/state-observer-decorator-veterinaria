package org.example;

public class CanceladoState implements AtendimentoState {
    @Override
    public void avancar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado não pode avançar.");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento já está cancelado.");
    }
}