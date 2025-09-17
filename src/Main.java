/*
Investigando por internet la manera de poder realizar comprobaciones en java, vi que habia una manera de comparar datos con funciones lambda
No sabia correctamente utilzar los comparadores de java, asi que incluyo esa manera de realizarlo pero comentada, ya que
necesité información de esta web.
https://www.arquitecturajava.com/java-comparator-interface-y-lambdas/
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();

        Empleado empleado1 = new Empleado("12345678b", "Carlos", "Lopez", 8888,  35000.75);

        Empleado empleado2 = new Empleado("12345678a", "Maria", "Gomez", 8889, 28500.20);

        Scanner sc = new Scanner(System.in);
        empleados.add(empleado1);
        empleados.add(empleado2);


    int opcion = -1;


    while (opcion != 0) {
        //System.out.println(empleado1 + "\n" + empleado2);

        System.out.println("Buenas! Introduce una opción para ordenar esta lista de 2 empleados:\n" +
                "ORDENADOS POR DNI: 1 \n" +
                "ORDENADOS POR SALARIO: 2 \n" +
                "ORDENADOS POR NOMBRE: 3 \n" +
                "ORDENADOS POR APELLIDO: 4 \n" +
                "ORDENADOS POR TELÉFONO: 5 \n" +
                "SALIR: 0");

        opcion = sc.nextInt();

        switch (opcion){
            case 1:
               opcionDNI(empleados);;

                break;
            case 2:
            compararNumeros(empleados, 1);
                break;

            case 3:
                compararStrings(empleados, 1 );
                break;
            case 4:
                compararStrings(empleados, 2 );
                break;

            case 5:
                compararNumeros(empleados, 2);
                break;

            case 0:
                System.exit(0);
                break;




        }



    }
/*

        Empleado empleado4 = new Empleado("12345678a", "Juan", "Perez", 655555555f, 30000.50);



        empleados.sort((e1, e2) ->{
            String dni1 = e1.getDni().toUpperCase();
            String dni2 = e2.getDni().toUpperCase();

            int num1 = Integer.parseInt(dni1.substring(0,8));
            int num2 = Integer.parseInt(dni2.substring(0,8));

            if (num1 != num2){
                return Integer.compare(num1, num2);
            }
            return Character.compare(dni1.charAt(8), dni2.charAt(8));

        });

        System.out.println(empleados);
*/

        }
    public static void opcionDNI(List<Empleado> empleados) {
        ComparadorCadena com = new ComparadorCadena();
        int resultadoComparacion = com.compararCadenas(empleados.get(0).getDni(), empleados.get(1).getDni());
        System.out.println("El resultado es : " + resultadoComparacion);
        ArrayList<Empleado> ordenadosPorDNI = new ArrayList<>();
        switch (resultadoComparacion) {
            case 1:
                ordenadosPorDNI.add(empleados.get(1));
                ordenadosPorDNI.add(empleados.get(0));
                break;
            case 2, 3:
                ordenadosPorDNI.add(empleados.get(0));
                ordenadosPorDNI.add(empleados.get(1));
                break;
        }


    for ( Empleado i : ordenadosPorDNI){
            System.out.println(i);
    }

    }
    public static void compararNumeros(List<Empleado> empleados, int tipoFloat ) {
        ArrayList<Empleado> ordenadoPorFloat = new ArrayList<>();

        if (tipoFloat == 1){
            //ordenar por salario
            if (empleados.get(0).getSalario() > empleados.get(1).getSalario() ){
                ordenadoPorFloat.add(empleados.get(0));
                ordenadoPorFloat.add(empleados.get(1));

            }else {
                ordenadoPorFloat.add(empleados.get(1));
                ordenadoPorFloat.add(empleados.get(0));
            }



        } else{

            if (empleados.get(0).getTelefono() > empleados.get(1).getTelefono() ){
                ordenadoPorFloat.add(empleados.get(0));
                ordenadoPorFloat.add(empleados.get(1));

            }else {
                ordenadoPorFloat.add(empleados.get(1));
                ordenadoPorFloat.add(empleados.get(0));
            }
        }

        for (Empleado i : ordenadoPorFloat){
            System.out.println(i);
        }


        ordenadoPorFloat.clear();


    }
    public static void compararStrings(List<Empleado> empleados, int tipoString) {

        ArrayList<Empleado> ordenadosPorString = new ArrayList<>();

        if (tipoString == 1){
            //comparar nombre
            int resultadoNombre = empleados.get(0).getNombre().compareTo(empleados.get(1).getNombre());
            if (resultadoNombre <= 0){
                ordenadosPorString.add(empleados.get(0));
                ordenadosPorString.add(empleados.get(1));
            } else{
                ordenadosPorString.add(empleados.get(1));
                ordenadosPorString.add(empleados.get(0));
            }

        } else {
            int resultadoApellido = empleados.get(0).getApellido().compareTo(empleados.get(1).getApellido());

            //comparar apellido
            if (resultadoApellido <= 0){
                ordenadosPorString.add(empleados.get(0));
                ordenadosPorString.add(empleados.get(1));
            } else{
                ordenadosPorString.add(empleados.get(1));
                ordenadosPorString.add(empleados.get(0));
            }

        }

    for (Empleado i : ordenadosPorString){
        System.out.println(i);
    }

    ordenadosPorString.clear();
    }






}
