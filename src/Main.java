import persona.Administrador;
import persona.Cliente;
import persona.ValidarNombreBase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean a = false;
        System.out.println("Hello World, Welcome");
        while (!a) {
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("----------Menú---------- \n 1. Ingresar Cliente \n 2. Ingresar administradores \n 3. salir \n-----------------------");
                String n = sc.nextLine();
                switch (n) {
                    case "1":
                        System.out.println("Ingrese el id, luego el nombre y luego el monto de la compra");
                        new Cliente(sc.nextLine(), sc.nextLine(), sc.nextLong());
                        break;
                    case "2":
                        System.out.println("Ingrese el id, luego el nombre del administrador");
                        new Administrador(sc.nextLine(), sc.nextLine());
                        break;
                    case "3":
                        System.out.println("Que te vaya bien bro");
                        a = true;
                        break;
                }
            } catch (ValidarNombreBase nombre) {
                System.out.println("Mala suerte mi perrito");
            }
        }
    }
}