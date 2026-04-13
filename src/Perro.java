public class Perro  extends Mascota implements ProcesoAtencion{

    private String raza;
    private double valorVacuna;

    public Perro() {
    }

    public Perro(String raza, double valorVacuna) {
        this.raza = raza;
        this.valorVacuna = valorVacuna;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public double getValorVacuna() {
        return valorVacuna;
    }

    public void setValorVacuna(double valorVacuna) {
        this.valorVacuna = valorVacuna;
    }

    @Override
    public double calcularCostoAtencion() {
        return valorVacuna + 5000;
    }

    @Override
    public void registrarIngreso() {
        System.out.println(" El perro"+ nombre+ "ingreso a la veterinaria" );

    }

    @Override
    public void registarSalida() {
        System.out.println("El perro"+ nombre+ "Ha salido de la veterinaria");

    }
}
