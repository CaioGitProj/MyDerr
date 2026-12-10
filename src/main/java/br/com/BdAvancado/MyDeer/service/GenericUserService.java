package br.com.BdAvancado.MyDeer.service;

import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import br.com.BdAvancado.MyDeer.repository.GenericUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static br.com.BdAvancado.MyDeer.repository.specs.GenericUserSpecs.*;

@Service
@RequiredArgsConstructor
public class GenericUserService
{
    private final GenericUserRepository genericUserRepository;

    public GenericUser salvarUser(GenericUser user)
    {
        return genericUserRepository.save(user);
    }

    public void atualizarUser(GenericUser user)
    {
        if(user.getId() == null)
        {
            throw new IllegalArgumentException("Para atualizar, é necessário que o usuário exista");
        }
        genericUserRepository.save(user);
    }

    public Page<GenericUser> pesquisarInterativamente(UUID userId, String username,
                                                      Integer anoCriacao, Integer pagina,
                                                      Integer tamanhoPagina)
    {
        Specification<GenericUser> specs = Specification.where(
                (root, query, cb) -> cb.conjunction());


        if(userId != null)
        {
            specs = specs.and(userIdEqual(userId));
        }

        if(username != null)
        {
            specs = specs.and(usernameEqual(username));
        }

        if(anoCriacao != null)
        {
            specs = specs.and(anoCriacaoEqual(anoCriacao));
        }

        Pageable pageRequest = PageRequest.of(pagina, tamanhoPagina);

        return genericUserRepository.findAll(specs, pageRequest);
    }
}
