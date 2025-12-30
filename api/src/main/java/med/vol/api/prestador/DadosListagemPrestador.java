package med.vol.api.prestador;

public record DadosListagemPrestador(Long id, String nome, String email, String cpf, String cnpj, String telefone, TipoServico tipoServico) {

        public DadosListagemPrestador(Prestador prestador) {
            this(prestador.getId(), prestador.getNome(), prestador.getEmail(), prestador.getCpf(), prestador.getCnpj(), prestador.getTelefone(), prestador.getTipoServico());
        }


}
