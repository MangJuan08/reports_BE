package com.microservice.reports.dto;

import com.microservice.reports.entities.Comments;
import com.microservice.reports.entities.Reports;
import com.microservice.reports.entities.Users;
import jakarta.persistence.Column;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ReportsDTO {

    private String report_title;
    private Users users;
    public String emailOfUserReporter;
    public List<Comments> comments;

    private String report_description;
    private String priorita_report;
    private LocalDateTime createdAt;
    private String categoria;
    private String stato_report;
    public List<Comments> getComments() {
        return comments;
    }

    public String getReport_description() {
        return report_description;
    }

    public void setReport_description(String report_description) {
        this.report_description = report_description;
    }

    public String getPriorita_report() {
        return priorita_report;
    }

    public void setPriorita_report(String priorita_report) {
        this.priorita_report = priorita_report;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getStato_report() {
        return stato_report;
    }

    public void setStato_report(String stato_report) {
        this.stato_report = stato_report;
    }

    public void setComments(List<Comments> comments) {
        this.comments = comments;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public String getReport_title() {
        return report_title;
    }

    public void setReport_title(String report_title) {
        this.report_title = report_title;
    }

    public String getEmailOfUserReporter() {
        return emailOfUserReporter;
    }

    public void setEmailOfUserReporter(String emailOfUserReporter) {
        this.emailOfUserReporter = emailOfUserReporter;
    }
}
