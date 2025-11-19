package infra;

import dominio.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepo {

    void guardar(Producto p) throws Exception;
    List<Producto> listar() throws Exception;
    Optional<Producto> buscarPorSku(String sku) throws Exception;
    void actualizarStock(String sku, int nuevoStock) throws Exception;
}
