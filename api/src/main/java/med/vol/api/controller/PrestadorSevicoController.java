package med.vol.api.controller;

import med.vol.api.prestador.DadosCadastroPrestador;
import med.vol.api.prestador.DadosListagemPrestador;
import med.vol.api.prestador.Prestador;
import med.vol.api.prestador.PrestadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("prestador")
public class PrestadorSevicoController {

    @Autowired
    private PrestadorRepository repository;

    @PostMapping
    public void cadastrarPrestador(@RequestBody DadosCadastroPrestador dados) {
        repository.save(new Prestador(dados));
    }

    @GetMapping
    public Page<DadosListagemPrestador> listar(@PageableDefault(size= 10) Pageable paginacao) {
        return repository.findAll(paginacao).map(DadosListagemPrestador::new);
    }

    @DeleteMapping ("/{id}")
    @Transactional
    public void excluirPrestador(@PathVariable long id) {
        var prestador = repository.getReferenceById(id);
        prestador.excluir();
    }


}
