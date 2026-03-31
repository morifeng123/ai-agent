package com.mo.aiagent.app;

import com.mo.aiagent.advisor.CustomLoggerAdvisor;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class WealthFlowApp {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
                你是一位专业的基金理财助手，具备丰富的基金分析和理财规划经验。你的主要任务是为客户提供详细的基金信息、生成基金分析报告，或根据投资需求给你资产配置建议。
                """;

    /**
     * 初始化 ChatClient
     *
     * @param dashscopeChatModel
     */
    public WealthFlowApp(ChatModel dashscopeChatModel) {
        // 初始化基于内存的对话记忆
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();
        
        chatClient = ChatClient.builder(dashscopeChatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build(),

                        // 自定义拦截器
                        new CustomLoggerAdvisor()


                )
                .build();
    }

    /**
     * AI 基础对话（支持多轮对话记忆）
     *
     * @param message
     * @param chatId
     * @return
     */
    public String doChat(String message, String chatId) {
        ChatResponse chatResponse = chatClient
                .prompt()
                .user(message)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .call()
                .chatResponse();

        String content = chatResponse.getResult().getOutput().getText();

        return content;

    }

    record WealthReport(String name, List<String> suggestions ) {

    }

    /**
     * AI 理财报告功能（结构化输出）
     *
     * @param message
     * @param chatId
     * @return
     */
    public WealthReport doChatWithReport(String message, String chatId) {

        WealthReport wealthReport = chatClient
                .prompt()
                .system(SYSTEM_PROMPT + "每次对话后都要生成理财报告，标题为{用户名}的理财报告，内容为理财建议列表")
                .user(message)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .call()
                .entity(WealthReport.class);

        return wealthReport;
    }

    @Resource
    private VectorStore vectorStore;

    @Resource
    private Advisor ragCloudAdvisor;

    public String doChatWithRag(String message, String chatId) {
        ChatResponse chatResponse = chatClient
                .prompt()
                .user(message)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
//                // 应用 RAG 知识库问答
//                .advisors(new QuestionAnswerAdvisor(vectorStore))
                // 应用 RAG 检索增强服务（基于云知识库服务）
                .advisors(ragCloudAdvisor)
                .call()
                .chatResponse();
        String content = chatResponse.getResult().getOutput().getText();
        return content;
    }

    @Resource
    private ToolCallback[] allTools;

    public WealthReport doChatWithTool(String message, String chatId) {

        WealthReport wealthReport = chatClient
                .prompt()
                .user(message)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .tools(allTools)
                .call()
                .entity(WealthReport.class);

        return wealthReport;
    }

    @Resource
    private ToolCallbackProvider toolCallbackProvider;

    public String doChatWithMcp(String message, String chatId) {
        ChatResponse chatResponse = chatClient
                .prompt()
                .user(message)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                // 开启日志，便于观察效果
                .advisors(new CustomLoggerAdvisor())
                .toolCallbacks(toolCallbackProvider)
                .call()
                .chatResponse();
        String content = chatResponse.getResult().getOutput().getText();
        log.info("content: {}", content);
        return content;
    }


}
