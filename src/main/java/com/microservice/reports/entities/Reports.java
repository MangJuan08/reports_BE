package com.microservice.reports.entities;



import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name="reports")
public class Reports {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_report")
    private Long id_report;

    @Column(name = "report_title")
    private String report_title;

    @Column(name = "report_description")
    private String report_description;


    @Column(name = "priorita_report")
    private String priorita_report;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "categoria")
    private String categoria;

    @Column(name = "stato_report")
    private String stato_report;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "reports")
    @ToString.Exclude
    public List<Comments> comments;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_iduser")
    @JsonIgnore
    private Users users;

    public String getStato_report() {
        return stato_report;
    }

    public void setStato_report(String stato_report) {
        this.stato_report = stato_report;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Reports() {

    }

    public Long getId_report() {
        return id_report;
    }

    public void setId_report(Long id_report) {
        this.id_report = id_report;
    }

    public List<Comments> getComments() {
        return comments;
    }

    public void setComments(List<Comments> comments) {
        this.comments = comments;
    }

    public String getPriorita_report() {
        return priorita_report;
    }

    public void setPriorita_report(String priorita_report) {
        this.priorita_report = priorita_report;
    }

    public String getReport_description() {
        return report_description;
    }

    public void setReport_description(String report_description) {
        this.report_description = report_description;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getReport_title() {
        return report_title;
    }

    public void setReport_title(String report_title) {
        this.report_title = report_title;
    }
}
