package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtendimentoVeterinarioTest {

    private Tutor tutor;
    private Animal animal;
    private ServicoVeterinario servicoBase;
    private Atendimento atendimento;

    @BeforeEach
    public void setUp() {
        tutor = new Tutor("João");
        animal = new Animal("Rex");
        servicoBase = new ConsultaBase();
        atendimento = new Atendimento(tutor, animal, servicoBase);
    }

    @Test
    public void testMudancaValidaDeSituacao() {
        assertTrue(atendimento.getEstado() instanceof AgendadoState);

        atendimento.avancar();
        assertTrue(atendimento.getEstado() instanceof EmAtendimentoState);

        atendimento.avancar();
        assertTrue(atendimento.getEstado() instanceof FinalizadoState);
    }

    @Test
    public void testTentativaDeMudancaInvalida() {
        atendimento.avancar();
        atendimento.avancar();

        assertThrows(IllegalStateException.class, () -> {
            atendimento.cancelar();
        });
    }

    @Test
    public void testEnvioAutomaticoDeAvisos() {
        Veterinario vet = new Veterinario();
        Recepcao recepcao = new Recepcao();

        atendimento.adicionarObservador(tutor);
        atendimento.adicionarObservador(vet);
        atendimento.adicionarObservador(recepcao);

        atendimento.cancelar();

        assertTrue(tutor.getUltimaNotificacao().contains("CanceladoState"));
        assertTrue(vet.getUltimaNotificacao().contains("CanceladoState"));
        assertTrue(recepcao.getUltimaNotificacao().contains("CanceladoState"));
    }

    @Test
    public void testCalculoValorComMultiplasRegras() {
        ServicoVeterinario servico = new ConsultaBase();
        servico = new TaxaDomiciliarDecorator(servico);
        servico = new DescontoAdotadoDecorator(servico);
        servico = new BanhoDecorator(servico);

        assertEquals(175.0, servico.getValor(), 0.01);
        assertTrue(servico.getDescricao().contains("Taxa Domiciliar"));
        assertTrue(servico.getDescricao().contains("Banho"));
    }
}