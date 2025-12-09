public class Indices_De_Cadenas {
    public static void main(String []args){
        var cadena="BUENOS DIAS BROTHERS";
        

        // recuperacion de la cadena
        var PrimerCaracter = cadena.charAt(0); // debe recuperar el primer caracter
        System.out.println("El primer caracter es= " + PrimerCaracter);
        // recuperamos el ultimo caracter 
        var UltimoCaracter = cadena.charAt(15);
         System.out.println("El ultimo caracter es: "+ UltimoCaracter);
         
         //Aqui recuperamos el caracter T de la cadena

         var caracterT = cadena.charAt(19);
         System.out.println("aqui se imprime el siguien caracter: "+ caracterT);
        

    }

}
