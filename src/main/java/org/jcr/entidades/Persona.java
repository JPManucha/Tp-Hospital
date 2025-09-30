package org.jcr.entidades;

import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Getter
@ToString(onlyExplicitlyIncluded = true)
public abstract class Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    @ToString.Include
    protected final String nombre;

    @ToString.Include
    protected final String apellido;

    @ToString.Include
    protected final String dni;

    protected final LocalDate fechaNacimiento;
    protected final TipoSangre tipoSangre;

    protected Persona(@NonNull String nombre,
                      @NonNull String apellido,
                      @NonNull String dni,
                      @NonNull LocalDate fechaNacimiento,
                      @NonNull TipoSangre tipoSangre) {
        this.nombre = validarString(nombre, "El nombre no puede ser nulo ni vacío");
        this.apellido = validarString(apellido, "El apellido no puede ser nulo ni vacío");
        this.dni = validarDni(dni);
        this.fechaNacimiento = Objects.requireNonNull(fechaNacimiento, "La fecha de nacimiento no puede ser nula");
        this.tipoSangre = Objects.requireNonNull(tipoSangre, "El tipo de sangre no puede ser nulo");
    }

    public String getNombreCompleto() { return nombre + " " + apellido; }

    public int getEdad() { return LocalDate.now().getYear() - fechaNacimiento.getYear(); }

    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) throw new IllegalArgumentException(mensajeError);
        return valor;
    }

    private String validarDni(String dni) {
        Objects.requireNonNull(dni, "El DNI no puede ser nulo");
        if (!dni.matches("\\d{7,8}")) throw new IllegalArgumentException("El DNI debe tener 7 u 8 dígitos");
        return dni;
    }
}
