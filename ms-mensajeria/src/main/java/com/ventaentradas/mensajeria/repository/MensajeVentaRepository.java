package com.ventaentradas.mensajeria.repository;

import com.ventaentradas.mensajeria.entity.MensajeVenta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensajeVentaRepository
        extends JpaRepository<MensajeVenta, Long> {

}
