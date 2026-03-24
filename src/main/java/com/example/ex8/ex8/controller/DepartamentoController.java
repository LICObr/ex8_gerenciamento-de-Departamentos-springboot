package com.example.ex8.ex8.controller;

import com.example.ex8.ex8.entity.Departamento;
import com.example.ex8.ex8.repository.DepartamentoRepository;
import com.example.ex8.ex8.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class DepartamentoController {

    @Autowired
    private DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public List<Departamento> findAll() {
        List<Departamento> departamentos = departamentoService.findAll();
        return ResponseEntity.ok().body(departamentos);;
    }
}
