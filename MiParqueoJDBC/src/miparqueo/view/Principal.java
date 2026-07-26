package miparqueo.view;

import miparqueo.controller.VehiculoController;
import miparqueo.model.Vehiculo;

public class Principal {
    public static void main(String[] args) {
        VehiculoController controller = new VehiculoController();

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("ABC123");
        vehiculo.setMarca("Toyota");
        vehiculo.setModelo("Corolla");

        boolean guardado = controller.guardar(vehiculo);
        System.out.println(guardado ? "Vehículo guardado" : "No se pudo guardar el vehículo");
    }
}
