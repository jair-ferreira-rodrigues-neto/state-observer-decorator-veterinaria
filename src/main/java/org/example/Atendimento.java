package org.example;

import java.util.ArrayList;
import java.util.List;

public class Atendimento {
    private Tutor tutor;
    private Animal animal;
    private ServicoVeterinario servico;
    private AtendimentoState estadoAtual;
    private List<AtendimentoObserver> observadores = new ArrayList<>();

    public Atendimento(Tutor tutor, Animal animal, ServicoVeterinario servico) {
        this.tutor = tutor;
        this.animal = animal;
        this.servico = servico;
        this.estadoAtual = new AgendadoState();
    }

    public void adicionarObservador(AtendimentoObserver observer) {
        observadores.add(observer);
    }

    public void setEstado(AtendimentoState novoEstado) {
        this.estadoAtual = novoEstado;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (AtendimentoObserver obs : observadores) {
            obs.atualizar(this);
        }
    }

    public void avancar() {
        estadoAtual.avancar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }

    public AtendimentoState getEstado() {
        return estadoAtual;
    }

    public ServicoVeterinario getServico() {
        return servico;
    }
}