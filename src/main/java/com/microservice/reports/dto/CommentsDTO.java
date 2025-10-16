package com.microservice.reports.dto;

public class CommentsDTO {

    private String comment_description;
    private String email_utente;
    private Integer fk_idreport;
    public String getComment_description() {
        return comment_description;
    }

    public void setComment_description(String comment_description) {
        this.comment_description = comment_description;
    }

    public Integer getFk_idreport() {
        return fk_idreport;
    }

    public void setFk_idreport(Integer fk_idreport) {
        this.fk_idreport = fk_idreport;
    }

    public String getEmail_utente() {
        return email_utente;
    }

    public void setEmail_utente(String email_utente) {
        this.email_utente = email_utente;
    }


}
