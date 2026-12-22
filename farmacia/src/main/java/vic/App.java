package vic;

import java.util.List;
import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.infraestructura.MedicinaRepositorio;
import vic.presentacion.MedicinaVentana;

public class App {

    public static void main(String[] args) {

        Configuracion config = ConfiguracionFactory.get();

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);

        List<Medicina> lista = repo.getAll();

        MedicinaVentana ventana = new MedicinaVentana(
            repo, "Farmacia Salud Total", 1050, 400
        );

        ventana.show(lista);
    }
}