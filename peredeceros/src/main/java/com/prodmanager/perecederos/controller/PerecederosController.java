package com.prodmanager.perecederos.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prodmanager.perecederos.model.Productos;
import com.prodmanager.perecederos.repository.ProductosRepository;

@RestController
@RequestMapping("/api/perecederos")
public class PerecederosController {
	private final ProductosRepository productosRepository;

    public PerecederosController(ProductosRepository productosRepository) {
        this.productosRepository = productosRepository;
    }

    // Obtener todos los productos perecederos
    @GetMapping
    public List<Productos> getAllProductos() {
        return productosRepository.findAll();
    }

    // Obtener un producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Productos> getMesaById(@PathVariable Long id) {
        return productosRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nuevo producto perecedero
    @PostMapping
    public Productos crearProducto(@RequestBody Productos producto) {
        return productosRepository.save(producto);
    }

 // Actualizar producto perecedero
    @PutMapping("/{id}")
    public ResponseEntity<Productos> updateProductos(@PathVariable Long id, @RequestBody Productos productosDetails) {
        return productosRepository.findById(id).map(producto -> {
            producto.setNombre(productosDetails.getNombre());
            producto.setCantidad(productosDetails.getCantidad());
            producto.setValorUnit(productosDetails.getValorUnit());
            producto.setFechaEntrada(productosDetails.getFechaEntrada());
            producto.setFechaVencimiento(productosDetails.getFechaVencimiento());
            producto.setObservaciones(productosDetails.getObservaciones());
            producto.setEstado(productosDetails.getEstado());
            return ResponseEntity.ok(productosRepository.save(producto));
        }).orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public String inhabilitarProducto(@PathVariable Long id) {
        Optional<Productos> productoOpt = productosRepository.findById(id);
        if (productoOpt.isPresent()) {
            Productos producto = productoOpt.get();
            producto.setEstado("INHABILITADO");
            productosRepository.save(producto);
            return "Producto " + producto.getNombre() + " inhabilitado correctamente.";
        } else {
            return "Producto no encontrado.";
        }
    }
}
