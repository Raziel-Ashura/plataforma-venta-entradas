package com.ventaentradas.mensajeria.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.TimeZoneStorageType;

import java.time.OffsetDateTime;

@Entity
@Table(name = "MENSAJES_VENTAS")
public class MensajeVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "VENTA_ID", nullable = false)
    private Long ventaId;

    @Lob
    @Column(name = "CONTENIDO", nullable = false)
    private String contenido;

    @TimeZoneStorage(TimeZoneStorageType.NATIVE)
    @Column(name = "FECHA_PROCESAMIENTO", nullable = false)
    private OffsetDateTime fechaProcesamiento;

    public MensajeVenta() {
    }

    public MensajeVenta(Long ventaId, String contenido) {
        this.ventaId = ventaId;
        this.contenido = contenido;
    }

    @PrePersist
    private void asignarFechaProcesamiento() {
        if (fechaProcesamiento == null) {
            fechaProcesamiento = OffsetDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVentaId() {
        return ventaId;
    }

    public void setVentaId(Long ventaId) {
        this.ventaId = ventaId;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public OffsetDateTime getFechaProcesamiento() {
        return fechaProcesamiento;
    }

    public void setFechaProcesamiento(
            OffsetDateTime fechaProcesamiento) {
        this.fechaProcesamiento = fechaProcesamiento;
    }

}
