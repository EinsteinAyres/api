package med.vol.api.prestador;

import med.vol.api.endereco.DadosEndereco;

public record DadosCadastroPrestador(String nome, String email, String cpf, String cnpj, TipoServico tipoServico, String telefone, DadosEndereco endereco) {
}
