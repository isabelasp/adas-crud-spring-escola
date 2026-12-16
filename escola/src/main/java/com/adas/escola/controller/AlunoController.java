package com.adas.escola.controller;

import com.adas.escola.model.Aluno;
import com.adas.escola.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public ResponseEntity<List<Aluno>> findAll() {
        return ResponseEntity.ok().body(this.alunoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> findById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Aluno> insert(@RequestBody Aluno aluno) {
        return ResponseEntity.status(201).body(this.alunoService.save(aluno, null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> update(@RequestBody Aluno aluno, @PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.save(aluno, id));
    }

    @PutMapping("/media/{id}")
    public ResponseEntity<Aluno> updateAverage(@RequestBody List<Double> notas, @PathVariable Integer id){
        return ResponseEntity.ok().body(this.alunoService.updateAverage(notas, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Aluno> delete(@PathVariable Integer id){
        return ResponseEntity.ok().body(this.alunoService.delete(id));
    }



}
