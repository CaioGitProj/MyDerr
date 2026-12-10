package br.com.BdAvancado.MyDeer.repository;

import br.com.BdAvancado.MyDeer.model.GenericUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface GenericUserRepository extends JpaRepository<GenericUser, UUID>, JpaSpecificationExecutor<GenericUser>
{
    GenericUser findByUsername(String username);
}
