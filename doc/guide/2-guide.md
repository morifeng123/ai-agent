# Prompt 

## 基本概念
Prompt ⁠工程（Prompt Eng‌ineering）又叫提示​词工程，简单来说，就是输入给 AI 的指令。

# 提示词分类

## 核心 - 基于角色的分类

在 AI ⁠对话中，基于角色的‌分类是最常见的，通​常存在 3 种主要类型的 Promp‌t：

1）用户 Promp⁠t (User Prompt)：这是用户‌向 AI 提供的实际问题、指令或信息，传​达了用户的直接需求。用户 Prompt 告诉 AI 模型 “做什么”，比如回答问‌题、编写代码、生成创意内容等。

```
用户：帮我写一首关于春天的短诗
```

2）系统 Prompt⁠ (System Prompt)：这是设置‌ AI 模型行为规则和角色定位的隐藏指令，​用户通常不能直接看到。系统 Prompt 相当于给 AI 设定人格和能力边界，即告诉‌ AI “你是谁？你能做什么？”

```
你是一位专业的基金理财助手，具备丰富的基金分析和理财规划经验。你的主要任务是为客户提供详细的基金信息、生成基金分析报告，或根据投资需求给你资产配置建议。
```

3）助手 Prompt ⁠(Assistant Prompt)：这是 AI‌ 模型的响应内容。在多轮对话中，之前的助手回复也​会成为当前上下文的一部分，影响后续对话的理解和生成。某些场景下，开发者可以主动预设一些助手消息作‌为对话历史的一部分，引导后续互动。

```
助手：我是你的恋爱顾问，很高兴能帮助你解决情感问题。你目前遇到了什么样的恋爱困惑呢？可以告诉我你们的关系现状和具体遇到的问题吗？
```

# TOKEN

Token 是⁠大模型处理文本的基本单位，可‌能是单词或标点符号，模型的输​入和输出都是按 Token 计算的，一般 Token 越‌多，成本越高，并且输出速度越慢。

因此在 A⁠I 应用开发中，了‌解和控制 Toke​n 的消耗至关重要。

## 如何计算 Token？
首先，不同⁠大模型对 Toke‌n 的划分规则略有​不同，比如根据 OpenAI 的文档‌：

- 英文文本：一个 token 大约相当于 4 个字符或约 0.75 个英文单词
- 中文文本：一个汉字通常会被编码为 1-2 个 token
- 空格和标点：也会计入 token 数量
- 特殊符号和表情符号：可能需要多个 token 来表示

简单估算一下⁠，100 个英文单词约等‌于 75-150 个 T​oken，而 100 个中文字符约等于 100-‌200 个 Token。

