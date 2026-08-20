package conducta;

import java.util.List;

/**
 * Interfaz con las operaciones disponibles sobre las cuentas.
 */
public interface IServiceCuenta {

    List<Cuenta> listarCuentas();

    Cuenta obtenerDatosCuenta(String numeroCuenta);

    void crearCuenta(Cuenta cuenta);
}
