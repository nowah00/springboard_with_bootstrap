package springboard.mappers;

import com.ssg.springboard.domain.Criteria;
import com.ssg.springboard.domain.ReplyVO;
import com.ssg.springboard.mappers.ReplyMapper;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(SpringExtension.class)
@ContextConfiguration("file:src/main/webapp/WEB-INF/spring/root-context.xml")
@Log4j2
public class ReplyMapperTests {

    @Autowired(required = false)
    ReplyMapper replyMapper;

    @Test
    public void testInsert() {
        long bno = 1525L;
        for (int i = 0; i < 20; i++) {
            ReplyVO replyVO = ReplyVO.builder()
                    .bno(bno)
                    .replyText("test reply.." + i)
                    .replyer("khw")
                    .build();
            replyMapper.insert(replyVO);
        }
    }

    @Test
    public void testSelectOne() {
        long rno = 1L;
        ReplyVO replyVO = replyMapper.selectOne(rno);
        log.info(replyVO);
    }

    @Test
    public void testDelete() {
        long rno = 19L;
        replyMapper.deleteOne(rno);
    }

    @Test
    public void testUpdate() {
        ReplyVO replyVO = ReplyVO.builder()
                .rno(1L)
                .replyText("test update reply..")
                .updateDate(LocalDateTime.now())
                .build();
        replyMapper.updateOne(replyVO);
    }

    @Test
    public void testGetReplyList() {
        Criteria cri = new Criteria();
        replyMapper.getReplyList(cri, 1525L).forEach(replyVO -> log.info(replyVO));
    }


}
