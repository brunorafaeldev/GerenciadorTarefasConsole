package app;

import service.GerenciadorDeTarefas;
import model.Tarefa;

import java.util.List;
import java.util.Scanner;

public class App {

    private static Scanner scanner = new Scanner(System.in);

    private static GerenciadorDeTarefas gerenciador = new GerenciadorDeTarefas();

    public static void main(String[] args) {

        System.out.println(">>> Bem-vindo ao Gerenciador de tarefas em Java <<<");

        boolean rodando = true;

        while (rodando) {

            exibirMenu();

            if (scanner.hasNextInt()) {
                int escolha = scanner.nextInt();
                scanner.nextLine();

                switch (escolha) {
                    case 1:
                        adicionarTarefa();
                        break;
                    case 2:
                        listarTarefas(gerenciador.listarTodas());
                        break;
                    case 3:
                        marcarConcluida();
                        break;
                    case 4:
                        removerTarefa();
                        break;
                    case 5:
                        listarTarefas(gerenciador.listarPendentes());
                        break;
                    case 0:
                        rodando = false;
                        System.out.println("Programa encerrado, obrigado por usar!");
                        break;

                    default:
                        System.out.println("Opção inválida, tente novamente.");

                        break;
                }
            } else {
                System.out.println("Entrada inválida, por favor, digite um número.");
                scanner.nextLine();

            }

        }

        scanner.close();

    }

    private static void exibirMenu() {
        System.out.println("\n --- MENU ---");
        System.out.println("1. Adicionar tarefa");
        System.out.println("2. Listar todas as tarefas");
        System.out.println("3. Marcar tarefa como concluída");
        System.out.println("4. Remover tarefa");
        System.out.println("5. Listas apenas tarefas pendentes");
        System.out.println("0. Sair");
        System.out.println("Escolha uma opção: ");
    }

    public static void adicionarTarefa() {

        System.out.println("Título da tarefa");
        String titulo = scanner.nextLine();
        System.out.println("Descrição da tarefa");
        String descricao = scanner.nextLine(); 

        Tarefa novaTarefa = new Tarefa(titulo, descricao);

        gerenciador.adicionarTarefa(novaTarefa);

    }

    private static void listarTarefas(List<Tarefa> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada");
            return;
        }

        System.out.println("\n --- LISTA DE TAREFAS ---");
        for (int i = 0; i <lista.size(); i++) {
            Tarefa tarefa = lista.get(i);
            System.out.println(String.format("[%d %s]", i, tarefa.toString()));
        }
    }

    private static void removerTarefa() {

        listarTarefas(gerenciador.listarTodas());
        if (gerenciador.listarTodas().isEmpty())
            return;

        System.out.println("Digite o ÍNDICE da tarefa que deseja remover: ");

        if (scanner.hasNextInt()) {
            int indice = scanner.nextInt();
            scanner.nextLine();

            if (gerenciador.removerTarefa(indice)) {
                System.out.println("Tarefa removida com sucesso!");
            } else {
                System.out.println("Índice inválido. Nenhuma tarefa foi removida");
            }
            {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            } return;
        }
    }

    private static void marcarConcluida() {
        listarTarefas(gerenciador.listarTodas());
        if (gerenciador.listarTodas().isEmpty()) return;

        System.out.println("Digite o ÍNDICE da tarefa que deseja marcar como concluída");

        if (scanner.hasNextInt()) {
            int indice = scanner.nextInt();
            scanner.nextLine();

            if (gerenciador.marcarComoConcluida(indice)) {
                System.out.println("Tarefa marcada como concluída");

            } else {
                System.out.println("Índice inválido. Nenhuma tarefa foi marcada como conclúida");

            }  { 
                System.out.println("Entrada inválida; Por favor, digite um número");
            } return;
        }

    }

}
