package org.jcr.entidades;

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
public class Paciente extends Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    private final HistoriaClinica historiaClinica;

    @ToString.Include
    private final String telefono;

    @ToString.Include
    private final String direccion;

    private Hospital hospital;

    @Getter(lombok.AccessLevel.NONE)

    private final List<Cita> citas = new ArrayList<>();

    public Paciente(@NonNull String nombre,
                    @NonNull String apellido,
                    @NonNull String dni,
                    @NonNull LocalDate fechaNacimiento,
                    @NonNull TipoSangre tipoSangre,
                    @NonNull String telefono,
                    @NonNull String direccion) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.telefono = validarString(telefono, "El teléfono no puede ser nulo ni vacío");
        this.direccion = validarString(direccion, "La dirección no puede ser nula ni vacía");
        this.historiaClinica = new HistoriaClinica(this);
    }

    public void setHospital(Hospital hospital) {
        if (this.hospital != hospital) {
            if (this.hospital != null) {
                this.hospital.getInternalPacientes().remove(this);
            }
            this.hospital = hospital;
            if (hospital != null) {
                hospital.getInternalPacientes().add(this);
            }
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

    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", dni='" + getDni() + '\'' +
                ", telefono='" + telefono + '\'' +
                ", tipoSangre=" + getTipoSangre().getDescripcion() +
                '}';
    }
}
