package org.jcr.entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@ToString(callSuper = true, onlyExplicitlyIncluded = true)
public class Medico extends Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    @ToString.Include
    private final Matricula matricula;

    @ToString.Include
    private final EspecialidadMedica especialidad;

    private Departamento departamento;

    @Getter(lombok.AccessLevel.NONE)
    private final List<Cita> citas = new ArrayList<>();

    @Builder
    public Medico(@NonNull String nombre,
                  @NonNull String apellido,
                  @NonNull String dni,
                  @NonNull LocalDate fechaNacimiento,
                  @NonNull TipoSangre tipoSangre,
                  @NonNull String numeroMatricula,
                  @NonNull EspecialidadMedica especialidad) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.matricula = new Matricula(numeroMatricula);
        this.especialidad = Objects.requireNonNull(especialidad, "La especialidad no puede ser nula");
    }

    public void setDepartamento(Departamento departamento) {
        if (this.departamento != departamento) {
            this.departamento = departamento;
        }
    }

    public void addCita(Cita cita) {
        if (cita != null) {
            this.citas.add(cita);
        }
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }

    @Override
    public String toString() {
        return "Medico{" +
                "nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", especialidad=" + especialidad.getDescripcion() +
                ", matricula=" + matricula.getNumero() +
                '}';
    }
}
