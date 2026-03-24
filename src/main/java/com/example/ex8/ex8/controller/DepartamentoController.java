package com.example.ex8.ex8.controller;

import com.example.ex8.ex8.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DepartamentoController {

    @Autowired
    private DepartamentoRepository departamentoRepository;
}
