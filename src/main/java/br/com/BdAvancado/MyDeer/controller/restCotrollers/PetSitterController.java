package br.com.BdAvancado.MyDeer.controller.restCotrollers;

import br.com.BdAvancado.MyDeer.controller.GenericController.CRUDController;
import br.com.BdAvancado.MyDeer.model.PetSitter;
import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import br.com.BdAvancado.MyDeer.service.PetSitterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pet-sitters")
@RequiredArgsConstructor
public class PetSitterController implements CRUDController
{
    private final PetSitterService petSitterService;

    @PostMapping
    public ResponseEntity<Void> salvar(@RequestBody PetSitter sitter)
    {
        petSitterService.salvarSitter(sitter);

        var url = gerarHeaderLocation(sitter.getId());
        return ResponseEntity.created(url).build();
    }
}
