package com.microservice.reports.service;

import com.microservice.reports.dto.ReportsDTO;
import com.microservice.reports.entities.Reports;

import java.util.List;
import java.util.Optional;

public interface ReportsService {

    ReportsDTO saveReport(ReportsDTO reports);

    List<Reports> getAllReports();

    ReportsDTO getAReportById(Integer id_report);

    Boolean deleteReport(Integer id_report);
}
