package br.com.BdAvancado.MyDeer.service;

import br.com.BdAvancado.MyDeer.model.PetSitter;
import br.com.BdAvancado.MyDeer.repository.PetSitterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PetSitterService
{
    private final PetSitterRepository petSitterRepository;

    public PetSitter salvarSitter(PetSitter sitter)
    {
        return petSitterRepository.save(sitter);
    }
}
