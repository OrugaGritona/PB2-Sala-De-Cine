package ar.edu.unlam.dominioCandyBar;

import java.util.*;

import ar.edu.unlam.excepcionesSnackBar.ProductoDuplicadoException;
import ar.edu.unlam.excepcionesSnackBar.ProductoNoEncontradoException;

public class CandyBar {

    private Map<Integer, Producto> productos;
    private int capacidadMaxima;

    public CandyBar(int capacidad) {
        this.productos = new TreeMap<>();
        this.capacidadMaxima = capacidad;
    }

    public boolean agregarProducto(Producto producto) throws ProductoDuplicadoException {
        if (producto == null)
            throw new IllegalArgumentException("El producto no puede ser nulo");

        // Chequeo de duplicado por nombre
        for (Producto p : productos.values()) {
            if (p.getNombre().equalsIgnoreCase(producto.getNombre())) {
                throw new ProductoDuplicadoException("Ya existe un producto con el nombre: " + producto.getNombre());
            }
        }

        // Si ya está lleno, no se puede agregar
        if (productos.size() >= capacidadMaxima)
            return false;

        for (int i = 0; i < capacidadMaxima; i++) {
            if (!productos.containsKey(i)) {
                productos.put(i, producto);
                return true;
            }
        }

        return false;
    }

    public boolean eliminarProducto(String nombre) throws ProductoNoEncontradoException {
        if (nombre == null) {
            throw new ProductoNoEncontradoException("No existe un producto con el nombre: " + nombre);
    }

        for (Map.Entry<Integer, Producto> entry : productos.entrySet()) {
            if (entry.getValue().getNombre().equalsIgnoreCase(nombre)) {
                productos.remove(entry.getKey()); 
                return true;
            }
        }
        return false;
    }

    public Producto[] obtenerInventario() {
        Producto[] inventario = new Producto[capacidadMaxima];

        for (Map.Entry<Integer, Producto> entry : productos.entrySet()) {
            inventario[entry.getKey()] = entry.getValue();
        }
        return inventario;
    }

    public List<Bebida> obtenerBebidasOrdenadasPorPrecio() {
        Set<Bebida> bebidasOrdenadas = new TreeSet<>(new BebidasOrdenadasPorPrecio());
        for (Producto p : productos.values()) {
            if (p instanceof Bebida) {
                bebidasOrdenadas.add((Bebida) p);
            }
        }
        return new ArrayList<>(bebidasOrdenadas);
    }

    public List<Snack> obtenerSnacksOrdenadosPorNombre() {
        Set<Snack> snacksOrdenados = new TreeSet<>(new SnacksOrdenadosPorNombre());
        for (Producto p : productos.values()) {
            if (p instanceof Snack) {
                snacksOrdenados.add((Snack) p);
            }
        }
        return new ArrayList<>(snacksOrdenados);
    }
}
