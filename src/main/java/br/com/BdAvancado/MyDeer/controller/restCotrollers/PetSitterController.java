package br.com.BdAvancado.MyDeer.controller.restCotrollers;

import br.com.BdAvancado.MyDeer.controller.GenericController.CRUDController;
import br.com.BdAvancado.MyDeer.model.PetSitter;
import br.com.BdAvancado.MyDeer.model.auxiliaryClasses.PrecoPetSitter;
import br.com.BdAvancado.MyDeer.service.GenericUserService;
import br.com.BdAvancado.MyDeer.service.PetSitterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static br.com.BdAvancado.MyDeer.repository.specs.GenericUserSpecs.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/pet-sitters")
@RequiredArgsConstructor
public class PetSitterController implements CRUDController
{
    private final PetSitterService petSitterService;
    private final GenericUserService genericUserService;

    @PostMapping
    public ResponseEntity<Void> salvar(@RequestBody PetSitter sitter)
    {
        petSitterService.salvarSitter(sitter);

        var url = gerarHeaderLocation(sitter.getId());
        return ResponseEntity.created(url).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> atualizarSitter(@PathVariable UUID id, @RequestBody PetSitter sitter)
    {
        if(petSitterService.pesquisarSitterId(id).isEmpty())
        {
            return ResponseEntity.notFound().build();
        }

        Optional<PetSitter> sitter_aux = petSitterService.pesquisarSitterId(id);
        sitter.setId(sitter_aux.get().getId());

        petSitterService.salvarSitter(sitter);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> transformarUserSitter(@PathVariable UUID id)
    {
        PetSitter sitter = petSitterService.transformarUserSitter(id);

        if (sitter == null)
        {
            return ResponseEntity.notFound().build();
        }

        var url = gerarHeaderLocation(sitter.getId());
        return ResponseEntity.created(url).build();
    }

    @PostMapping("/{id}/precos")
    public ResponseEntity<Void> salvarPreco(
            @PathVariable UUID id,
            @RequestBody PrecoPetSitter preco)
    {
        PrecoPetSitter precoSalvo =
                petSitterService.salvarPrecoPetSitter(id, preco);

        if (precoSalvo == null)
        {
            return ResponseEntity.notFound().build();
        }

        var url = gerarHeaderLocation(precoSalvo.getId());

        return ResponseEntity.created(url).build();
    }
}
