package br.com.BdAvancado.MyDeer.service;

import br.com.BdAvancado.MyDeer.model.GenericUser;
import br.com.BdAvancado.MyDeer.model.PetSitter;
import br.com.BdAvancado.MyDeer.model.auxiliaryClasses.PrecoPetSitter;
import br.com.BdAvancado.MyDeer.repository.GenericUserRepository;
import br.com.BdAvancado.MyDeer.repository.PetSitterRepository;
import br.com.BdAvancado.MyDeer.repository.PrecoPetSitterRepository;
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
    private final PrecoPetSitterRepository precoPetSitterRepository;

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

    public PrecoPetSitter salvarPrecoPetSitter(UUID sitterId, PrecoPetSitter preco)
    {
        Optional<PetSitter> sitter = petSitterRepository.findById(sitterId);

        if (sitter.isEmpty())
        {
            return null;
        }

        preco.setPetSitter(sitter.get());

        return precoPetSitterRepository.save(preco);
    }
}
