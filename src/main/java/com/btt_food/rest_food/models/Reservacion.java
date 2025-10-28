package com.btt_food.rest_food.models;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "reservaciones", schema = "public")
public class Reservacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservacion", nullable = false)
    private Integer id;

    @Column(name = "codigo_reserva", nullable = false, length = 200)
    private String codigoReserva;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_mesa")
    private Mesa mesa;

    @Column(name = "personas")
    private Integer personas;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "creada_por")
    private Usuario creadaPor;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_estado_reserva")
    private EstadoReserva estadoReserva;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "fecha_reserva", nullable = false)
    private LocalDateTime fechaReserva;

    @Column(name = "hora_reserva", nullable = false)
    private LocalTime horaReserva;

    public Reservacion() {
    }

    public Reservacion(Integer id, String codigoReserva, Usuario usuario, Mesa mesa, Integer personas, Usuario creadaPor, EstadoReserva estadoReserva, LocalDateTime fechaReserva, LocalTime horaReserva) {
        this.id = id;
        this.codigoReserva = codigoReserva;
        this.usuario = usuario;
        this.mesa = mesa;
        this.personas = personas;
        this.creadaPor = creadaPor;
        this.estadoReserva = estadoReserva;
        this.fechaReserva = fechaReserva;
        this.horaReserva = horaReserva;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public Integer getPersonas() {
        return personas;
    }

    public void setPersonas(Integer personas) {
        this.personas = personas;
    }

    public Usuario getCreadaPor() {
        return creadaPor;
    }

    public void setCreadaPor(Usuario creadaPor) {
        this.creadaPor = creadaPor;
    }

    public EstadoReserva getEstadoReserva() {
        return estadoReserva;
    }

    public void setEstadoReserva(EstadoReserva estadoReserva) {
        this.estadoReserva = estadoReserva;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public LocalTime getHoraReserva() {
        return horaReserva;
    }

    public void setHoraReserva(LocalTime horaReserva) {
        this.horaReserva = horaReserva;
    }

    @Override
    public String toString() {
        return "Reservacion{" +
                "id=" + id +
                ", codigoReserva='" + codigoReserva + '\'' +
                ", usuario=" + usuario +
                ", mesa=" + mesa +
                ", personas=" + personas +
                ", creadaPor=" + creadaPor +
                ", estadoReserva=" + estadoReserva +
                ", fechaReserva=" + fechaReserva +
                ", horaReserva=" + horaReserva +
                '}';
    }
}