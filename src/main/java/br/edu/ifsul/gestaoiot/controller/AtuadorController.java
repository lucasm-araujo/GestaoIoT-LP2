package br.edu.ifsul.gestaoiot.controller;

import br.edu.ifsul.gestaoiot.atuador.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("atuador")
public class AtuadorController {

    @Autowired
    private AtuadorRepository repository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroAtuador dados) {
        Atuador c = new Atuador(dados);
        repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemAtuador> listar(Pageable paginacao) {
        return repository.findAll(paginacao)
                .map(DadosListagemAtuador::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraAtuador dados) {
        Atuador c = buscar(dados.id());
        c.atualiza(dados);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Atuador c = buscar(id);
        repository.delete(c);
    }

    private Atuador buscar(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Registro inexistente"));
    }
}