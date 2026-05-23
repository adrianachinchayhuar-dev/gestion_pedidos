package com.tecsup.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PedidoRequestDTO {

    @NotNull(message = "El cliente es obligatorio")
    private Long clienteId;

    @Valid
    @NotEmpty(message = "El pedido debe contener al menos un producto")
    private List<DetallePedidoRequestDTO> detalles;
}