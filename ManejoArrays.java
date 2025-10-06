import java.util.Arrays;

public class ManejoArrays {
    public static void main(String[] args) {
        
        int[] numeros = new int[5];
        //este es uno con 5 espacios de longuitud
        //int[] numeros = {0,1,2,3,4}
        System.out.println(numeros);
        //va a imprimir esto [I@372f7a8d
        //Por que, pasa que necesitamos usar una clase para imprimir el contenido de un array
        // import java.util.Arrays;
        // Esta importacion, se usa de esta forma
        System.out.println(Arrays.toString(numeros));

        //llenar espacios de un array
        numeros[0] = 1;
        numeros[4] = 4;
        System.out.println(Arrays.toString(numeros));
        

        //Ordenar un array, de menor a mayor
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));
        // esto imprime [0, 0, 0, 1, 4]


        System.out.println("------------------------------------");


        //Matrices
        int[][] matriz = new int[2][2];
        System.out.println(Arrays.deepToString(matriz));
        
    }
}
