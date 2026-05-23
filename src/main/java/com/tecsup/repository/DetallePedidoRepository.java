package com.tecsup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tecsup.model.DetallePedido;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
}