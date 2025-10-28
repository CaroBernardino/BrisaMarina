package com.btt_food.rest_food.models;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "pedidos", schema = "public")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_reservacion", nullable = false)
    private Reservacion idReservacion;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "fecha_pedido", nullable = false)
    private Instant fechaPedido;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_mesero", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_estado_pedido", nullable = false)
    private EstadoPedido estadoPedido;

    @ColumnDefault("0")
    @Column(name = "total_pedido", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPedido;

    public Pedido() {
    }

    public Pedido(Integer id, Reservacion idReservacion, Instant fechaPedido, Usuario usuario, EstadoPedido estadoPedido, BigDecimal totalPedido) {
        this.id = id;
        this.idReservacion = idReservacion;
        this.fechaPedido = fechaPedido;
        this.usuario = usuario;
        this.estadoPedido = estadoPedido;
        this.totalPedido = totalPedido;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Reservacion getIdReservacion() {
        return idReservacion;
    }

    public void setIdReservacion(Reservacion idReservacion) {
        this.idReservacion = idReservacion;
    }

    public Instant getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(Instant fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public BigDecimal getTotalPedido() {
        return totalPedido;
    }

    public void setTotalPedido(BigDecimal totalPedido) {
        this.totalPedido = totalPedido;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", idReservacion=" + idReservacion +
                ", fechaPedido=" + fechaPedido +
                ", usuario=" + usuario +
                ", estadoPedido=" + estadoPedido +
                ", totalPedido=" + totalPedido +
                '}';
    }
}