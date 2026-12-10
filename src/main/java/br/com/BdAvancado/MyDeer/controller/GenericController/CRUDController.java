package br.com.BdAvancado.MyDeer.controller.GenericController;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

public interface CRUDController
{
    default URI gerarHeaderLocation(UUID id)
    {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}").buildAndExpand(id)
                .toUri();
    }

}
