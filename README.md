# JobPlus - 求职招聘管理系统

一个基于 Spring Boot 2.7.x 开发的求职招聘管理系统，采用 H2 嵌入式数据库，支持求职者、招聘方和管理员三种角色。

## 技术栈

- **后端框架**: Spring Boot 2.7.18
- **模板引擎**: Thymeleaf
- **数据访问**: Spring Data JPA
- **数据库**: H2 (开发环境)
- **安全框架**: Spring Security
- **构建工具**: Maven
- **前端**: HTML5 + CSS3 + JavaScript

## 功能特性

### 用户角色

1. **求职者 (JOB_SEEKER)**
   - 浏览职位列表
   - 搜索和筛选职位
   - 创建和管理简历
   - 申请职位
   - 查看申请状态

2. **招聘方 (EMPLOYER)**
   - 发布和管理职位
   - 管理公司信息
   - 查看收到的简历
   - 处理职位申请

3. **管理员 (ADMIN)**
   - 用户管理
   - 职位审核
   - 公司管理
   - 系统配置

### 核心功能

- 用户注册/登录（支持记住我功能）
- 职位发布与搜索
- 简历创建与管理
- 职位申请与处理
- 公司信息管理
- 权限控制

## 快速开始

### 环境要求

- JDK 1.8 或更高版本
- Maven 3.6+
- (可选) IDEA 或 Eclipse

### 运行项目

#### 方式一：使用启动脚本

**Windows:**
```bash
git-run.bat
```

**Mac/Linux:**
```bash
./git-run.sh
```

#### 方式二：使用 Maven

```bash
# 编译并运行
mvn spring-boot:run

# 或先打包再运行
mvn clean package
java -jar target/jobplus-springboot-1.0.0.jar
```

### 访问应用

- 前台首页: http://localhost:8080/
- 登录页面: http://localhost:8080/login
- H2 控制台: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:jobplusdb`
  - 用户名: `sa`
  - 密码: (留空)

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 求职者 | jobseeker | user123 |
| 招聘方 | employer | user123 |

## 项目结构

```
jobplus-springboot/
├── pom.xml                          # Maven 配置文件
├── src/
│   └── main/
│       ├── java/
│       │   └── com/jobplus/
│       │       ├── JobPlusApplication.java    # 启动类
│       │       ├── config/                    # 配置类
│       │       ├── controller/                # 控制器层
│       │       ├── service/                   # 服务层
│       │       │   └── impl/                  # 服务实现
│       │       ├── repository/                # 数据访问层
│       │       ├── entity/                    # 实体类
│       │       ├── dto/                       # 数据传输对象
│       │       └── security/                  # 安全配置
│       └── resources/
│           ├── application.yml                # 应用配置
│           ├── schema.sql                     # 数据库结构
│           ├── data.sql                       # 初始化数据
│           ├── templates/                     # Thymeleaf 模板
│           │   ├── index.html                 # 首页
│           │   ├── login.html                 # 登录页
│           │   ├── register.html              # 注册页
│           │   ├── job/                       # 职位相关页面
│           │   ├── resume/                    # 简历相关页面
│           │   ├── company/                   # 公司相关页面
│           │   └── admin/                     # 管理后台页面
│           └── static/                        # 静态资源
│               ├── css/                       # 样式文件
│               └── js/                        # JavaScript 文件
└── README.md                        # 项目说明
```

## 数据库设计

### 主要实体

1. **User (用户)** - 存储用户基本信息和角色
2. **Company (公司)** - 存储公司信息
3. **Job (职位)** - 存储职位信息
4. **Resume (简历)** - 存储求职者简历
5. **JobApplication (职位申请)** - 存储职位申请记录

## 开发指南

### 添加新页面

1. 在 `src/main/resources/templates/` 下创建 HTML 文件
2. 在对应的 Controller 中添加处理方法
3. 在 SecurityConfig 中配置访问权限（如需要）

### 修改数据库

1. 修改 `schema.sql` 更新表结构
2. 修改 `data.sql` 更新初始化数据
3. 修改对应的 Entity 类

### 配置说明

主要配置在 `application.yml` 中：

- 服务器端口: `server.port`
- 数据库连接: `spring.datasource`
- JPA 配置: `spring.jpa`
- Thymeleaf 配置: `spring.thymeleaf`

## 部署说明

### 生产环境建议

1. 将 H2 数据库替换为 MySQL/PostgreSQL
2. 配置连接池（如 HikariCP）
3. 启用 HTTPS
4. 配置日志文件输出
5. 使用外部配置中心

### 打包部署

```bash
# 生产环境打包
mvn clean package -P prod

# 运行
java -jar -Dspring.profiles.active=prod target/jobplus-springboot-1.0.0.jar
```

## 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 许可证

本项目基于 MIT 许可证开源 - 详见 [LICENSE](LICENSE) 文件

## 联系方式

如有问题或建议，欢迎提交 Issue 或 Pull Request。

---

**JobPlus** - 让求职招聘更简单
