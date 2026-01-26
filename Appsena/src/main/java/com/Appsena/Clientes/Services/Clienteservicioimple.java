/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Appsena.Clientes.Services;
import com.Appsena.Clientes.Model.Clientes;
import com.Appsena.Clientes.Repository.ClientesRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Alexandra
 */
@Service
public class Clienteservicioimple implements ClienteServicio {
    
   @Autowired
    private ClientesRepository ClientesRepository;
           
    @Override
    public Clientes newclientes(Clientes newclientes) {
         return ClientesRepository.save(newclientes);  
    }

    @Override
    public Iterable<Clientes> getAll() {
         return this.ClientesRepository.findAll();  
    }

    @Override
    public Clientes modifyclientes(Clientes clientes) {
        
       Optional<Clientes> clienteEncontrado= this.ClientesRepository.findById(clientes.getIduser());
       if (clienteEncontrado.get() !=null) {
       clienteEncontrado.get().setNomuser (clientes.getNomuser());
       clienteEncontrado.get().setLastname (clientes.getLastname());
       clienteEncontrado.get().setEmail (clientes.getEmail());
       return this.newclientes (clienteEncontrado.get());
                 
        }
        
         return null; }

    @Override
    public Boolean deleteclientes(Long iduser) {
        this.ClientesRepository.deleteById(iduser);
         return true; 
    }
            
}
