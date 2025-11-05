package persona;

public class Cliente extends Persona {
    private float montoCompra;

    public Cliente(float montoCompra) {
        this.montoCompra = montoCompra;
    }

    public Cliente(String id, String nombre, float montoCompra) {
        super(id, nombre);
        this.montoCompra = montoCompra;
    }

    public float getMontoCompra() {
        return montoCompra;
    }

    public void setMontoCompra(float montoCompra) {
        this.montoCompra = montoCompra;
    }

}
