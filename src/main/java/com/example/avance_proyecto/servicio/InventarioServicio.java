package com.example.avance_proyecto.servicio;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.avance_proyecto.modelo.Categoria;
import com.example.avance_proyecto.modelo.Cliente;
import com.example.avance_proyecto.modelo.Producto;

@Service
public class InventarioServicio {
    private List<Categoria> categorias = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();

    public InventarioServicio() {
        categorias.add(new Categoria("C01", "Bicicletas de Montaña", "Bicis para terreno rústico"));
        categorias.add(new Categoria("C02", "Repuestos Transmisión", "Cadenas, piñones y pedales"));

        clientes.add(new Cliente("72345678", "Carlos Mendoza", "987654321"));
        clientes.add(new Cliente("71234567", "Ana Rojas", "912345678"));

        productos.add(new Producto("P01", "Trek Marlin 5", "2024", 2500.00, 10, "Bicicletas de Montaña"));
        productos.add(new Producto("P02", "Cadena Shimano HG40", "6/7/8 Vel", 45.50, 30, "Repuestos Transmisión"));
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public List<Producto> listarProductos() {
        return productos;
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void eliminarProducto(String id) {
        productos.removeIf(p -> p.getId().equals(id));
    }

    public void agregarCliente(Cliente c) {
        clientes.add(c);
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }

    public Cliente buscarClientePorDni(String dni) {
        for (Cliente c : clientes) {
            if (c.getDni().equals(dni)) {
                return c;
            }
        }
        return null;
    }

    public void eliminarCliente(String dni) {
        clientes.removeIf(c -> c.getDni().equals(dni));
    }

    public void agregarCategoria(Categoria c) {
        categorias.add(c);
    }

    public List<Categoria> listarCategorias() {
        return categorias;
    }

    public void eliminarCategoria(String id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }

    public void guardarOActualizarProducto(Producto p) {
        Producto existente = buscarProductoPorId(p.getId());
        if (existente != null) {
            existente.setNombre(p.getNombre());
            existente.setModelo(p.getModelo());
            existente.setPrecio(p.getPrecio());
            existente.setStock(p.getStock());
            existente.setNombreCategoria(p.getNombreCategoria());
        } else {
            productos.add(p);
        }
    }

    public void guardarOActualizarCliente(Cliente c) {
        Cliente existente = buscarClientePorDni(c.getDni());
        if (existente != null) {
            existente.setNombreCliente(c.getNombreCliente());
            existente.setTelefono(c.getTelefono());
        } else {

            clientes.add(c);
        }
    }

}