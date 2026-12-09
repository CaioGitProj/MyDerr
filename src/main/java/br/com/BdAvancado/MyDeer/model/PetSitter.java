package br.com.BdAvancado.MyDeer.model;

import br.com.BdAvancado.MyDeer.model.auxiliaryClasses.PrecoPetSitter;
import br.com.BdAvancado.MyDeer.model.superClasses.GenericUser;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pet_sitter", schema = "public")
@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "precos")
public class PetSitter extends GenericUser
{
    private String descricao;

    @OneToMany(mappedBy = "petSitter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PrecoPetSitter> precos = new ArrayList<>();
}
