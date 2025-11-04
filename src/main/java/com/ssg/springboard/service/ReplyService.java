package com.ssg.springboard.service;

import com.ssg.springboard.domain.Criteria;
import com.ssg.springboard.domain.ReplyVO;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ReplyService {

    Long register (ReplyVO replyVO);

    List<ReplyVO> findList(@Param("cri") Criteria cri,@Param("bno") Long bno);

    ReplyVO findByBno(Long bno);

    int modify (ReplyVO replyVO);

    int remove (Long bno);
}
