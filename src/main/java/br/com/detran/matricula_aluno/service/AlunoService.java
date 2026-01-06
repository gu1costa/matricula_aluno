package br.com.detran.matricula_aluno.service;

import br.com.detran.matricula_aluno.model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoService {
    private List<Aluno> alunos = new ArrayList<>();
    private int nextId = 1;

    public Aluno adicionarAluno(String nome, String email, double media) {
        Aluno aluno = new Aluno(nextId++, nome, email, media);
        alunos.add(aluno);
        return aluno;
    }

    public List<Aluno> listarAlunos() {
        return alunos;
    }
}
