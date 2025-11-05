package persona;

public class ValidarNombreBase extends RuntimeException {
    public ValidarNombreBase(String nombre) {
        if (nombre.equals("Brayan") || nombre.equals("Bryan")) {
            System.out.println("No se le puede vender");
        }
        if (nombre.equals("Daniela") || nombre.equals("Valeria") || nombre.equals("Valentina") || nombre.equals("Isaac")) {
            System.out.println("No puede ser administrador");
        }
    }
}
