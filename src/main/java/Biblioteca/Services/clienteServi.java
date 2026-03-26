package Biblioteca.Services;

import org.springframework.stereotype.Service;
import Biblioteca.Model.cliente;
import Biblioteca.Repository.clienteRegis;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class clienteServi {
    @Autowired
    private clienteRegis clienteRegis;

    public List<cliente> obtenerClientes() {
        return clienteRegis.obtenerClientes();
    }

    public cliente guardar(cliente nuevoCliente) {
        return clienteRegis.guardar(nuevoCliente);
    }

    public cliente actualizar(cliente nuevoCliente) {
        return clienteRegis.actualizar(nuevoCliente);
    }
    public String eliminar(int id) {
        clienteRegis.eliminar(id);
        return "Cliente eliminado";
    }

}
