package com.mo.aiagent.agent;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class WealthFlowManusTest {

    @Resource
    private WealthFlowManus wealthFlowManus;

    @Test
    void run() {
        String userPrompt = """  
                我想投资黄金，  
                并结合一些网络图片，制定一份详细的投资计划，  
                并以 PDF 格式输出""";
        String answer = wealthFlowManus.run(userPrompt);
        Assertions.assertNotNull(answer);
    }

}