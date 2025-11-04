package com.ssg.springboard.controller.sample;

import com.ssg.springboard.domain.sample.SampleDTO;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@Log4j2
@RequestMapping(value = "/sample")
public class SampleController {
    // 1. URL: /basic get 방식으로 요청 구현
    @GetMapping("/basic")
    public void getBasic() {
        log.info("basic 요청");
    }

    // 2. URL: /ex1 get 방식으로 name 과 age 를 전달하여 로그 메시지로 출력 (조건 : 파라미터 age 기본값 20으로 설정)
    @GetMapping("/ex1")
    public void getEx1(@RequestParam(name = "name") String name,
                       @RequestParam(value = "age", required = false, defaultValue = "20") int age) {
        log.info("name : " + name);
        log.info("age : " + age);
    }

    // 3. URL: /ex2Bean SampleDTOList 받아서 해당 list 로그 출력
    @GetMapping("ex2Bean")
    public void getEx2Bean(List<SampleDTO> sampleDTOList) {
        log.info(sampleDTOList);
    }
}
