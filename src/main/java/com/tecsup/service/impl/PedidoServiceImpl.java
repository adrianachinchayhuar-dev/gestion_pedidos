package com.tecsup.service.impl;

import com.tecsup.dto.DetallePedidoRequestDTO;
import com.tecsup.dto.PedidoRequestDTO;
import com.tecsup.exception.BadRequestException;
import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.exception.StockInsuficienteException;
import com.tecsup.model.Cliente;
import com.tecsup.model.DetallePedido;
import com.tecsup.model.Pedido;
import com.tecsup.model.Producto;
import com.tecsup.repository.ClienteRepository;
import com.tecsup.repository.PedidoRepository;
import com.tecsup.repository.ProductoRepository;
import com.tecsup.service.PedidoService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository,
                             ClienteRepository clienteRepository,
                             ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
    }

    @Override
    public Pedido registrarPedido(PedidoRequestDTO pedidoRequestDTO) {

        Cliente cliente = clienteRepository.findById(pedidoRequestDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        if (pedidoRequestDTO.getDetalles() == null || pedidoRequestDTO.getDetalles().isEmpty()) {
            throw new BadRequestException("El pedido debe contener al menos un producto");
        }

        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDate.now());
        pedido.setCliente(cliente);

        List<DetallePedido> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetallePedidoRequestDTO detalleDTO : pedidoRequestDTO.getDetalles()) {

            Producto producto = productoRepository.findById(detalleDTO.getProductoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

            if (producto.getStock() < detalleDTO.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para el producto: " + producto.getNombre()
                );
            }

            double subtotal = producto.getPrecio() * detalleDTO.getCantidad();

            producto.setStock(producto.getStock() - detalleDTO.getCantidad());
            productoRepository.save(producto);

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDTO.getCantidad());
            detalle.setSubtotal(subtotal);
            detalle.setPedido(pedido);

            detalles.add(detalle);
            total += subtotal;
        }

        pedido.setDetalles(detalles);
        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }

    @Override
    public void eliminar(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}