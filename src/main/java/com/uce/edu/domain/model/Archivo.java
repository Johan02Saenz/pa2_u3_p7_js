package com.uce.edu.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "archivos")
public class Archivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "arch_id")
    private Integer id;
    @Column(name = "arch_nombre")
    private String nombre;
    @Column(name = "arch_fecha_creacion")
    private LocalDate fechaCreacion;
    @Column(name = "arch_tamanio_mb")
    private Double tamanioMB;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Double getTamanioMB() {
        return tamanioMB;
    }

    public void setTamanioMB(Double tamanio) {
        this.tamanioMB = tamanio;
    }

    @Override
    public String toString() {
        return "Archivo [id=" + id + ", nombre=" + nombre + ", fechaCreacion=" + fechaCreacion + ", tamanioMB="
                + tamanioMB + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
        result = prime * result + ((fechaCreacion == null) ? 0 : fechaCreacion.hashCode());
        result = prime * result + ((tamanioMB == null) ? 0 : tamanioMB.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Archivo other = (Archivo) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        if (fechaCreacion == null) {
            if (other.fechaCreacion != null)
                return false;
        } else if (!fechaCreacion.equals(other.fechaCreacion))
            return false;
        if (tamanioMB == null) {
            if (other.tamanioMB != null)
                return false;
        } else if (!tamanioMB.equals(other.tamanioMB))
            return false;
        return true;
    }

    
}
