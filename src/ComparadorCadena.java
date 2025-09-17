
public class ComparadorCadena {
    private String cadenaTexo;

    public String compararCadenas(String cadena1, String cadena2) {
        int[] numeros;
        if (cadena1.equals(cadena2)) {
            return "Las cadenas son iguales.";
        } else {
            return "Las cadenas son diferentes.";
        }
    }

}
