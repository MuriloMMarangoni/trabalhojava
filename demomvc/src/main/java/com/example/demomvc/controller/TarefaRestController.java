// esse controller serve pras requisições retornarem valores limpos ao invés de um html
package com.example.demomvc.controller;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demomvc.entity.Tarefa;
import com.example.demomvc.service.TarefaService;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaRestController {

    private final TarefaService service;

    public TarefaRestController(TarefaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarefa> listar() {
        return service.buscaTodos();
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Tarefa adicionar(@RequestBody Tarefa tarefa) {
        service.salvar(tarefa);
        return tarefa;
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa dados) {
        Tarefa existente = service.buscarPorId(id);

        existente.setNome(dados.getNome());
        existente.setDataEntrega(dados.getDataEntrega());
        existente.setResponsavel(dados.getResponsavel());

        service.editar(existente);
        return existente;
    }

    @DeleteMapping("/{id}")
    public String remover(@PathVariable Long id) {
        service.excluir(id);
        return "Tarefa removida com sucesso";
    }
}