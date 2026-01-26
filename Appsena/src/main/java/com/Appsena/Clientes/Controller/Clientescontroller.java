/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Appsena.Clientes.Controller;
import com.Appsena.Clientes.Model.Clientes;
import com.Appsena.Clientes.Services.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Alexandra
 */
@RestController
@RequestMapping("/Clientes")
public class Clientescontroller {
    
   @Autowired
    private ClienteServicio clienteServicio;

    @PostMapping("/nuevo")
    public Clientes newClientes(@RequestBody Clientes clientes) {
        return clienteServicio.newclientes(clientes);
    }

    @GetMapping("/mostrar")
    public Iterable<Clientes> getAll() {
        return clienteServicio.getAll();
    }

    @PostMapping("/modificar")
    public Clientes updateClientes(@RequestBody Clientes clientes) {
        return clienteServicio.modifyclientes(clientes);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteClientes(@PathVariable("id") Long id) {
        return clienteServicio.deleteclientes(id);
    }
}
