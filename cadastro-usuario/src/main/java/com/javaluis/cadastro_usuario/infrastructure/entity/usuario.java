package com.javaluis.cadastro_usuario.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString

@Table(name = "usuario")
@Entity
public class usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Integer Id;

    @Column(name = "email", unique = true, length = 150)
    private String email;

    @Column(name = "nome", unique = true, length = 150)
    private String nome;


}
