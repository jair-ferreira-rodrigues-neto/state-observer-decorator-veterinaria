package org.example;

public interface AtendimentoState {
    void avancar(Atendimento atendimento);

    void cancelar(Atendimento atendimento);
}