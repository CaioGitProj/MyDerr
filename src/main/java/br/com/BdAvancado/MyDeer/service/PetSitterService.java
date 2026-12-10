package br.com.BdAvancado.MyDeer.service;

import br.com.BdAvancado.MyDeer.model.GenericUser;
import br.com.BdAvancado.MyDeer.model.PetSitter;
import br.com.BdAvancado.MyDeer.repository.GenericUserRepository;
import br.com.BdAvancado.MyDeer.repository.PetSitterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PetSitterService
{
    private final PetSitterRepository petSitterRepository;
    private final GenericUserRepository genericUserRepository;

    public PetSitter salvarSitter(PetSitter sitter)
    {
        return petSitterRepository.save(sitter);
    }

    public PetSitter transformarUserSitter(UUID id)
    {
        if(genericUserRepository.findById(id).isEmpty())
        {
            return null;
        }
        Optional<GenericUser> user = genericUserRepository.findById(id);

        return petSitterRepository.save(new PetSitter(null,null, user.get(), null));
    }

    public Optional<PetSitter> pesquisarSitterId(UUID id)
    {
        return petSitterRepository.findById(id);
    }

}
