import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        apresentarProjeto();

        Bicho pet = criarPet();
        mostrarObjetivo();
        iniciarJogo(pet);

        entrada.close();
    }

    private static void apresentarProjeto() {
        System.out.println("=== BICHINHO VIRTUAL ===");
        System.out.println("Projeto: 4 pilares da Orientação a Objetos");
        System.out.println("- Encapsulamento: atributos privados na classe Bicho");
        System.out.println("- Herança: Cachorro e Gato herdam de Bicho");
        System.out.println("- Abstração: Bicho possui métodos abstratos");
        System.out.println("- Polimorfismo: cada animal possui seu próprio comportamento\n");
    }

    private static Bicho criarPet() {
        System.out.println("Escolha seu pet:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");

        int tipoPet = lerOpcao(1, 2);

        System.out.print("Digite o nome do seu pet: ");
        String nome = entrada.nextLine();

        Bicho pet = tipoPet == 1 ? new Cachorro(nome) : new Gato(nome);
        System.out.println("\n" + pet.getNome() + " (" + pet.getClass().getSimpleName() + ") nasceu! Cuide bem dele!\n");

        return pet;
    }

    private static void mostrarObjetivo() {
        System.out.println("=== OBJETIVO ===");
        System.out.println("Faça seu pet chegar à idade 50 sem deixar os atributos chegarem aos limites.");
        System.out.println("- Fome: não deixe chegar a 100");
        System.out.println("- Felicidade: não deixe chegar a 0");
        System.out.println("- Cansaço: não deixe chegar a 100");
        System.out.println("- Banheiro: não deixe chegar a 100");
        System.out.println("- Sujeira: não deixe chegar a 100\n");
    }

    private static void iniciarJogo(Bicho pet) {
        while (true) {
            mostrarMenu(pet);
            int escolha = lerOpcao(1, 8);

            if (escolha == 8) {
                System.out.println("Encerrando o jogo. Até mais!");
                return;
            }

            executarAcao(escolha, pet);

            if (escolha != 3) {
                pet.passarTempo();
            }

            if (pet.verificarDerrota()) {
                System.out.println("\nGame over! " + pet.getNome() + " não resistiu.");
                return;
            }

            if (pet.getIdade() >= 50) {
                System.out.println("\nParabéns! " + pet.getNome() + " chegou à idade 50!");
                System.out.println("Você venceu!");
                return;
            }
        }
    }

    private static void mostrarMenu(Bicho pet) {
        System.out.println("=== O que " + pet.getNome() + " vai fazer? ===");
        System.out.println("1 - Alimentar");
        System.out.println("2 - Brincar");
        System.out.println("3 - Verificar status");
        System.out.println("4 - Habilidade especial");
        System.out.println("5 - Descansar");
        System.out.println("6 - Ir ao banheiro");
        System.out.println("7 - Limpar");
        System.out.println("8 - Sair");
    }

    private static void executarAcao(int escolha, Bicho pet) {
        switch (escolha) {
            case 1:
                pet.alimentar();
                break;
            case 2:
                pet.brincar();
                break;
            case 3:
                pet.verificarStatus();
                break;
            case 4:
                pet.habilidadeEspecial();
                break;
            case 5:
                System.out.print("Por quantas horas " + pet.getNome() + " vai descansar? ");
                int horas = lerInteiroPositivo();
                pet.descansar(horas);
                break;
            case 6:
                pet.irAoBanheiro();
                break;
            case 7:
                pet.limpar();
                break;
            default:
                System.out.println("Escolha inválida.");
        }
    }

    private static int lerOpcao(int minimo, int maximo) {
        while (true) {
            System.out.print("Opção: ");

            if (entrada.hasNextInt()) {
                int opcao = entrada.nextInt();
                entrada.nextLine();

                if (opcao >= minimo && opcao <= maximo) {
                    return opcao;
                }
            } else {
                entrada.nextLine();
            }

            System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static int lerInteiroPositivo() {
        while (true) {
            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();

                if (numero > 0) {
                    return numero;
                }
            } else {
                entrada.nextLine();
            }

            System.out.print("Digite um número positivo: ");
        }
    }
}
