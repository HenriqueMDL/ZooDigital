package br.edu.atitus.henrique_machado.zoo_digital.app;

import br.edu.atitus.henrique_machado.zoo_digital.animais.*;
import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    static void main(String[] args) {

        if (args.length > 0) {

            System.out.println(
                    "Argumentos recebidos: "
                            + args.length
            );
        }

        Scanner scanner = new Scanner(System.in);

        // Lista persistente durante execução
        List<Animal> animais = new ArrayList<>();

        boolean executando = true;

        while (executando) {

            System.out.println(
                    "\n===== ZOO DIGITAL v"
                            + Animal.VERSAO_APP
                            + " ====="
            );

            System.out.println("1 - Cadastrar Animal.");
            System.out.println("2 - Listar Todos Animais.");
            System.out.println("3 - Listar Corredores.");
            System.out.println("4 - Listar Nadadores.");
            System.out.println("5 - Listar Voadores.");
            System.out.println("6 - Listar Predadores.");
            System.out.println("7 - Exibir Total de Animais.");
            System.out.println("0 - Sair.");

            System.out.print("Escolha: ");

            try {

                int opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {

                    case 1:
                        cadastrarAnimal(animais, scanner);
                        break;

                    case 2:
                        listarTodos(animais);
                        break;

                    case 3:
                        listarCorredores(animais);
                        break;

                    case 4:
                        listarNadadores(animais);
                        break;

                    case 5:
                        listarVoadores(animais);
                        break;

                    case 6:
                        listarPredadores(animais);
                        break;

                    case 7:
                        System.out.println(
                                "Total de animais: "
                                        + Animal.getContador()
                        );
                        break;

                    case 0:
                        executando = false;
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (Exception e) {

                System.out.println("Entrada inválida.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void cadastrarAnimal(
            List<Animal> animais,
            Scanner scanner) {

        System.out.println("\n=== CADASTRO DE ANIMAL ===");

        System.out.println("01 - Cachorro.");
        System.out.println("02 - Gato.");
        System.out.println("03 - Golfinho.");
        System.out.println("04 - Macaco.");
        System.out.println("05 - Ornitorrinco.");
        System.out.println("06 - Pato.");
        System.out.println("07 - Pinguim.");
        System.out.println("08 - Papagaio.");
        System.out.println("09 - Casuar.");
        System.out.println("10 - Peixe-Morcego.");
        System.out.println("11 - Traira.");
        System.out.println("12 - Arraia.");
        System.out.println("13 - Tubarao.");
        System.out.println("14 - Cobra.");
        System.out.println("15 - Crocodilo.");
        System.out.println("16 - Jacare.");
        System.out.println("17 - Tartaruga.");

        System.out.print("Escolha o animal: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        Animal animal = null; // upcasting

        switch (tipo) {

            case 1 :
                animal = new Cachorro(nome, idade);
                break;

            case 2:
                animal = new Gato(nome, idade);
                break;

            case 3:
                animal = new Golfinho(nome, idade);
                break;

            case 4:
                animal = new Macaco(nome, idade);
                break;

            case 5:
                animal = new Ornitorrinco(nome, idade);
                break;

            case 6:
                animal = new Pato(nome, idade);
                break;

            case 7:
                animal = new Pinguim(nome, idade);
                break;

            case 8:
                animal = new Papagaio(nome, idade);
                break;

            case 9:
                animal = new Casuar(nome, idade);
                break;

            case 10:
                animal = new PeixeMorcego(nome, idade);
                break;

            case 11:
                animal = new Traira(nome, idade);
                break;

            case 12:
                animal = new Arraia(nome, idade);
                break;

            case 13:
                animal = new Tubarao(nome, idade);
                break;

            case 14:
                animal = new Cobra(nome, idade);
                break;

            case 15:
                animal = new Crocodilo(nome, idade);
                break;

            case 16:
                animal = new Jacare(nome, idade);
                break;

            case 17:
                animal = new Tartaruga(nome, idade);
                break;

            default:
                System.out.println("Animal inválido.");
        }

        if (animal != null) {

            animais.add(animal);

            System.out.println(
                    animal.getNome()
                            + " foi cadastrado com sucesso!"
            );
        }
    }

    private static void listarTodos(
            List<Animal> animais) {

        if (animais.isEmpty()) {

            System.out.println(
                    "Nenhum animal cadastrado."
            );

            return;
        }

        for (Animal animal : animais) {

            System.out.println("\n----------------");

            System.out.println(
                    "Nome: "
                            + animal.getNome()
            );

            System.out.println(
                    "Idade: "
                            + animal.getIdade()
            );

            System.out.println(
                    "Espécie: "
                            + animal.getEspecie()
            );

// Informações específicas por grupo
            if (animal instanceof Mamifero mamifero) {

                System.out.println(
                        "Tem pelos: "
                                + mamifero.getTemPelos()
                );

                mamifero.amamentar();
            }

            if (animal instanceof Ave ave) {

                System.out.println(
                        "Cor das penas: "
                                + ave.getCorPenas()
                );
            }

            if (animal instanceof Peixe peixe) {

                System.out.println(
                        "Tipo de água: "
                                + peixe.getTipoAgua()
                );
            }

            if (animal instanceof Reptil reptil) {

                System.out.println(
                        "Possui escamas: "
                                + reptil.getPossuiEscamas()
                );
            }

            animal.emitirSom();
            animal.comer();
        }
    }

    private static void listarCorredores(
            List<Animal> animais) {

        for (Animal animal : animais) {

            if (animal instanceof Corrida corredor) {

                System.out.println(
                        "\n" + animal.getNome()
                );

                corredor.correr();
            }
        }
    }

    private static void listarNadadores(
            List<Animal> animais) {

        for (Animal animal : animais) {

            if (animal instanceof Nado nadador) {

                System.out.println(
                        "\n" + animal.getNome()
                );

                nadador.nadar();
            }
        }
    }

    private static void listarVoadores(
            List<Animal> animais) {

        for (Animal animal : animais) {

            if (animal instanceof Voo voador) {

                System.out.println(
                        "\n" + animal.getNome()
                );

                voador.voar();
            }
        }
    }

    private static void listarPredadores(
            List<Animal> animais) {

        for (Animal animal : animais) {

            if (animal instanceof Predacao predador) {

                System.out.println(
                        "\n" + animal.getNome()
                );

                predador.cacar();
            }
        }
    }
}