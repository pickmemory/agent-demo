# 医疗咨询智能体后端服务

基于 Spring AI 的可插拔式 Java 后端服务，为医疗咨询智能体提供核心能力支撑。

## 技术栈

- **框架**: Spring Boot 3.3+
- **AI**: Spring AI 1.0+
- **插件**: PF4J (Plugin Framework for Java)
- **数据库**: PostgreSQL + Redis
- **监控**: Prometheus + Grafana
- **容器**: Docker + Kubernetes

## 项目结构

```
consulting-agent/
├── agent-core/              # 核心模块
│   ├── chat/                # 对话服务
│   ├── skill/               # Skill 引擎
│   ├── mcp/                 # MCP 连接器
│   ├── plugin/              # 插件管理
│   └── config/              # 配置中心
├── agent-api/               # API 接口模块
│   ├── controller/          # REST 控制器
│   ├── dto/                 # 数据传输对象
│   └── exception/           # 异常处理
├── agent-plugins/           # 插件模块
│   ├── skill-hospital/      # 医院信息 Skill
│   ├── skill-doctor/        # 医生信息 Skill
│   ├── skill-bill/          # 缴费查询 Skill
│   ├── skill-report/        # 检验报告 Skill
│   ├── skill-record/        # 病历查询 Skill
│   ├── skill-points/        # 积分管理 Skill
│   ├── skill-archives/      # 健康档案 Skill
│   └── skill-queue/         # 排队叫号 Skill
├── agent-security/          # 安全合规模块
│   ├── desensitize/         # 数据脱敏
│   └── audit/               # 审计日志
├── agent-observability/     # 可观测性模块
│   ├── metrics/             # Prometheus 指标
│   └── tracing/             # 链路追踪
├── agent-starter/           # 启动模块
├── deploy/                  # 部署配置
│   ├── kubernetes/          # K8s 配置
│   └── grafana/             # Grafana 配置
├── docker-compose.yml       # Docker Compose 配置
├── Dockerfile               # Docker 构建文件
└── pom.xml                  # Maven 父 POM
```

## 快速开始

### 前置要求

- JDK 17+
- Maven 3.8+
- Docker & Docker Compose
- PostgreSQL 15+
- Redis 7+

### 本地开发

1. **克隆项目**
```bash
cd /home/heyi/agent-project/consulting-agent
```

2. **配置环境变量**
```bash
export DB_HOST=localhost
export DB_USER=postgres
export DB_PASSWORD=postgres
export REDIS_HOST=localhost
export OPENAI_API_KEY=your-openai-api-key
export API_KEY=your-api-key
```

3. **启动依赖服务**
```bash
docker-compose up -d postgres redis
```

4. **构建项目**
```bash
mvn clean install -DskipTests
```

5. **运行应用**
```bash
cd agent-starter
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Docker 部署

1. **构建并启动所有服务**
```bash
docker-compose up -d
```

2. **查看日志**
```bash
docker-compose logs -f consulting-agent
```

3. **停止服务**
```bash
docker-compose down
```

### Kubernetes 部署

1. **创建命名空间**
```bash
kubectl create namespace consulting-agent
```

2. **应用配置**
```bash
kubectl apply -f deploy/kubernetes/configmap.yml -n consulting-agent
kubectl apply -f deploy/kubernetes/deployment.yml -n consulting-agent
```

3. **验证部署**
```bash
kubectl get pods -n consulting-agent
kubectl get services -n consulting-agent
```

## API 接口

### 对话接口

```bash
# 同步对话
POST /api/v1/chat/completions
Content-Type: application/json
X-API-Key: your-api-key

{
  "conversationId": "optional-conversation-id",
  "message": "你好，我想查询我的检验报告"
}

# 流式对话 (SSE)
POST /api/v1/chat/completions/stream
Content-Type: application/json
X-API-Key: your-api-key

{
  "conversationId": "optional-conversation-id",
  "message": "帮我查一下排队进度"
}
```

### Skill 管理

```bash
# 获取所有 Skills
GET /api/v1/skills

# 获取 Skill 详情
GET /api/v1/skills/{name}

# 执行 Skill
POST /api/v1/skills/{name}/execute
Content-Type: application/json

{
  "patientId": "P001"
}
```

### 患者相关

```bash
# 缴费查询
GET /api/v1/patients/{id}/bills

# 检验报告
GET /api/v1/patients/{id}/reports?type=lab

# 病历查询
GET /api/v1/patients/{id}/records

# 积分查询
GET /api/v1/patients/{id}/points

# 健康档案
GET /api/v1/patients/{id}/files

# 排队叫号
GET /api/v1/patients/{id}/queue
```

### 医院相关

```bash
# 医院列表
GET /api/v1/hospitals

# 医院详情
GET /api/v1/hospitals/{id}

# 医生列表
GET /api/v1/doctors?departmentId=D001

# 医生详情
GET /api/v1/doctors/{id}
```

## 监控

### 健康检查

```bash
GET /api/v1/health
```

### Prometheus 指标

```bash
GET /actuator/prometheus
```

### Grafana 仪表板

访问 `http://localhost:3000` (默认账号: admin/admin)

## 配置说明

### 核心配置

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `server.port` | 服务端口 | 8080 |
| `agent.plugin.plugins-dir` | 插件目录 | ./plugins |
| `agent.security.enabled` | 是否启用安全认证 | true |
| `agent.security.api-key` | API 密钥 | - |

### 数据库配置

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `spring.datasource.url` | 数据库连接 | jdbc:postgresql://localhost:5432/consulting_agent |
| `spring.redis.host` | Redis 主机 | localhost |

### AI 配置

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `spring.ai.openai.api-key` | OpenAI API Key | - |
| `spring.ai.openai.base-url` | API Base URL | https://api.openai.com |

## 开发指南

### 添加新的 Skill

1. 在 `agent-plugins` 下创建新模块
2. 实现 `Skill` 接口
3. 添加 `@Extension` 注解
4. 在 `pom.xml` 中配置插件信息

```java
@Extension
public class MySkill implements Skill {
    @Override
    public String getName() {
        return "my-skill";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        // 实现逻辑
        return SkillResult.success(data);
    }
}
```

### 数据脱敏

使用 `@Desensitize` 注解：

```java
public class UserInfo {
    @Desensitize(DesensitizeType.PHONE)
    private String phone;

    @Desensitize(DesensitizeType.ID_CARD)
    private String idCard;
}
```

### 审计日志

使用 `@Audited` 注解：

```java
@Audited(action = "query_report", resource = "patient")
public Report getReport(String patientId) {
    // ...
}
```

## 许可证

MIT License
