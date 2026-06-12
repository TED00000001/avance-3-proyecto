package com.example.avance_proyecto.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.avance_proyecto.modelo.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, String> {

}
