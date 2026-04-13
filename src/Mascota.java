public  abstract class   Mascota {

    protected String codigo;
    protected String  nombre;
    protected int edad;
    protected double peso;


    public void  mostrarDatos(){
        System.out.println("Codigo" + codigo);
        System.out.println("Nombre" + nombre);
        System.out.println("Edad" + edad);
        System.out.println("Peso" + peso);
    }

    public abstract double calcularCostoAtencion();
}

