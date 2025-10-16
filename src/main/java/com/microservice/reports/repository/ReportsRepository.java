package com.microservice.reports.repository;

import com.microservice.reports.entities.Comments;
import com.microservice.reports.entities.Reports;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface ReportsRepository extends JpaRepository<Reports, Integer> {

    Reports save(Reports reports);
        List<Reports> findAll();

       Optional<Reports> findById(Integer id_report);

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM reports WHERE id_report = :id_report", nativeQuery = true)
    void deleteReportById(@Param("id_report") Integer id_report);

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO reports (categoria, created_at, priorita_report, report_description,report_title,stato_report, fk_iduser) VALUES (:categoria,NOW(), :priorita_report, :report_description,:report_title, :stato_report,:fk_iduser)", nativeQuery = true)
    void addReport(@Param("categoria") String categoria,@Param("priorita_report") String priorita_report,@Param("report_description") String report_description,@Param("report_title") String report_title,@Param("stato_report") String stato_report, @Param("fk_iduser") Long fk_iduser);

}
