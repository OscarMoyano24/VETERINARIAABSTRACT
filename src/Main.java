import java.util.ArrayList;
import java.util.List;

public class Main {

    public static  void main(String[]args){

        List<Mascota> lstMascotas = new ArrayList<>();

        Mascota p1 = new Perro();
        Mascota g1 = new Gato();

        lstMascotas.add(p1);
        lstMascotas.add(g1);

        System.out.println(g1.calcularCostoAtencion());
        System.out.println(p1.calcularCostoAtencion());



    }
}