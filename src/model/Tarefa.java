package model;

import java.time.LocalDateTime;

public class Tarefa {

    private String titulo;
    private String descricao;
    private LocalDateTime dataCriacao;
    private boolean concluida;

    public Tarefa(String titulo, String descricao) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.dataCriacao = LocalDateTime.now();
        this.concluida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    @Override
    public String toString() {
        String status = this.concluida ? "CONCLUÌDA" : "PENDENTE";
        return String.format("[%s] Título: %s, Descrição: %s, Criada em: %s", status, titulo, descricao, dataCriacao.toLocalDate());

    }

}
