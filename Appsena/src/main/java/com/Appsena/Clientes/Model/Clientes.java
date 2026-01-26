/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Appsena.Clientes.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

/**
 *
 * CLASE PARA ELABORAR LA ENIDAD DE LA APLICACION
 */


// recursos necesarios para la comunicacion

@Entity
@Data

public class Clientes {
    //configuro la llave primaria y luego los atributos
     @Id
     // se pueden  identificar las columnas, especificar en tipo de contenido, las caractristicas
     @Column
     private Long iduser;
     
     @Column 
     private String nomuser;
     
     @Column
     private String lastname;
     
     @Column 
     private String email;
     
     
}
