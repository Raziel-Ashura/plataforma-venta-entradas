package com.ventaentradas.ventas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "VENTAS")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "EVENTO_ID", nullable = false)
    private Long eventoId;

    @Column(name = "USUARIO_ID", nullable = false, length = 255)
    private String usuarioId;

    @Column(name = "CANTIDAD", nullable = false,
            precision = 10, scale = 0)
    private Long cantidad;

    @Column(name = "PRECIO_UNITARIO", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "TOTAL", nullable = false,
            precision = 22, scale = 2)
    private BigDecimal total;

    @Column(name = "FECHA_VENTA", nullable = false)
    private LocalDateTime fechaVenta;

    @Column(name = "S3_KEY", length = 1024)
    private String s3Key;

    public Venta() {
    }

    public Venta(Long eventoId,
                 String usuarioId,
                 Long cantidad,
                 BigDecimal precioUnitario,
                 BigDecimal total) {

        this.eventoId = eventoId;
        this.usuarioId = usuarioId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
    }

    @PrePersist
    private void asignarFechaVenta() {
        if (fechaVenta == null) {
            fechaVenta = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEventoId() {
        return eventoId;
    }

    public void setEventoId(Long eventoId) {
        this.eventoId = eventoId;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getS3Key() {
        return s3Key;
    }

    public void setS3Key(String s3Key) {
        this.s3Key = s3Key;
    }

}
