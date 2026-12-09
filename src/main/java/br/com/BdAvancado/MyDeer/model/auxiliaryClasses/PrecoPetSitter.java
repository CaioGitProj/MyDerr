package br.com.BdAvancado.MyDeer.model.auxiliaryClasses;

import br.com.BdAvancado.MyDeer.enums.ModalidadeServicoPetSitter;
import br.com.BdAvancado.MyDeer.model.PetSitter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "preco_petsitter", schema = "public")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString(exclude = "petSitter")
public class PrecoPetSitter
{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private ModalidadeServicoPetSitter modalidade;

    @Column(precision = 7, scale = 2)
    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "pet_sitter_id")
    private PetSitter petSitter;

}
