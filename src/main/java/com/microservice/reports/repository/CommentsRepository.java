package com.microservice.reports.repository;

import com.microservice.reports.entities.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface CommentsRepository extends JpaRepository<Comments, Integer> {

    List<Comments> findAll();


    //get all comments by report id
    @Transactional
    @Modifying
    @Query(value="SELECT * FROM  comments c where c.fk_idreport = :fk_idreport", nativeQuery = true)
    List<Comments> getCommentsByReportId(@Param("fk_idreport") Integer report_id);

    // get all comments using report id and user id as parameters in the query
    @Transactional
    @Modifying
    @Query(value="SELECT * FROM  comments c where c.fk_idreport = :fk_idreport and c.fk_iduser = :fk_iduser", nativeQuery = true)
    List<Comments> getCommentsByReportIdAndByUserId(@Param("fk_idreport") Integer report_id, @Param("fk_iduser") Integer id_user);

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO comments (comment_description,  fk_idreport, email_utente, created_at,fk_iduser) VALUES (:comment_description,:fk_idreport, :email_utente, NOW(), :fk_iduser)", nativeQuery = true)
    void addComment(@Param("comment_description") String comment_description, @Param("fk_idreport") Integer fk_idreport, @Param("email_utente") String email_utente,@Param("fk_iduser") Long fk_iduser);


    @Transactional
    @Modifying
    @Query(value = "DELETE FROM comments WHERE fk_idreport = :id_report", nativeQuery = true)
    void deleteAllCommentsInAReport(@Param("id_report") Integer id_report);
}
