package org.example;

public class FinalizadoState implements AtendimentoState {
    @Override
    public void avancar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento já está finalizado.");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Um atendimento Finalizado não pode ser cancelado.");
    }
}