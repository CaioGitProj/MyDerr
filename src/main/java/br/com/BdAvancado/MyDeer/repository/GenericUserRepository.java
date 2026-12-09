package br.com.BdAvancado.MyDeer.repository;

import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GenericUserRepository extends JpaRepository<GenericUser, UUID>
{

}
