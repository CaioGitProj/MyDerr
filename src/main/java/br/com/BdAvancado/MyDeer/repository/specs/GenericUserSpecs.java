package br.com.BdAvancado.MyDeer.repository.specs;

import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import org.springframework.data.jpa.domain.Specification;

import java.util.Date;
import java.util.UUID;

public class GenericUserSpecs
{
    public static Specification<GenericUser> userIdEqual(UUID userId)
    {
        return (root, query, cb) -> cb.equal(root.get("id"), userId);
    }

    public static Specification<GenericUser> usernameEqual(String username)
    {
        return (root, query, cb) -> cb.equal(root.get("username"),username);
    }

    public static Specification<GenericUser> anoCriacaoEqual(Integer anoCricao)
    {
        return (root, query, cb) ->
                cb.equal(cb.function("to_char", String.class,
                        root.get("creationDate"), cb.literal("YYYY")), anoCricao.toString());
    }
}
