package br.com.BdAvancado.MyDeer.controller.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record GenericUserDTO(

        UUID id,

        @NotBlank(message = "campo obrigatório")
        String username,

        @NotBlank(message = "campo obrigatório")
        String userPassword

) {
}
