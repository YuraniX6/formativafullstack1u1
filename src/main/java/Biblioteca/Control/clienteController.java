package Biblioteca.Control;

import Biblioteca.Model.cliente;
import Biblioteca.Services.clienteServi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/cliente")
public class clienteController {

    @Autowired
    private clienteServi clienteServi;

    @GetMapping("/mostrar")
    public List<cliente> obtenerClientes() {
        return clienteServi.obtenerClientes();
    }
    
    @PostMapping("/guardar")
    public cliente guardar(@RequestBody cliente nuevoCliente) {
        return clienteServi.guardar(nuevoCliente);
    }

    @PutMapping("/actualizar")
    public cliente actualizar(@RequestBody cliente nuevoCliente) {
        return clienteServi.actualizar(nuevoCliente);
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        return clienteServi.eliminar(id);
    }


}
