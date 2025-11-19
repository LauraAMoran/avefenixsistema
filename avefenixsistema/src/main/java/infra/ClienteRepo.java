package infra;

import dominio.Cliente;
import java.util.List;

public interface ClienteRepo {

    void guardar(Cliente c) throws Exception;
    List<Cliente> listar() throws Exception;
    void actualizar(Cliente c);
}
