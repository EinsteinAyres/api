package med.vol.api.controller;

import jakarta.transaction.Transactional;
import med.vol.api.funcionario.DadosCadastroFuncionario;
import med.vol.api.funcionario.DadosListagemFuncionario;
import med.vol.api.funcionario.Funcionario;
import med.vol.api.funcionario.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository repository;

    @PostMapping
    public void cadastroFuncionario(@RequestBody DadosCadastroFuncionario dados) {
            repository.save(new Funcionario(dados));
    }

    @GetMapping
    public Page<DadosListagemFuncionario> listar(@PageableDefault(size= 10) Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao).map(DadosListagemFuncionario::new);
    }

    @DeleteMapping ("/{id}")
    @Transactional
    public void excluirFuncionario(@PathVariable long id) {
        var funcionario = repository.getReferenceById(id);
        funcionario.excluir();
    }

}
