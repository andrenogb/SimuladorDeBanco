import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String nome;
        int opcao;
        double saldo = 2500.00;
        double adicionarSaldo;
        double retirarSaldo;
        int voltarMenu;


        System.out.println("********** BEM VINDO AO BANCO VIRTUAL **********");
        System.out.println("Porfavor, digite seu nome para entrar no menu!");
        nome = leitor.nextLine();

        do {
            System.out.println("*************************************************");
            System.out.println("BANCO VIRTUAL");
            System.out.println("Nome: " + nome);
            System.out.println("Saldo: " + saldo);
            System.out.println("*************************************************");
            System.out.println();
            System.out.println("MENU");
            System.out.println("1 - Verificar Saldo.");
            System.out.println("2 - Adicionar Saldo");
            System.out.println("3 - Retirar Saldo.");
            System.out.println("4 - Sair");
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("********** Verificar Saldo **********\n");
                    System.out.println("Seu saldo atual é: " + saldo + "\n");
                    break;
                case 2:
                    System.out.println("********** Adicionar Saldo **********\n");
                    System.out.println("Saldo atual: " + saldo);
                    System.out.println("Quanto de saldo voce gostaria de adicionar?");
                    adicionarSaldo = leitor.nextDouble();
                    saldo += adicionarSaldo;
                    System.out.println("Seu saldo atual é: " + saldo + "\n");
                    break;
                case 3:
                    System.out.println("********** Retirar saldo **********\n");
                    System.out.println("Saldo atual: " + saldo);
                    System.out.println("Quando voce gostaria de retirar?");
                    retirarSaldo = leitor.nextDouble();
                    if (retirarSaldo > saldo) {
                        System.out.println("Saldo insuficiente para retirada!");
                    } else {
                        saldo -= retirarSaldo;
                    }
                    System.out.println("Seu saldo atual é: " + saldo + "\n");
                    break;
                case 4:
                    System.out.println("Obrigado por usar nosso banco, ate mais!!!");
                    System.exit(0);
                default:
                    System.out.println("Opcao invalida!!!");


            }
            System.out.println("Deseja voltar ao menu?");
            System.out.println("1 - Sim");
            System.out.println("2 - Nao");
            voltarMenu = leitor.nextInt();

            if (voltarMenu == 2) {
                System.out.println("Obrigado por usar nosso banco, ate mais!!!");
            }


        } while (voltarMenu == 1);

        leitor.close();
    }
}
