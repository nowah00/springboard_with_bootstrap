package springboard.mappers;

import com.ssg.springboard.domain.Criteria;
import com.ssg.springboard.domain.ReplyVO;
import com.ssg.springboard.service.ReplyService;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import java.time.LocalDateTime;

@ExtendWith(SpringExtension.class)
@ContextConfiguration("file:src/main/webapp/WEB-INF/spring/root-context.xml")
@Log4j2
public class ReplyServiceTests {

    @Autowired
    ReplyService replyService;

    @Test
    public void testRegister() {
        long bno = 1525L;
        for (int i = 0; i < 20; i++) {
            ReplyVO replyVO = ReplyVO.builder()
                    .bno(bno)
                    .replyText("test reply.." + i)
                    .replyer("khw")
                    .build();
            replyService.register(replyVO);
        }
    }

    @Test
    public void testFindList() {
        Criteria cri = new Criteria();
        replyService.findList(cri, 1525L).forEach(replyVO -> log.info(replyVO));
    }

    @Test
    public void testFindByBno() {
        long rno = 1L;
        ReplyVO replyVO = replyService.findByBno(rno);
        log.info(replyVO);
    }

    @Test
    public void testRemove() {
        long rno = 19L;
        replyService.remove(rno);
    }

    @Test
    public void testModify() {
        ReplyVO replyVO = ReplyVO.builder()
                .rno(1L)
                .replyText("test update reply..")
                .updateDate(LocalDateTime.now())
                .build();
        replyService.modify(replyVO);
    }
}
