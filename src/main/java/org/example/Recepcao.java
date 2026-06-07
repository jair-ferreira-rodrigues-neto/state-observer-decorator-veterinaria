package org.example;

public class Recepcao implements AtendimentoObserver {
    private String ultimaNotificacao;

    @Override
    public void atualizar(Atendimento atendimento) {
        this.ultimaNotificacao = "Recepção atualizada. Estado: " + atendimento.getEstado().getClass().getSimpleName();
    }

    public String getUltimaNotificacao() { return ultimaNotificacao; }
}