package org.example;

public class AgendadoState implements AtendimentoState {
    @Override
    public void avancar(Atendimento atendimento) {
        atendimento.setEstado(new EmAtendimentoState());
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        atendimento.setEstado(new CanceladoState());
    }
}