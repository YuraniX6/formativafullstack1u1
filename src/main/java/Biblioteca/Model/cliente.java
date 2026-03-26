package Biblioteca.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class cliente {
    private String nombre;
    private String apellidop;
    private String apellidom;
    private String correo;
    private int edad;
    private int id;
}
