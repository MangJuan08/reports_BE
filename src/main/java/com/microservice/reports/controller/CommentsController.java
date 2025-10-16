package com.microservice.reports.controller;


import com.microservice.reports.dto.CommentsDTO;
import com.microservice.reports.entities.Comments;
import com.microservice.reports.service.CommentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "http://localhost:4200")
public class CommentsController {

    @Autowired
    private final CommentsService commentsService;

    public CommentsController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    @GetMapping("/getAllComments")
    public ResponseEntity<List<Comments>> getAllComments() {
        return new ResponseEntity<List<Comments>>(commentsService.getAllComments(), HttpStatus.OK);
    }

    @GetMapping("/getCommentsInAReport/{id_report}")
    public ResponseEntity<List<Comments>> getOrder(@PathVariable Integer id_report) {
        return new ResponseEntity<List<Comments>>(commentsService.getAllCommentsByReportId(id_report), HttpStatus.OK);
    }

    @PostMapping("/addComment")
    public ResponseEntity<Boolean> addComment(@RequestBody CommentsDTO commentsDTO) {
        Boolean res = commentsService.addComments(commentsDTO);
        return new ResponseEntity<Boolean>(res,HttpStatus.OK);
        /*Boolean res = orderService.addOrder(orders);
        return new ResponseEntity<Boolean>(res,HttpStatus.OK);*/
    }
}
