package com.ejemplo.app;

import com.ejemplo.model.Producto;
import com.ejemplo.dto.ProductoDTO;

import java.util.ArrayList;
import java.util.List;

public class MainDTO {
    public static void main(String[] args) {
        // Crear objetos Producto
        Producto p1 = new Producto("P001", "Libro Java", 1200.0, "Juan Pérez");
        Producto p2 = new Producto("P002", "Libro Spring", 1500.0, "María López");

        // Crear objetos ProductoDTO usando constructores
        ProductoDTO dto1 = new ProductoDTO();
        dto1.setCodigo("P001");
        dto1.setNombre("Libro Java");
        dto1.setPrecio(1200.0);

        ProductoDTO dto2 = new ProductoDTO();
        dto2.setCodigo("P002");
        dto2.setNombre("Libro Spring");
        dto2.setPrecio(1500.0);

        // Guardar en lista
        List<ProductoDTO> listaDTO = new ArrayList<>();
        listaDTO.add(dto1);
        listaDTO.add(dto2);

        // Mostrar lista
        System.out.println("Lista de ProductoDTO:");
        for (ProductoDTO dto : listaDTO) {
            System.out.println(dto);
        }
    }
}
