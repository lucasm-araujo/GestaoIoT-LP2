package br.edu.ifsul.gestaoiot.controller;

import br.edu.ifsul.gestaoiot.sensor.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("sensor")
public class SensorController {

    @Autowired
    private SensorRepository repository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroSensor dados) {
        Sensor c = new Sensor(dados);
        repository.save(c);
    }

    @GetMapping
    public Page<DadosListagemSensor> listar(Pageable paginacao) {
        return repository.findAll(paginacao)
                .map(DadosListagemSensor::new);
    }

    @PutMapping
    @Transactional
    public void alterar(@RequestBody @Valid DadosAlteraSensor dados) {
        Sensor c = buscar(dados.id());
        c.atualiza(dados);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Integer id) {
        Sensor c = buscar(id);
        repository.delete(c);
    }

    private Sensor buscar(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Registro inexistente"));
    }
}