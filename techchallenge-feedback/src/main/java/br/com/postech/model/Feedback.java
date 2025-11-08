package br.com.postech.feedback.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import java.time.LocalDateTime;

@Entity
public class Feedback extends PanacheEntity {

    public String idAluno;
    public String idAula;
    public int nota;
    public String comentario;
    public boolean urgente;
    public LocalDateTime dataFeedback;

    public Feedback() {
        this.dataFeedback = LocalDateTime.now();
    }
}