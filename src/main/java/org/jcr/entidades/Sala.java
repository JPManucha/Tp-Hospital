package org.jcr.entidades;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

import java.io.Serializable;
import java.util.*;

@Getter
@ToString(onlyExplicitlyIncluded = true)
public class Sala implements Serializable {
    private static final long serialVersionUID = 1L;

    @ToString.Include
    private final String numero;

    @ToString.Include
    private final String tipo;

    private final Departamento departamento;

    @Getter(AccessLevel.NONE)
    private final List<Cita> citas = new ArrayList<>();

    public Sala(@NonNull String numero,
                @NonNull String tipo,
                @NonNull Departamento departamento) {
        this.numero = validarString(numero, "El número de sala no puede ser nulo ni vacío");
        this.tipo = validarString(tipo, "El tipo de sala no puede ser nulo ni vacío");
        this.departamento = Objects.requireNonNull(departamento, "El departamento no puede ser nulo");
    }

    public void addCita(Cita cita) {
        if (cita != null) this.citas.add(cita);
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }

    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) throw new IllegalArgumentException(mensajeError);
        return valor;
    }

    @Override
    public String toString() {
        return "Sala{" +
                "numero='" + numero + '\'' +
                ", tipo='" + tipo + '\'' +
                ", departamento=" + departamento.getNombre() +
                '}';
    }
}
