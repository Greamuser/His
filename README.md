# HIS 云医院系统

> 基于 Java Servlet + JSP + MySQL 的云医院管理系统

---

## 一、环境要求

| 组件 | 版本 |
|------|------|
| JDK | 8+ |
| Maven | 3.6+ |
| MySQL | 8.0+ |
| Tomcat | 7（通过 maven tomcat7 插件运行） |

---

## 二、快速开始

### 1. 复制数据库配置文件

```bash
cp src/main/resources/dbconfig.example.properties src/main/resources/dbconfig.properties
```

根据你的 MySQL 环境修改 `src/main/resources/dbconfig.properties`：

```properties
DRIVER = com.mysql.cj.jdbc.Driver
URL = jdbc:mysql://localhost:3306/his?useUnicode=true&characterEncoding=UTF8
USER = root
PASSWORD = 你的MySQL密码
```

> ⚠️ 注意：`dbconfig.properties` 不应提交到 Git（已在 .gitignore 中）。

### 2. 导入数据库

```bash
mysql -u root -p < sql/his.sql
```

或者先登录 MySQL，然后 source：

```sql
mysql> source sql/his.sql;
```

### 3. 编译打包

```bash
mvn clean package
```

### 4. 启动应用

```bash
mvn tomcat7:run
```

### 5. 访问系统

打开浏览器访问：**http://localhost:8081/his-servlet/**

### 6. 登录账号

| 用户名 | 密码 |
|--------|------|
| admin  | 123456 |

---

## 三、功能模块

- **挂号收费**：窗口挂号、窗口退号
- **门诊医生**：患者查看、病例首页（诊断录入）、开设处方
- **药房管理**：药房发药

---

## 四、项目结构

```
his-servlet/
├── sql/
│   └── his.sql                  # 数据库初始化脚本
├── src/
│   ├── main/
│   │   ├── java/com/neu/
│   │   │   ├── controller/      # Servlet 控制器
│   │   │   ├── dao/             # 数据访问层
│   │   │   ├── filter/          # 过滤器（编码 + 登录安全）
│   │   │   ├── service/         # 业务逻辑层
│   │   │   └── utils/           # 工具类（数据库连接）
│   │   ├── resources/
│   │   │   └── dbconfig.example.properties
│   │   └── webapp/
│   │       ├── index.jsp         # 登录页
│   │       └── WEB-INF/
│   │           ├── web.xml
│   │           └── view/         # JSP 视图
│   └── test/
└── pom.xml
```

---

## 五、数据库表一览

| 表名 | 说明 |
|------|------|
| department | 科室表 |
| regist_level | 挂号级别表 |
| scheduling | 排班表（week_rule 14位） |
| employee | 员工表 |
| register | 挂号表 |
| medical_record | 病历首页表 |
| medical_record_disease | 病历-疾病关联表 |
| disease | 疾病表 |
| drug_info | 药品信息表 |
| prescription | 处方表 |