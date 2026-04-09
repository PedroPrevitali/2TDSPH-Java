package br.com.fiap.personagemrpg.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CharacterRequest(
        @NotBlank @Size(min = 3, max = 50)
        String name,

        @NotBlank @Email
        String email,

        @NotNull @Min(12) @Max(120)
        Integer age,

        @NotBlank
        @Pattern(regexp = "^(Guerreiro|Mago|Bardo|Paladino|Arqueiro|Druida)$",
                message = "Classe inválida. Use: Guerreiro, Mago, Bardo, Paladino, Arqueiro ou Druida")
        String characterClass,

        @NotNull @Min(1) @Max(100)
        Integer level,

        @NotNull @DecimalMin("0.0")
        BigDecimal hp,

        @NotNull @PastOrPresent
        LocalDate createdAt,

        @NotBlank
        @Pattern(regexp = "CHAR-\\d{4}",
                message = "O formato deve ser tipo 'CHAR-1234'")
        String characterCode
) {}