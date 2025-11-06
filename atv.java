import java.util.Scanner;
import java.util.Stack;

public class atv {
    public static boolean verificaExpressao(String expressao) {
        Stack<Character> pilha = new Stack<>();
        
        for (int i = 0; i < expressao.length(); i++) {
            char caractere = expressao.charAt(i);
            

            if (caractere == '(' || caractere == '[' || caractere == '{') {
                pilha.push(caractere);
            }
            

            else if (caractere == ')' || caractere == ']' || caractere == '}') {

                if (pilha.isEmpty()) {
                    return false;
                }
                

                char topo = pilha.pop();
                if (!((caractere == ')' && topo == '(') || 
                     (caractere == ']' && topo == '[') || 
                     (caractere == '}' && topo == '{'))) {
                    return false;
                }
            }
        }
                return pilha.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite uma expressão matemática para verificar:");
        String expressao = scanner.nextLine();
        
        if (verificaExpressao(expressao)) {
            System.out.println("Expressão correta! Os parênteses, colchetes e chaves estão balanceados.");
        } else {
            System.out.println("Expressão incorreta! Os parênteses, colchetes ou chaves não estão balanceados.");
        }
        
        scanner.close();
    }
}
