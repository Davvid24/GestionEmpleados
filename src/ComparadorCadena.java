
public class ComparadorCadena {


    public int compararCadenas(String cadena1, String cadena2) {
        String c1 = cadena1;
        String c2 = cadena2;

        int resultado = 0;

        int numeros1 = Integer.parseInt(cadena1.substring(0, 8));

        int numeros2 = Integer.parseInt(cadena2.substring(0, 8));

        if (numeros1 > numeros2) {
            resultado = 1;

        } else if (numeros1 < numeros2) {
            resultado = 2;
        } else {
            int compareLetras = c1.substring(8, 9).compareTo(c2.substring(8, 9));
            if (compareLetras > 0) {
                resultado = 1;
            } else if (compareLetras < 0) {
                resultado = 2;
            } else {
                resultado = 3;
            }
        }
        return resultado;

    }
}






