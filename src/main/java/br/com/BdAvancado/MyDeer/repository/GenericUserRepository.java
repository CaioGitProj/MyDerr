package br.com.BdAvancado.MyDeer.repository;

import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface GenericUserRepository extends JpaRepository<GenericUser, UUID>, JpaSpecificationExecutor<GenericUser>
{

}
