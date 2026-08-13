package models;

import play.db.jpa.Model;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity
public class Aluno extends Model {

    public String nome;
    public String email;
    public Integer matricula;
    public boolean ativo;
    public boolean capacitacao;

    public Aluno() {
        this.ativo = true;
    }

    @ManyToOne
    public Turma turma;
}