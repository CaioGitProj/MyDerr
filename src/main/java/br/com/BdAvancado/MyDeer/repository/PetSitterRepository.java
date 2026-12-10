package br.com.BdAvancado.MyDeer.repository;

import br.com.BdAvancado.MyDeer.model.PetSitter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PetSitterRepository extends JpaRepository<PetSitter, UUID>
{

}
