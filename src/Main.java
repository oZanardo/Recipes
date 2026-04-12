import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //variaveis
        Scanner input = new Scanner(System.in);
        int temp;

        /*Após o menu inicial, iniciar um switch case para a escolha, fazer os métodos para cada ação e
        depois que terminar uma das opções voltar para o menu, se foi feito o calculo de custo salvar e caso escolha a
        outra opção dar a opção de usar os mesmos ingredientes*/

        //menu
        System.out.print("Bem vindo a calculadora de custo de ingredientes e tabela nutricional\n" +
                "Selecione uma opção para começar o programa :\n" +
                "1.fazer o calculo de custo de uma receita\n" +
                "2.fazer o calculo da tabela nutricional de uma receita\n" +
                "3.sair\n");
        temp = input.nextInt();
//temp=1;

        switch (temp){
            case 1:
                float price;
                int quantity, totalQuantity;
                String name;
                List<Ingrediente> receita = new ArrayList<>();
                System.out.println("----------------------------------------------Quando terminar a receita coloque o nome do produto igual a zero--------------------------------------------------------");

                do {
                System.out.println("Informe o nome do produto");
                name = input.next();
                if (name.charAt(0) != '0'){
                System.out.print("Informe o preço pago no pacote");
                price = input.nextFloat();
                System.out.println("Informe o tamanho do pacote que é vendido (em ml ou gramas)");
                totalQuantity = input.nextInt();
                System.out.println("Informe a quantidade usada na receita");
                quantity = input.nextInt();
                receita.add(new Ingrediente(name,price,totalQuantity,quantity));
                }
                }while(name.charAt(0) != '0');

                for(int i = 0;i < receita.size(); i++ ){
                    System.out.println(receita.get(i).getName()+receita.get(i).getValue());
                }

                System.out.println();
                break;
        }

    }
}