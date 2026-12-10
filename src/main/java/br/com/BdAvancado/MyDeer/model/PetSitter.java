package br.com.BdAvancado.MyDeer.model;

import br.com.BdAvancado.MyDeer.model.auxiliaryClasses.PrecoPetSitter;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "pet_sitter", schema = "public")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "precos")
public class PetSitter
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String descricao;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private GenericUser user;

    @OneToMany(mappedBy = "petSitter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PrecoPetSitter> precos = new ArrayList<>();
}
