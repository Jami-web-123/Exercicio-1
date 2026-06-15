import java.util.Scanner;

public class GerenciadorDespesas {
    public static void main(String[] args) {
        
        
        Scanner ler = new Scanner(System.in);

        double saldo = 0.0;
        int opcao = 0;
        String descricaoGasto = "";

        System.out.println("--- MEU GERENCIADOR FINANCEIRO ---");
        System.out.print("Digite seu saldo inicial: R$ ");
        saldo = ler.nextDouble();

        while (opcao != 3) {
            
            System.out.println("\n[1] Adicionar Gasto");
            System.out.println("[2] Ver Saldo");
            System.out.println("[3] Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = ler.nextInt();

          
            if (opcao == 1) {
              
                ler.nextLine(); 
                
                System.out.print("Digite o que voce comprou: ");
                descricaoGasto = ler.nextLine();
                
                System.out.print("Digite o valor desse gasto: R$ ");
                double valorGasto = ler.nextDouble();
                
               
                saldo = saldo - valorGasto;
                
                System.out.println("Gasto adicionado com sucesso!");
                
            } else if (opcao == 2) {
               
                System.out.println("Seu saldo atual e: R$ " + saldo);
                
            } else if (opcao == 3) {
                System.out.println("Saindo do programa... Ate mais!");
                
            } else {
                System.out.println("Opcao invalida! Tente de novo.");
            }

        } 

    
    }
}
