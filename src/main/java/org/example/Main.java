package org.example;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("restaurante tradicion antigua");
        System.out.println("*******************+*********");
        System.out.println("menu del día");

        String verde="\u001B[32m";
        System.out.println(verde+"1. entradas:🍡");
        System.out.println("***** empanaditas de iglesia -----> 18000");
        System.out.println("***** picada antioqueña, chorizos, morcilla, patacon -----> 33000");
        System.out.println("***** arepa de mote con quesito ----->15000");
        System.out.println("***** salchipapa paisa (papa criolla y capira, chicharrron, salchicha ranchera, queso -----> 35000");

        String purpura="\u001B[35m";
        System.out.println(purpura+"2. sobremesas:🍸🍹☕");
        System.out.println("***** aguapanela con limon -----> 6000");
        System.out.println("***** chocolate migao -----> 12500");
        System.out.println("***** shot tapa roja -----> 8000");
        System.out.println("***** shot tapa azul -----> 11000");
        System.out.println("***** shot tapa verde -----> 12000");
        System.out.println("***** coctel cucaracho -----> 38500");
        System.out.println("***** coctel blodymary -----> 40000");
        System.out.println("***** caverne savugnon -----> 850000");

        String azul="\u001B[34m";
        System.out.println(azul+"3. platos fuertes:🥘🍲");
        System.out.println("***** sancocho trifasico -----> 48000");
        System.out.println("***** bandeja paisa -----> 62000");
        System.out.println("***** mondongo de la abuela -----> 52000");
        System.out.println("***** sopa del obispo -----> 40000");
        System.out.println("***** sopa de la JUANFE -----> 42000");

        String rojo="\u001B[31m";
        System.out.println(rojo+"4. POSTRES:🍮🍨");
        System.out.println("***** arroz con leche -----> 19500");
        System.out.println("***** brevas con arequipe y queso -----> 20000");
        System.out.println("***** dulce de vitoria -----> 18000");

        //creando un ciclo para seleccionar el pedido
        Scanner leerTeclado = new Scanner(System.in);

        Integer opcionMenu = 0;
         while (opcionMenu != 5){
             System.out.println("digita una opcion");
             opcionMenu= leerTeclado.nextInt();
         }
          
    }
    }