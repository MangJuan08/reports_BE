package com.microservice.reports.service_implementation;

import com.microservice.reports.dto.ReportsDTO;
import com.microservice.reports.entities.Comments;
import com.microservice.reports.entities.Reports;
import com.microservice.reports.entities.Users;
import com.microservice.reports.repository.CommentsRepository;
import com.microservice.reports.repository.ReportsRepository;
import com.microservice.reports.repository.UsersRepository;
import com.microservice.reports.service.ReportsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ReportsServiceImplementation implements ReportsService {

    @Autowired
    private final ReportsRepository reportsRepository;

    @Autowired
    private final CommentsRepository commentsRepository;

    @Autowired
    private final UsersRepository usersRepository;

    public ReportsServiceImplementation(ReportsRepository reportsRepository, CommentsRepository commentsRepository, UsersRepository usersRepository) {
        this.reportsRepository = reportsRepository;
        this.commentsRepository = commentsRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public ReportsDTO saveReport(ReportsDTO reports) {
        /* @Query(value = "INSERT INTO comments (categoria, created_at, priorita_report, report_description,stato_report, fk_iduser) VALUES (:categoira,NOW(), :priorita_report, :report_description, :stato_report,:fk_iduser)", nativeQuery = true)
    void addReport(@Param("categoria") String categoria,@Param("priorita_report") String priorita_report,@Param("report_description") String report_description,@Param("stato_report") String stato_report, @Param("fk_iduser") Long fk_iduser);
*/
        Users res = usersRepository.findByEmailUser(reports.getEmailOfUserReporter());
        res.getId_user();
        if(res!= null) {
            reportsRepository.addReport(reports.getCategoria(),reports.getPriorita_report(),reports.getReport_description(),reports.getReport_title(),reports.getStato_report(),res.getId_user());
            return null;
        }
        return null;


    }

    @Override
    public List<Reports> getAllReports() {
        List<Reports> reportsList = reportsRepository.findAll();;

        return reportsList;
    }

    @Override
    public ReportsDTO getAReportById(Integer id_report) {
        Optional<Reports> rep = reportsRepository.findById(id_report);
        List<Comments> commentsRes = commentsRepository.getCommentsByReportId(id_report);
        ReportsDTO reportsDTO = new ReportsDTO();
        reportsDTO.setEmailOfUserReporter(rep.get().getUsers().getEmailUser()); // email of user who created the report
        reportsDTO.setReport_title(rep.get().getReport_title());
        reportsDTO.setComments(commentsRes);
        reportsDTO.setReport_description(rep.get().getReport_description());
        reportsDTO.setPriorita_report(rep.get().getPriorita_report());
        reportsDTO.setCreatedAt(rep.get().getCreatedAt());
        reportsDTO.setCategoria(rep.get().getCategoria());
        reportsDTO.setStato_report(rep.get().getStato_report());

        return reportsDTO;
    }

    @Override
    public Boolean deleteReport(Integer id_report) {
        commentsRepository.deleteAllCommentsInAReport(id_report);
        reportsRepository.deleteReportById(id_report);
        Optional<Reports> rep = reportsRepository.findById(id_report);
        if(rep.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}
