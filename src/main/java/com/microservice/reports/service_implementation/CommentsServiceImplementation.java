package com.microservice.reports.service_implementation;

import com.microservice.reports.dto.CommentsDTO;
import com.microservice.reports.entities.Comments;
import com.microservice.reports.entities.Users;
import com.microservice.reports.repository.CommentsRepository;
import com.microservice.reports.repository.UsersRepository;
import com.microservice.reports.service.CommentsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CommentsServiceImplementation implements CommentsService {
    @Autowired
    private final CommentsRepository commentsRepository;

    @Autowired
    private final UsersRepository usersRepository;

    public CommentsServiceImplementation(CommentsRepository commentsRepository, UsersRepository usersRepository) {
        this.commentsRepository = commentsRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public List<Comments> getAllComments() {
        List<Comments> commentsList = commentsRepository.findAll();
        return commentsList;
    }

    @Override
    public List<Comments> getAllCommentsByReportId(Integer reportId) {

        List<Comments> res = commentsRepository.getCommentsByReportId(reportId);
        return res;
    }

    @Override
    public Boolean addComments(CommentsDTO commentsDTO) {

            Users res = usersRepository.findByEmailUser(commentsDTO.getEmail_utente());
            res.getId_user();
            if(res!= null) {
                commentsRepository.addComment(commentsDTO.getComment_description(),commentsDTO.getFk_idreport(),commentsDTO.getEmail_utente(), res.getId_user());
                return true;
            } else {
                return false;
            }




    }
}
