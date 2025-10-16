package com.microservice.reports.service;

import com.microservice.reports.dto.CommentsDTO;
import com.microservice.reports.entities.Comments;

import java.util.List;

public interface CommentsService {

    List<Comments> getAllComments();


    List<Comments> getAllCommentsByReportId(Integer reportId);

    Boolean addComments(CommentsDTO commentsDTO);
}
