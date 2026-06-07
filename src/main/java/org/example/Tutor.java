package org.example;

public class Tutor implements AtendimentoObserver {
    private String nome;
    private String ultimaNotificacao;

    public Tutor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    @Override
    public void atualizar(Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + nome + ", o atendimento do seu pet mudou para: " + atendimento.getEstado().getClass().getSimpleName();
    }
}