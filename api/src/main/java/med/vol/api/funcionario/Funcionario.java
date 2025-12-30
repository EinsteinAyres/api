package med.vol.api.funcionario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.vol.api.endereco.Endereco;

@Table(name= "funcionarios")
@Entity(name = "Funcionario")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private Boolean ativo;

    @Enumerated(EnumType.STRING)
    private Setor setor;

    @Embedded
    private Endereco endereco;

    public Funcionario(DadosCadastroFuncionario dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.cpf = dados.cpf();
        this.telefone = dados.telefone();
        this.setor = dados.setor();
        this.endereco = new Endereco(dados.endereco());
        this.ativo = true;
    }

    public void excluir() {
        this.ativo = false;
    }
}
