/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.Appsena.Clientes.Services;

import com.Appsena.Clientes.Model.Clientes;

/**
 *
 * @author Alexandra
 */
//
public interface ClienteServicio {
    Clientes newclientes(Clientes newclientes);        
    Iterable<Clientes> getAll();        
    Clientes modifyclientes (Clientes clientes);
    Boolean deleteclientes (Long iduser);
    
}
