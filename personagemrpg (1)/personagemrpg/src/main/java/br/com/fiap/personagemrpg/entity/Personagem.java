package br.com.fiap.personagemrpg.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "tb_personagem")
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Integer age;

    @Enumerated(EnumType.STRING)
    private ClassePersonagem characterClass;

    private Integer level;
    private BigDecimal hp;
    private LocalDate createdAt;
    private String characterCode;

}