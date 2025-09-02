package com.prodmanager.perecederos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.prodmanager.perecederos.model.Productos;

@Repository
public interface ProductosRepository extends JpaRepository<Productos, Long>{

}
