
package exemploif;

import java.util.Scanner;

/**
 *
 * @author luan_
 */
public class ExemploIf {

    
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner entrada = new Scanner(System.in);
        
    System.out.print("Digite o numero: ");
    int num = entrada.nextInt();
        
    if (num>=10){
        System.out.println("O numero e maior ou igual a 10");
    } else if (num >=5) {
        System.out.println("O numero e maior ou igual a 5");
    }else if (num >=2){
        System.out.println("O numero e maior ou igual a 2");
    }else {
        System.out.println("O numero e menor que 2");
    }
    entrada.close();
    }     
}
