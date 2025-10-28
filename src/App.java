import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcao, qntPessoas;

        Mesa mesa = new Mesa(0, 0);
      do {
          System.out.println(
                "-------- MENU --------\n"
                + "1. Criar novo pedido\n"
                + "2. Adicionar pessoa(s) a mesa\n"
                + "3. Adicionar comida\n"
                + "4. Adicionar refrigerante\n"
                + "5. Adicionar sobremesa\n"
                + "6. Adicionar cerveja\n"
                + "7. Fechamento de conta\n"
                + "8. Emitir nota fiscal\n"
                + "9. Mostrar quantidade de pessoas na mesa"
                + "0. Sair"
          );  
          opcao = sc.nextInt();
          sc.nextLine();
          switch (opcao) {
            case 1:
                mesa = adicionarPedido();
                break;
            case 2:
            System.out.println("Quantas pessoas deseja adicionar? ");
                qntPessoas = sc.nextInt();
                mesa.adicionarPessoas(qntPessoas);
                break;
            case 3:
                mesa.adicionarComida(null);
                break;
            case 4:
                mesa.adicionarRefrigerante(null);
                break;
            case 5:
                mesa.adicionarSobremesa(null);
                break;
            case 6: 
                mesa.adicionarCerveja(null);
                break;
            case 7:
                mesa.fecharConta();
                break;
            case 8:
                mesa.emitirNota();
                break;
            case 9:
                mesa.mostrarPessoas(0);
            default:
                System.out.println("bye, bye...");
                break;
          }
      } while (opcao != 0);

    }

    public static Mesa adicionarPedido(){
        Scanner sc = new Scanner(System.in);
        int numeroMesa, quantidadePessoas;

        System.out.println("Qual o número da mesa?");
        numeroMesa = sc.nextInt();

        System.out.println("Quantas pessoas tem na mesa?");
        quantidadePessoas = sc.nextInt();
        sc.nextLine();
        Mesa mesa1 = new Mesa(numeroMesa, quantidadePessoas);

        return mesa1;
    }
    
}
