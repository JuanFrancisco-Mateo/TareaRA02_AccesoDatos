package es.cifpcarlos3.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profesor {
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;
}
