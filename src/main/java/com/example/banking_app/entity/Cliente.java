package com.example.banking_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "clientes", uniqueConstraints = @UniqueConstraint(columnNames = "identificacion"))
public class Cliente extends Persona {

    @Column(name = "cliente_id", unique = true)
    private String clienteId;

    private String contrasena;

    private Boolean estado;
}

