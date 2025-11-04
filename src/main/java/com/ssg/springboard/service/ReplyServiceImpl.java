package com.ssg.springboard.service;

import com.ssg.springboard.domain.Criteria;
import com.ssg.springboard.domain.ReplyVO;
import com.ssg.springboard.mappers.ReplyMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Log4j2
@RequiredArgsConstructor
public class ReplyServiceImpl implements ReplyService {

    private final ReplyMapper replyMapper;

    public Long register (ReplyVO replyVO) {
        return replyMapper.insert(replyVO);
    }

    public List<ReplyVO> findList(@Param("cri") Criteria cri,
                                  @Param("bno") Long bno) {
        return replyMapper.getReplyList(cri, bno);
    }

    public ReplyVO findByBno(Long bno) {
        return replyMapper.selectOne(bno);
    }

    public int modify (ReplyVO replyVO) {
        return replyMapper.updateOne(replyVO);
    }

    public int remove (Long bno) {
        return replyMapper.deleteOne(bno);
    }

}
