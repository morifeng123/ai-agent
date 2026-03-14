# AI Agent 项目

## 项目介绍

## 技术栈

- **框架**: Spring Boot 3.5.11
- **语言**: Java 21
- **依赖**:
  - spring-boot-starter-web
  - lombok
  - hutool-all
  - knife4j-openapi3-jakarta-spring-boot-starter (API文档)
  - spring-boot-starter-test

## 项目结构

```

```

## 快速开始

### 环境要求

- JDK 21 或更高版本
- Maven 3.6 或更高版本

### 构建与运行

1. **克隆项目**

```bash
git clone <https://github.com/morifeng123/ai-agent.git>
cd ai-agent
```

2. **构建项目**

```bash
# 使用Maven构建
mvn clean package

# 或使用Maven wrapper
./mvnw clean package
```

### 访问API文档

项目集成了 Knife4j，可以通过以下地址访问API文档：

```
http://localhost:8123/doc.html
```

## 开发指南

- [AI大模型接入](doc/guide/1-guide.md)
