/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.productos_pan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.productos_pan.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
  
}
