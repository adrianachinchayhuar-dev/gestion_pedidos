package com.tecsup.service;

import com.tecsup.model.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> listar();
    Producto buscarPorId(Long id);
    Producto guardar(Producto producto);
    Producto actualizar(Long id, Producto producto);
    void eliminar(Long id);
}