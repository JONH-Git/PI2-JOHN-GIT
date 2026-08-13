package controllers;


import models.Turma;
import play.mvc.Controller;

import java.util.List;

public class Turmas extends Controller {

    public static void form() {
        render();
    }

    public static void salvar(Turma turma) {
        turma.save();
        listar();
    }

    public static void listar() {
        List<Turma> lista = Turma.findAll();
        render(lista);
    }

    public static void remover(Long id) {
        Turma turma = Turma.findById(id);
        turma.delete();
        listar();
    }
}
