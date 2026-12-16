package com.adas.escola.service;

import com.adas.escola.model.Aluno;
import com.adas.escola.respository.AlunoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> findAll() {
        return this.alunoRepository.findAll();
    }

    public Aluno findById(Integer id) {
        Aluno alunoFiltrado = this.alunoRepository.findById(id).orElse(null);
        if (alunoFiltrado == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado com o id " + id);
        }
        return alunoFiltrado;
    }

    public Aluno save(Aluno aluno, Integer id) {
        if (aluno.getName().isEmpty() || aluno.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faltou enviar valor para o parametro 'name'");
        }

        Aluno alunoValidar = this.findById(id);

        return this.alunoRepository.save(aluno);
    }

    public Aluno delete(Integer id){

        Aluno alunoExclusao = this.findById(id);
        this.alunoRepository.delete((alunoExclusao));
        return alunoExclusao;

    }

    public Aluno updateAverage(List<Double> notas, Integer id){
      Aluno aluno = this.findById(id);

      if (notas.size() !=4){
          throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantidade de notas diferente de 4");
      }
      Double media = 0.0;
      for (double nota : notas){
          media += nota;
      }
      media = media /4;

      //Descobrir se o aluno esta aprovado ou não
      Boolean estaAprovado = false;
      if(media >=7) {
          estaAprovado = true;
      }

      //Atualizar o Aluno para ser salvo no banco
      aluno.setAverage(media);
      aluno.setStatus(estaAprovado);

      //Salvar o Aluno no banco e retrnar esse registro
      return this.alunoRepository.save(aluno);
    }
}