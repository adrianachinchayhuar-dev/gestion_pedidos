package com.tecsup.service;

import com.tecsup.dto.PedidoRequestDTO;
import com.tecsup.model.Pedido;
import java.util.List;

public interface PedidoService {
    List<Pedido> listar();
    Pedido buscarPorId(Long id);
    Pedido registrarPedido(PedidoRequestDTO pedidoRequestDTO);
    void eliminar(Long id);
}