public class ManejoVariables{
    public static void main(String[] args) {
        //crear una constante
        final String contrasena = "12313212";
        System.out.println(contrasena);   


        //buen uso de byte
        byte edad = 18;
        System.out.println(edad);   
        
        boolean activoSi = true; //para guardar booleanos 
        System.out.println(activoSi);

        char curso = 'A';//Uso del char, para guardar 1 caracter
        System.out.println(curso);
        

        String texto = "Hola Mundo!";  //Creacion de un String Literal y el cual vamos a trabajr en este espacio

        int caracteres = texto.length();
        System.out.println(caracteres); //Muentra la cantidad de caracteres del texto


        //reemplazamos el primer parametro por el segundo
        String textoNuevo = texto.replace("Hola", "Chao");
        System.out.println(textoNuevo);

        //Este devuelve un Booleando, si el texto termina en el parametro
        System.out.println(texto.endsWith("Mundo!"));

        //Este lo mismo pero con el inicio del texto
        System.out.println(texto.startsWith("Hola"));

        //Este verifica si lo del parametro, esta dentro del texto
        System.out.println(texto.contains("ola"));

        //Este muestra el indice donde esta el char o el string, pasado por parametro
        System.out.println(texto.indexOf("H"));//Devuelve el 0
        System.out.println(texto.indexOf("o"));//Devuelve el 1

        //Pasar todo el texto a MAYUSCULAS
        System.out.println(texto.toUpperCase());
        //Pasar todo el texto a minusculas
        System.out.println(texto.toLowerCase());

        //Para quitar los espacios del inicio o del final
        
        String nombreUsuario = "   Camilo Gallego  ";
        System.out.println(nombreUsuario.trim());
        /*
         * sdsd
         * sdsd
         * sdsd
         */
    }
}
    