import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Tarefa> tarefas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> adicionarTarefa();
                case 2 -> listarTarefa();
                case 3 -> removerTarefa();
                case 4 -> concluirTarefa();
                case 5 -> editarTarefa();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
        static void mostrarMenu() {
            System.out.println("""
                        ------Lista de Tarefas------
                        Escolha uma opção:
                        1- Adicionar tarefa
                        2- Listar tarefas
                        3- Remover tarefa
                        4- Concluir tarefa
                        5- Editar tarefa
                        0- Sair
                        """);
        }

        static void adicionarTarefa() {
            System.out.println("Digite a descrição da tarefa: ");
            String descricao = scanner.nextLine();
            tarefas.add(new Tarefa(descricao));
            System.out.println("Tarefa adicionada com sucesso!");
        }

        static void listarTarefa() {
            if (tarefas.isEmpty()) {
                System.out.println("nenhuma tarefa adicionada.");
            } else {
                System.out.println("\n----- Suas Tarefas -----");
                for (int i = 0; i < tarefas.size(); i++) {
                    System.out.println((i + 1) + " - " + tarefas.get(i));
                    }
                }

        }
        static void removerTarefa() {
        listarTarefa();
        if (tarefas.isEmpty()) return;
            System.out.println("Digite o número da tarefa que deseja remover: ");
            int indice = scanner.nextInt();
            scanner.nextLine();
            indice = indice - 1;

            if (indice >= 0 && indice < tarefas.size()) {
                tarefas.remove(indice);
                System.out.println("Tarefa removida com sucesso!");
            } else{
                System.out.println("Número inválido.");
            }
        }

        static void concluirTarefa() {
        listarTarefa();
if (tarefas.isEmpty()) return;
            System.out.println("Digite o número da tarefa para concluì-la: ");
        int indice = scanner.nextInt();
        scanner.nextLine();
            indice = indice - 1;

        if (indice >= 0 && indice < tarefas.size()) {
            tarefas.get(indice).concluir();
            System.out.println("Tarefa concluída!");
        } else {
            System.out.println("Número inválido.");
            }
        }
        static void editarTarefa() {
        listarTarefa();
        if (tarefas.isEmpty()) return;

            System.out.println("Digite o número  da tarefa para editar: ");
            int indice = scanner.nextInt();
            scanner.nextLine();
            indice = indice - 1;

            if (indice >= 0 && indice < tarefas.size()) {
                System.out.println("Digite a nova descrição: ");
                String novaDescricao = scanner.nextLine();
                tarefas.get(indice).setDescricao(novaDescricao);
                System.out.println("Tarefa editada com sucesso!");
            } else {
                System.out.println("Número inválido.");
            }

        }

    }
