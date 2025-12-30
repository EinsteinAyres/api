package med.vol.api.prestador;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.vol.api.endereco.Endereco;

@Table(name= "prestador")
@Entity (name = "Prestador")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Prestador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String cpf;
    private String cnpj;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private TipoServico tipoServico;

    @Embedded
    private Endereco endereco;

    private Boolean ativo;

    public Prestador(DadosCadastroPrestador dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.cpf = dados.cpf();
        this.cnpj = dados.cnpj();
        this.telefone = dados.telefone();
        this.tipoServico = dados.tipoServico();
        this.endereco = new Endereco(dados.endereco());
        this.ativo = true;
    }

    public void excluir() {
        this.ativo = false;
    }

}
