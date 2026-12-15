package vic;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.presentacion.MedicinaHTML;
import vic.infraestructura.MedicinaRepositorio;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.aplicacion.ConfiguracionFactory;

import java.util.List;
import java.util.ArrayList;

public class App{
    public static void main(String[] args){

        Configuracion config = ConfiguracionFactory.get();

        String tipoArchivo = config.getTipoArchivo();
        String nombreArchivo = config.getNombreArchivo();

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(tipoArchivo, nombreArchivo);
        List<Medicina> lista = repo.getAll();

        MedicinaHTML html = new MedicinaHTML();
        html.show(lista);
    }
}