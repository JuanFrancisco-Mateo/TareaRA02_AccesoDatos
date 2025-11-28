package es.cifpcarlos3.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Modulo {
    private String nombre;
    private int horas;
    private String dniProfesor;
}
