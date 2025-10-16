package com.microservice.reports.entities;
import jakarta.persistence.*;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name="users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Long id_user;

    @Column(name = "email_user")
    private String emailUser;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "users")
    @ToString.Exclude
    public List<Reports> reports;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "users")
    @ToString.Exclude
    public List<Comments> comments;

    public List<Comments> getComments() {
        return comments;
    }

    public void setComments(List<Comments> comments) {
        this.comments = comments;
    }

    public String getEmailUser() {
        return emailUser;
    }

    public void setEmailUser(String emailUser) {
        this.emailUser = emailUser;
    }

    public Users() {

    }

    public Long getId_user() {
        return id_user;
    }

    public void setId_user(Long id_user) {
        this.id_user = id_user;
    }


    public List<Reports> getReports() {
        return reports;
    }


    public void setReports(List<Reports> reports) {
        this.reports = reports;
    }

}