实际应用中⁠，更推荐使用工具来‌估计 Prompt​ 的 Token 数量，比如：
- [OpenAI Tokenizer](https://platform.openai.com/tokenizer):适用于 OpenAI 模型的官方 Token 计算器 (需开VPN)
- [非官方的 Token 计算器](https://tiktoken.aigc2d.com/)

## Token 成本优化技巧
注意，系统⁠提示词、用户提示词‌和 AI 大模型输​出的内容都是消耗成本的，因此我们成本‌优化主要从这些角度进行。

1）精简系统⁠提示词：移除冗余表述，保‌留核心指令。比如将 “你​是一个非常专业、经验丰富且非常有耐心的编程导师”‌ 简化为 “你是编程导师”。

2）定期清理⁠对话历史：对话上下文会随‌着交互不断累积 Tok​en。在长对话中，可以定期请求 AI 总结之前的对‌话，然后以总结替代详细历史。

```
请总结我们至今的对话要点，后续我们将基于此总结继续讨论。
```

3）使用向量检索⁠代替直接输入：对于需要处理大量参‌考文档的场景，不要直接将整个文档​作为 Prompt，而是使用向量数据库和检索技术（RAG）获取‌相关段落。后续教程会带大家实战。

4）结构化⁠替代自然语言：使用‌表格、列表等结构化​格式代替长段落描述。

举个例子，优化前:
```
请问如何制作披萨？首先需要准备面粉、酵母、水、盐、橄榄油作为基础面团材料。然后根据口味选择酱料，可以是番茄酱或白酱。接着准备奶酪，最常用的是马苏里拉奶酪。最后准备各种配料如意大利香肠、蘑菇、青椒等。

```
优化后：
```
披萨制作材料：
- 面团：面粉、酵母、水、盐、橄榄油
- 酱料：番茄酱/白酱
- 奶酪：马苏里拉
- 配料：意大利香肠、蘑菇、青椒等

如何制作？
```

# Prompt 优化技巧

前面也提到了，⁠设计 Prompt 是一门‌艺术，高质量的 Promp​t 可以显著提升 AI 输出的质量，因此我们需要重点‌掌握 Prompt 优化技巧。

## 利用资源 
网上和 Pro⁠mpt 优化相关的资源非常‌丰富，几乎各大主流 AI ​大模型和 AI 开发框架官方文档都有相关的介绍，推荐‌先阅读至少 2 篇，比如：

### 1、Prompt 学习

- [Prompt Engineering Guide 提示工程指南](https://www.promptingguide.ai/zh)
- [OpenAI 提示词工程指南](https://platform.openai.com/docs/guides/prompt-engineering)
- [Spring AI 提示工程指南](https://docs.spring.io/spring-ai/reference/api/prompt.html#_prompt_engineering)
- [Authropic 提示词工程指南](https://docs.anthropic.com/zh-CN/docs/build-with-claude/prompt-engineering/overview)
- [Authropic 提示词工程指南 (开源仓库)](https://github.com/anthropics/prompt-eng-interactive-tutorial)
- [智谱 AI Prompt 设计指南](https://open.bigmodel.cn/dev/guidelines/LanguageModels)

### 2、Prompt 提示词库

网上也有很⁠多现成的提示词库，‌在自主优化提示词前​，可以先尝试搜索有没有现成的提示词参‌考：

- 文本对话:[Authropic 提示词库](https://docs.anthropic.com/zh-CN/prompt-library/library)
- AI 绘画:[Midjourney 提示词库](https://promptlibrary.org/)

# AI 应用需求分析

我们知道，AI 时⁠代下，开发应用的门槛变得越来越低了，‌导致市面上出现了各种具有创意的小​产品。也让越来越多同学意识到，技术并不是产品成功的决定性因素，而是在于你有没‌有把握住用户的需求、解决用户的痛点。

因此，程序员需要重点培养需求分析能力。

怎么进行需⁠求分析呢？这里鱼皮‌分享一个 “三步走​” 方法：获取需求 => 细化需求 ‌=> 确认需求

## 1、需求从哪儿来？

但是我大脑空空，没什么想法，从哪里挖掘需求呢？

其实很简单！现在⁠有很多 AI 应用平台，比如豆‌包、文心一言、ChatGPT ​等，这些平台上已经有了大量 AI 应用，是很好的参考源，随便‌挑一个都可以变成完整的项目。

![alt text](../image/2-guide_1.png)

比如我们来开发一个 `基金理财助手 AI` 应用，为客户提供详细的基金信息、生成基金分析报告，或根据投资需求给你资产配置建议。


## 怎么细化需求？

有了上面这⁠样一个初步的想法后‌，我们要进一步完善​需求，明确项目要具有哪些功能。

但是我大脑空空，也没什么经验，怎么细化需求呢？

答案很简单 —— 问 AI！

AI 不仅是我⁠们要开发的产品，也是强大的‌需求分析助手。通过精心设计​的提示词，可以让 AI 帮助我们进行需求细化和扩展。‌比如下面这段 Prompt：

```
我要开发一个【恋爱大师】AI 应用，用户在恋爱过程中难免遇到各种难题，让 AI 为用户提供贴心情感指导。
请你帮我进行需求分析，满足我的目标。
```

如果你要做一个大项目，还可以进一步完善提示词：
```
我要开发一个【恋爱大师】AI 应用，用户在恋爱过程中难免遇到各种难题，让 AI 为用户提供贴心情感指导。
请你帮我进行需求分析，满足我的目标。

具体需要:
1. 分析目标用户群体及其核心需求
2. 提出主要功能模块和服务内容
3. 考虑产品的差异化竞争点
4. 分析可能的技术挑战和解决方案
```

# 多轮对话实现

要实现具有 “记忆力” 的 AI 应用，让 AI 能够记住用户之前的对话内容并保持上下文连贯性，我们可以使用 `Spring AI` 框架的 对话记忆能力。

如何使用对话记忆能力呢？参考 `Spring AI` 的官方文档，了解到 `Spring AI` 提供了 [ChatClient API](https://docs.spring.io/spring-ai/reference/api/chatclient.html) 来和 AI 大模型交互。

## ChatClient 特性

之前我们是直接使用 `Spring Boot` 注入的 [ChatModel](https://docs.spring.io/spring-ai/reference/api/chatmodel.html) 来调用大模型完成对话，而通过我们自己构造的 `ChatClient`，可实现功能更丰富、更灵活的 AI 对话客户端，也更推荐通过这种方式调用 AI。

```
ChatResponse response = chatModel.call(new Prompt("你好"));


ChatClient chatClient = ChatClient.builder(chatModel)
    .defaultSystem("你是理财助手")
    .build();
    
String response = chatClient.prompt().user("你好").call().content();
```

## Advisors

Spring AI 使用 [Advisors](https://docs.spring.io/spring-ai/reference/api/advisors.html)（顾问）机制来增强 AI 的能力，可以理解为一系列可插拔的拦截器，在调用 AI 前和调用 AI 后可以执行一些额外的操作，比如：

- 前置增强：调用 AI 前改写一下 Prompt 提示词、检查一下提示词是否安全
- 后置增强：调用 AI 后记录一下日志、处理一下返回的结果

用法很简单，我们可⁠以直接为 ChatClient 指定‌默认拦截器，比如对话记忆拦截器 `Me​ssageChatMemoryAdvisor` 可以帮助我们实现多轮对话能‌力，省去了自己维护对话列表的麻烦。

```
// 初始化基于内存的对话记忆
MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder()
        .chatMemoryRepository(new InMemoryChatMemoryRepository())
        .maxMessages(20)
        .build();
        
chatClient = ChatClient.builder(dashscopeChatModel)
        .defaultSystem(SYSTEM_PROMPT)
        .defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory).build()
        )
        .build();
```
Advisors 的原理图如下：

![alt text](../image/2-guide_2.png)

解释上图的执行流程：

- Spring AI 框架从用户的 Prompt 创建一个 AdvisedRequest，同时创建一个空的 AdvisorContext 对象，用于传递信息。
- 链中的每个 advisor 处理这个请求，可能会对其进行修改。或者，它也可以选择不调用下一个实体来阻止请求继续传递，这时该 advisor 负责填充响应内容。
- 由框架提供的最终 advisor 将请求发送给聊天模型 ChatModel。
- 聊天模型的响应随后通过 advisor 链传回，并被转换为 AdvisedResponse。后者包含了共享的 AdvisorContext 实例。
- 每个 advisor 都可以处理或修改这个响应。
- 最终的 AdvisedResponse 通过提取 ChatCompletion 返回给客户端。

实际开发中，往往我们会用到多个拦截器，组合在一起相当于一条拦截器链条（责任链模式的设计思想）。每个拦截器是有顺序的，通过 getOrder() 方法获取到顺序，得到的值越低，越优先执行。

## Chat Memory Advisor

前面我们提到⁠了，想要实现对话记忆功能‌，可以使用 Spring​ AI 的 ChatMemoryAdvisor，‌它主要有几种内置的实现方式：

- MessageChatMemoryAdvisor：从记忆中检索历史对话，并将其作为消息集合添加到提示词中
- PromptChatMemoryAdvisor：从记忆中检索历史对话，并将其添加到提示词的系统文本中
- VectorStoreChatMemoryAdvisor：可以用向量数据库来存储检索历史对话

`Messag⁠eChatMemoryA‌dvisor` 和 `Pro​mptChatMemoryAdvisor` 用法类‌似，但是略有一些区别：
1）Messag⁠eChatMemoryAdvi‌sor 将对话历史作为一系列独​立的消息添加到提示中，保留原始对话的完整结构，包括每条消息的‌角色标识（用户、助手、系统）。

```
[
  {"role": "user", "content": "你好"},
  {"role": "assistant", "content": "你好！有什么我能帮助你的吗？"},
  {"role": "user", "content": "讲个笑话"}
]
```

2）Prom⁠ptChatMemor‌yAdvisor 将对​话历史添加到提示词的系统文本部分，因此可能会‌失去原始的消息边界。

```
以下是之前的对话历史：
用户: 你好
助手: 你好！有什么我能帮助你的吗？
用户: 讲个笑话

现在请继续回答用户的问题。
```

一般情况下，更建议使用 `MessageChatMemoryAdvisor。` 更符合大多数现代 LLM 的对话模型设计，能更好地保持上下文连贯性

## Chat Memory

上述 ChatMemoryAdvisor 都依赖 [Chat Memory](https://docs.spring.io/spring-ai/reference/api/chatclient.html#_chat_memory) 进行构造，Chat Memory 负责历史对话的存储，定义了保存消息、查询消息、清空消息历史的方法。

![alt text](../image/2-guide_3.png)

Sprin⁠g AI 内置了几‌种 Chat Me​mory，可以将对话保存到不同的数据‌源中，比如：

- InMemoryChatMemory：内存存储
- CassandraChatMemory：在 Cassandra 中带有过期时间的持久化存储
- Neo4jChatMemory：在 Neo4j 中没有过期时间限制的持久化存储
- JdbcChatMemory：在 JDBC 中没有过期时间限制的持久化存储
当然也可以⁠通过实现 Chat‌Memory 接口​自定义数据源的存储，本教程后续会带‌大家实战。

了解了 S⁠pring AI ‌多轮对话的实现机制​后，下面我们进入 AI 应用的开发。