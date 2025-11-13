package com.utn.productos.service;

import com.utn.productos.exception.ProductoNotFoundException;
import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import com.utn.productos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;

    // guarda un nuevo producto
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // retorna todos los productos
    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    // retorna Optional por ID
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    // filtrar por categoria
    public List<Producto> obtenerPorCategoria(Categoria categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    // actualizar un producto completo
    public Producto actualizarProducto(Long id, Producto productoActualizado){
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con id "+id));
        existente.setNombre(productoActualizado.getNombre());
        existente.setDescripcion(productoActualizado.getDescripcion());
        existente.setPrecio(productoActualizado.getPrecio());
        existente.setStock(productoActualizado.getStock());
        existente.setCategoria(productoActualizado.getCategoria());
        return productoRepository.save(existente);

    }

    // actualizar solo stock
    public Producto actualizarStock(Long id, Integer nuevoStock){
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id "+id));
        existente.setStock(nuevoStock);
        return productoRepository.save(existente);
    }

    // eliminar un producto
    public void eliminarProducto(Long id){
        if (!productoRepository.existsById(id)){
            throw new ProductoNotFoundException("Producto no encontrado con id "+id);
        }
        productoRepository.deleteById(id);
    }

}
