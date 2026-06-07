package org.example;

public class EmAtendimentoState implements AtendimentoState {
    @Override
    public void avancar(Atendimento atendimento) {
        atendimento.setEstado(new FinalizadoState());
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento em andamento não pode ser cancelado diretamente.");
    }
}