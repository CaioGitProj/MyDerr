package br.com.BdAvancado.MyDeer.repository;

import br.com.BdAvancado.MyDeer.model.auxiliaryClasses.PrecoPetSitter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PrecoPetSitterRepository extends JpaRepository<PrecoPetSitter, UUID>
{
}
