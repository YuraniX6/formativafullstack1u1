package Biblioteca.Repository;

import org.springframework.stereotype.Repository;
import Biblioteca.Model.cliente;
import java.util.ArrayList;
import java.util.List;

@Repository
public class clienteRegis {

    private List<cliente> clientes = new ArrayList<>();

    //mostrar clientes
    public List<cliente> obtenerClientes() {
        return clientes;
    }

    //guardar cliente
    public cliente guardar(cliente nuevoCliente) {
        clientes.add(nuevoCliente);
        return nuevoCliente;
    }
    

    //actualizar datos del cliente
    public cliente actualizar(cliente nuevoCliente) {

        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                id = nuevoCliente.getId();
                idPosicion = i;
            }
        }
        cliente cliente1 = new cliente();
        cliente1.setId(id);
        cliente1.setNombre(nuevoCliente.getNombre());
        cliente1.setApellidop(nuevoCliente.getApellidop());
        cliente1.setApellidom(nuevoCliente.getApellidom());
        cliente1.setCorreo(nuevoCliente.getCorreo());
        cliente1.setEdad(nuevoCliente.getEdad());

        clientes.set(idPosicion, cliente1);
        return cliente1;
    }

    public void eliminar(int id) {
        int idPosicion = 0;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                idPosicion = i;
            }
        }
        clientes.remove(idPosicion);
    }

}
