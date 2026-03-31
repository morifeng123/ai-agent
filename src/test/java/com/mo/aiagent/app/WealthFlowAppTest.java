package com.mo.aiagent.app;

import cn.hutool.core.lang.UUID;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class WealthFlowAppTest {

    @Resource
    private WealthFlowApp wealthFlowApp;

    @Test
    void doChat() {

        String chatId = UUID.randomUUID().toString();

        // 第一轮
        String message = "你好，我是枫";
        String answer = wealthFlowApp.doChat(message, chatId);

        // 第二轮
//        message = "我想知道黄金投资";
//        answer = wealthFlowApp.doChat(message, chatId);
//        Assertions.assertNotNull(answer);
//
//        // 第三轮
//        message = "我想投资什么？刚跟你说过，帮我回忆一下";
//        answer = wealthFlowApp.doChat(message, chatId);
//        Assertions.assertNotNull(answer);

    }

    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();

        String message = "你好，我是枫。我想买一些黄金";
        WealthFlowApp.WealthReport wealthReport = wealthFlowApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(wealthReport);
    }

    @Test
    void doChatWithRag() {
        String chatId = UUID.randomUUID().toString();

        String message = "现在金价处于相对高位，还能进场吗？";
        wealthFlowApp.doChatWithRag(message, chatId);

    }

    @Test
    void doChatWithTool() {



    }

    @Test
    void doChatWithMcp() {

        String chatId = UUID.randomUUID().toString();

        String message = "请搜索黄金的最合适的图片";
        wealthFlowApp.doChatWithMcp(message, chatId);

    }

}