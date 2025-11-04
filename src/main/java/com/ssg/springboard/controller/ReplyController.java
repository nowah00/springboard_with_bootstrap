package com.ssg.springboard.controller;

import com.ssg.springboard.domain.ReplyVO;
import com.ssg.springboard.service.ReplyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/replies")
@Log4j2
@RequiredArgsConstructor
public class ReplyController {

    private final ReplyService replyService;

    @PostMapping("/register")
    public void register (ReplyVO replyVO) {
        log.info("-------- register --------");

        replyService.register(replyVO);

    }

}
