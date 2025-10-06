public class ConversionTipoDato {
    public static void main(String[] args) {
        
        //Vamos a ver como pasar variables a diferentes tipos de dato
        byte a = 1;
        double b = 15.0;
        double c = a + b;
        System.out.println(c);
        //java siempre escogera el tipo de dato que espacio ocupe para la nueva variable

        // Convercion Explicita

        int x = 15;
        double y = 15.16;
        int z = (int) (x + y);
        System.out.println(z);
        //esto obliga a java a tener ese tipo de dato


        //para pasar un string a un tipo de dato deseado se usa la Clase del vaor deseado
        //en este caso al clase Double hace la conversion de J a este

        String j ="1.8";
        int k = 5;
        double l = Double.parseDouble(j) + k;
        System.out.println(l);
        //la clase de Double, Integer, Float etc... tienen el mismo metodo .parce(y el nombre de la clase)


    }
}
