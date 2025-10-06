public class ClaseMath {
public static void main(String[] args) {
    
    //La clase Math agrega funciones matematicas

    //Math.abs() devuelve el valor absoluto de un numero del parametro
    System.out.println(Math.abs(-13));

    //Math.ceil() redonde el numero al mayor 10.00001 => 11 ... siempre que sea double o float
    System.out.println(Math.ceil(1.01));

    //Math.floor() los que hace es que pasa el valor entero de un decimal 10.9999 => 10
    System.out.println(Math.floor(10.9999));

    //Math.round lo que hace es que redondea al numero mas cercano
    System.out.println(Math.round(1.3));

    System.out.println("//--------------------------");

    //muy importante este metodo
    //Math.max();
    System.out.println(Math.max(15,18));
    //Math.min();
    System.out.println(Math.min(12,53));

    //metodo random
    double numeroRandom = Math.random();
    System.out.println(numeroRandom * 100); //para imprimir un numero aleatorio desde el 0 hasta el 100
    System.out.println((int)(numeroRandom*100));//lo muestra en entero  

}
}
