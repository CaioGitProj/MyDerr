package br.com.BdAvancado.MyDeer.controller.restCotrollers;

import br.com.BdAvancado.MyDeer.controller.GenericController.CRUDController;
import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import br.com.BdAvancado.MyDeer.service.GenericUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
