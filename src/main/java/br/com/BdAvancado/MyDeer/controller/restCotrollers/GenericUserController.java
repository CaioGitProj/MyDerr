package br.com.BdAvancado.MyDeer.controller.restCotrollers;

import br.com.BdAvancado.MyDeer.controller.GenericController.CRUDController;
import br.com.BdAvancado.MyDeer.model.GenericUser;
import br.com.BdAvancado.MyDeer.service.GenericUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/generic-users")
@RequiredArgsConstructor
public class GenericUserController implements CRUDController
{
    private final GenericUserService genericUserService;

    @PostMapping
    public ResponseEntity<Void> salvar(@RequestBody GenericUser user)
    {
        genericUserService.salvarUser(user);

        var url = gerarHeaderLocation(user.getId());
        return ResponseEntity.created(url).build();
    }

    @GetMapping
    public ResponseEntity<Page<GenericUser>> pequisarUserInterativamente(
            @RequestParam(value = "user_id", required = false) UUID userId,
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "ano_criacao", required = false) Integer anoCriacao,
            @RequestParam(value = "pagina", required = false) Integer pagina,
            @RequestParam(value = "tamanho_pagina", required = false) Integer tamanhoPagina
    )
    {
        Page<GenericUser> resultado = genericUserService
                .pesquisarInterativamente(userId,username,anoCriacao,pagina,tamanhoPagina);

        return ResponseEntity.ok(resultado);
    }
}
