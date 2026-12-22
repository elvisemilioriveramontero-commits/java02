package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.presentacion.MedicinaSalida;
import vic.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {

    public static MedicinaSalida get(Configuracion config) {

        switch (config.getTipoSalida()) {

            case "Ventana" -> {
                return new MedicinaVentana();
            }

            default -> {
                throw new RuntimeException(
                    "El tipo de salida no está contemplado"
                );
            }
        }
    }
}
