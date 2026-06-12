package com.example.avance_proyecto.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.avance_proyecto.modelo.Cliente;
import com.example.avance_proyecto.modelo.Producto;
import com.example.avance_proyecto.servicio.InventarioServicio;


import jakarta.servlet.http.HttpSession;

@Controller
public class InventarioControlador {

    @Autowired
    private InventarioServicio servicio;

   
    @GetMapping("/")
    public String inicio() {
        return "index"; 
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/admin/autenticar")
    public String autenticar(@RequestParam String usuario, @RequestParam String password, HttpSession session) {
        if ("admin".equals(usuario) && "admin".equals(password)) {
           
            session.setAttribute("usuarioAdmin", usuario);
            return "redirect:/"; 
        }
        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/"; 
    }

  
    @GetMapping("/productos")
    public String listarProductos(@RequestParam(name = "idBuscar", required = false) String idBuscar, Model model,
            HttpSession session) {
       
        if (session.getAttribute("usuarioAdmin") == null) {
            return "redirect:/login";
        }

        if (idBuscar != null && !idBuscar.isEmpty()) {
            Producto p = servicio.buscarProductoPorId(idBuscar);
            model.addAttribute("productoEncontrado", p);
        }

        model.addAttribute("listaProductos", servicio.listarProductos());
        return "lista_producto";
    }

    @GetMapping("/productos/nuevo")
    public String mostrarFormulario(Model model, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) {
            return "redirect:/login";
        }
        model.addAttribute("producto", new Producto());
        return "form_producto";
    }

  
    @PostMapping("/productos/guardar")
    public String guardarProducto(@ModelAttribute Producto producto, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) return "redirect:/login";
        servicio.guardarOActualizarProducto(producto); 
        return "redirect:/productos";
    }

    @GetMapping("/productos/editar/{id}")
    public String editarProducto(@PathVariable String id, Model model, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) return "redirect:/login";
        Producto p = servicio.buscarProductoPorId(id);
        model.addAttribute("producto", p); 
        return "form_producto"; 
    }

 
    @PostMapping("/clientes/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) return "redirect:/login";
        servicio.guardarOActualizarCliente(cliente); 
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/editar/{dni}")
    public String editarCliente(@PathVariable String dni, Model model, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) return "redirect:/login";
        Cliente c = servicio.buscarClientePorDni(dni);
        model.addAttribute("cliente", c); 
        return "form_cliente"; 
    }

    @GetMapping("/clientes/eliminar/{dni}")
    public String eliminarCliente(@PathVariable String dni, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) return "redirect:/login";
        servicio.eliminarCliente(dni);
        return "redirect:/clientes";
    }
    @GetMapping("/clientes")
    public String listarClientes(Model model, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) {
            return "redirect:/login";
        }
        model.addAttribute("listaClientes", servicio.listarClientes());
        return "lista_cliente";
    }
    @GetMapping("/clientes/nuevo")
    public String mostrarFormularioCliente(Model model, HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) {
            return "redirect:/login";
        }
        model.addAttribute("cliente", new Cliente());
        return "form_cliente"; 
    }

    @GetMapping("/graficos")
    public String mostrarGraficos(HttpSession session) {
        if (session.getAttribute("usuarioAdmin") == null) {
            return "redirect:/login";
        }
        return "graficos";
    }
}