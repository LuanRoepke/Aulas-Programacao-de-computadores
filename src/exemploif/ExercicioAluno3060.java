
package exemploif;

import java.util.Scanner;

/**
 *
 * @author luan_
 * Exercício para entender a condição if, else if e else.
 */
public class ExercicioAluno3060 {

    
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner entrada = new Scanner(System.in);
        
    System.out.print("Inserir a nota do aluno: ");
    int num = entrada.nextInt();
        
    if (num>=30 && num<=60){
        System.out.println("O aluno devera fazer a sub");
    } else if (num>60){
        System.out.println("O aluno esta aprovado! Parabens! ");
    } else {
        System.out.println("O aluno esta automaticamente reprovado");
    }
    entrada.close();
    }     
}
