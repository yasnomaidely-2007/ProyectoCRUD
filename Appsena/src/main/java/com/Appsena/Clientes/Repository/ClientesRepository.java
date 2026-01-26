/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.Appsena.Clientes.Repository;

import com.Appsena.Clientes.Model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Alexandra
 */

// se llaman conexiones con la clase que se genero de clientes
public interface ClientesRepository extends JpaRepository<Clientes, Long> {
    
}

