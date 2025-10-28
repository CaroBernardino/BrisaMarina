package com.btt_food.rest_food.models;

import jakarta.persistence.*;

@Entity
@Table(name = "estados_usuarios", schema = "public")
public class EstadoUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado_usuario", nullable = false)
    private Integer id;

    @Column(name = "estado", nullable = false, length = 50)
    private String estado;

    @Column(name = "descripcion") // Nueva columna
    private String descripcion;

    public EstadoUsuario() {
    }

    public EstadoUsuario(Integer id, String estado, String descripcion) {
        this.id = id;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "EstadoUsuario{" +
                "id=" + id +
                ", estado='" + estado + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
