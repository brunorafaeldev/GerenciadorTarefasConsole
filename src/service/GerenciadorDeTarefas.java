package service;

import model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeTarefas {

    private List<Tarefa> tarefas;

    public GerenciadorDeTarefas() {
        this.tarefas = new ArrayList<>();

    }

    public void adicionarTarefa(Tarefa novTarefa) {
        this.tarefas.add(novTarefa);

        System.out.println("Tarefa adicionada com sucesso");
    }

    public List<Tarefa> listarTodas() {
        return this.tarefas;
    }

    public boolean removerTarefa(int indice) {

        if (indice >= 0 && indice < tarefas.size()) {
            tarefas.remove(indice);
            return true;
        }

        return false;
    }

    public boolean marcarComoConcluida(int indice) {
        if (indice >= 0 && indice < tarefas.size()) {
            Tarefa tarefa = tarefas.get(indice);

            tarefa.setConcluida(true);
            return true;
        }

        return false;
    }

    public List<Tarefa> listarPendentes() {

        List<Tarefa> tarefasPendentes = new ArrayList<>();

        for (Tarefa tarefa : this.tarefas) {
            if (!tarefa.isConcluida()) {
                tarefasPendentes.add(tarefa);
            }
        }

        return tarefasPendentes;

    }

}
