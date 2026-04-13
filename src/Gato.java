public class Gato  extends Mascota implements  ProcesoAtencion{

    private String color;
    private String tamaño;

    public Gato() {
    }

    public Gato(String color, String tamaño) {
        this.color = color;
        this.tamaño = tamaño;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    @Override
    public double calcularCostoAtencion() {
        return 4500;
    }

    @Override
    public void registrarIngreso() {
        System.out.println(" El gato"+ nombre+" ingreso a la veterinaria");

    }

    @Override
    public void registarSalida() {
        System.out.println(" El gato"+ nombre+" ha salido de la veterinaria");


    }
}
