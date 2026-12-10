package br.com.BdAvancado.MyDeer.controller.restCotrollers;

import br.com.BdAvancado.MyDeer.service.PetSitterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pet-sitters")
@RequiredArgsConstructor
public class PetSitterController
{
    private final PetSitterService petSitterService;


}
