package br.edu.ifsul.gestaoiot.controller;

import br.edu.ifsul.gestaoiot.componente.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
@RestController @RequestMapping("componente")
public class ComponenteController {
 @Autowired private ComponenteRepository repository;
 @PostMapping @Transactional
 public void cadastrar(@RequestBody @Valid DadosCadastroComponente dados) {
  Componente c = new Componente(dados);
  repository.save(c);
 }
 @GetMapping
 public Page<DadosListagemComponente> listar(Pageable paginacao) {
  return repository.findAll(paginacao).map(DadosListagemComponente::new);
 }
 @PutMapping @Transactional
 public void alterar(@RequestBody @Valid DadosAlteraComponente dados) {
  Componente c = buscar(dados.id());
  c.atualiza(dados);
 }
 @DeleteMapping("/{id}") @Transactional
 public void remover(@PathVariable Integer id) {
  Componente c = buscar(id);
  repository.delete(c);
 }
 private Componente buscar(Integer id) {
  Componente c = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente"));
  
  return c;
 }
}
