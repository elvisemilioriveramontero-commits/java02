package vic.infraestructura;

import vic.dominio.Medicina;
import java.util.List;

public interface MedicinaRepositorio {

    List<Medicina> getAll();

    default boolean grabar(Medicina medicina) {
        throw new UnsupportedOperationException(
            "Este repositorio no permite grabar medicinas"
        );
    }
}