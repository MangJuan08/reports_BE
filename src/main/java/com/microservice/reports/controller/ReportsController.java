package com.microservice.reports.controller;


import com.microservice.reports.dto.ReportsDTO;
import com.microservice.reports.entities.Reports;
import com.microservice.reports.service.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:4200")
public class ReportsController {

    @Autowired
    private final ReportsService reportsService;

    public ReportsController(ReportsService reportsService) {
        this.reportsService = reportsService;
    }


    @GetMapping("/getAllReports")
    public ResponseEntity<List<Reports>> getAllReports() {
        return new ResponseEntity<List<Reports>>(reportsService.getAllReports(), HttpStatus.OK);
    }

    @GetMapping("/getAReportById/{id_report}")
    public ResponseEntity<ReportsDTO> getAReport(@PathVariable Integer id_report) {
        return new ResponseEntity<ReportsDTO>(reportsService.getAReportById(id_report), HttpStatus.OK);
    }

    @GetMapping("/deleteReport/{id_report}")
    public ResponseEntity<Boolean> deleteReport(@PathVariable Integer id_report) {
        return new ResponseEntity<Boolean>(reportsService.deleteReport(id_report), HttpStatus.OK);
    }


    @PostMapping("/addReport")
    public ResponseEntity<ReportsDTO> addReport(@RequestBody ReportsDTO reports) {
        return new ResponseEntity<ReportsDTO>(reportsService.saveReport(reports), HttpStatus.OK);
    }

}
