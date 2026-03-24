package com.example.ex8.ex8.service;

import com.example.ex8.ex8.entity.Departamento;
import com.example.ex8.ex8.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    //injetar
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    //listar
    public List<Departamento> findAll(){
        return departamentoRepository.findAll();
    }

    //criar
    public Departamento save(Departamento departamento){
        return departamentoRepository.save(departamento);
    }

    //deletar
    public void delete(Long id){
        departamentoRepository.deleteById(id);
    }

    //buscar por id
    public Optional<Departamento> buscar(Long id){
        return departamentoRepository.findById(id);
    }

    //atualizar
    public Departamento update(Long id, Departamento departamento){
        departamento.setId(id);
        return departamentoRepository.save(departamento);
    }

}
