package controllers;

import models.Aluno;
import models.Turma;
import play.mvc.Controller;

import java.util.List;

public class Alunos extends Controller {

    public static void form() {
        List<Turma> turmas = Turma.findAll();
        render(turmas);
    }

    public static void salvar(Aluno aluno) {

        if (aluno.nome == null || aluno.nome.trim().isEmpty()) {
            flash.error("O nome do aluno está vazio!");
            form();
        }

        if (aluno.matricula < 0) {
            flash.error("A matricula do aluno deve ser maior que zero!");
            form();
        }

        Aluno aluno1 = Aluno.find("lower(nome) like ?1 and turma = ?2", aluno.nome.toLowerCase(), aluno.turma).first();

        if (aluno1 != null){
            flash.error("Já existe um aluno com esse nome na turma!");
            form();
        }

        flash.success("Aluno salvo com sucesso");
        aluno.save();
        listar(null);
    }

    public static void listar(String termo) {
        List<Aluno> lista;

        if (termo == null || termo.trim().isEmpty()) {
            lista = Aluno.find("ativo = ?1", true).fetch();
        } else {
            lista = Aluno.find("lower(nome) like ?1 and ativo = ?2", termo.toLowerCase(), true).fetch();
        }

        render(lista);
    }

    public static void editar(Long id) {
        Aluno aluno = Aluno.findById(id);

        if (aluno.ativo) {
            renderTemplate("Alunos/form.html", aluno);
        } else {
            // caso de erro
            flash.error("Aluno não encontrado");
            listar(null);
        }
    }

    public static void remover(Long id) {
        Aluno aluno = Aluno.findById(id);

        if (!aluno.capacitacao) {
            flash.success("Aluno removido com sucesso");
            aluno.ativo = false;
            aluno.save();
        } else {
            flash.error("O aluno possui capacitação, logo não pode ser excluido!");
        }

        listar(null);
    }
}
