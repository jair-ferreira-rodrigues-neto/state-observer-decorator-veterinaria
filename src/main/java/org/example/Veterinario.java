package org.example;

public class Veterinario implements AtendimentoObserver {
    private String ultimaNotificacao;

    @Override
    public void atualizar(Atendimento atendimento) {
        this.ultimaNotificacao = "Veterinário notificado. Novo estado: " + atendimento.getEstado().getClass().getSimpleName();
    }

    public String getUltimaNotificacao() { return ultimaNotificacao; }
}