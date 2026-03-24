package com.example.ex8.ex8.controller;

import com.example.ex8.ex8.entity.Departamento;
import com.example.ex8.ex8.repository.DepartamentoRepository;
import com.example.ex8.ex8.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/departamentos")
public class DepartamentoController {

    //injecao de dependencia
    @Autowired
    private final DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public ResponseEntity<List<Departamento>> findAll(){
        List<Departamento> resquest = departamentoService.findAll();
        return ResponseEntity.ok().body(resquest);
    }

    @PostMapping
    public ResponseEntity<Departamento> save(@RequestBody Departamento departamento){
        Departamento save = departamentoService.save(departamento);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(departamento.getId()).toUri();
        return ResponseEntity.created(uri).body(save);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        departamentoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departamento> findById(@PathVariable Long id){
        return departamentoService.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Departamento> update(@PathVariable Long id, @RequestBody Departamento departamento){
        return ResponseEntity.ok(departamentoService.update(id, departamento));
    }

}
