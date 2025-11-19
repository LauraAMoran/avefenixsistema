package infra;

import dominio.Venta;
import java.util.List;

public interface VentaRepo {

    void guardar(Venta v) throws Exception;
    List<Venta> listar() throws Exception;
}
