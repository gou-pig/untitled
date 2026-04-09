# 医保辅助分析管理系统

## 功能

### 普通用户

- 根据搜索关键词，就能查看到最新关于它的基本信息以及最新政策
- 搜索功能，根据关键词查看相对应的耗材、服务、药品、政策、病例等数据
- 关联词功能，根据关键词查看相关数据
- 搜索相应的手术项目时依据之前的病例，列出相关的手术项目和耗材、药品、政策等数据

### 管理用户

- 添加、删除、修改耗材、服务、药品、政策、病例等数据

## 待开发功能

- 接入大模型，实现智能分析和建议
- 检查病例是否符合医保政策
- 根据病例查看方案合不合理
- 测试系统功能，确保方案评估的准确性

## 技术栈

- 前端: HTML, CSS, JavaScript
- 后端: Java, Spring Boot, JPA
- 数据库: MySQL

## 项目结构

untitled/

├── backend/            # 后端目录

│   ├── pom.xml         # Maven配置文件

│   └── src/

│       └── main/

│           ├── java/com/yibao/

│           │   ├── YibaoApplication.java  # 应用主类

│           │   ├── config/                # 配置类

│           │   ├── entity/                # 实体类

│           │   ├── repository/            # 数据访问层

│           │   ├── service/               # 服务层

│           │   └── controller/            # 控制器

│           └── resources/

│               └── application.properties  # 配置文件

├── frontend/           # 前端目录

│   ├── index.html      # 首页（集成了搜索功能）

│   └── admin.html      # 管理页

├── database/           # 数据库目录

│   └── yibao.sql       # 数据库脚本

├── start.bat           # Windows启动脚本

└── readme.md           # 项目说明文档

## 数据库结构

### 耗材表 (consumables)

- id (主键)
- product\_id
- goods\_id
- regcard\_id
- medical\_insurance\_code
- first\_category
- second\_category
- third\_category
- medical\_insurance\_name
- material
- feature
- registration\_number
- original\_registration\_number
- registration\_product\_name
- single\_product\_name
- consumable\_enterprise
- registrant
- specification
- model
- udi
- original\_27\_code
- original\_code\_status
- new\_27\_code
- type
- origin
- medical\_insurance\_payment\_type
- medical\_insurance\_payment\_standard
- remark
- update\_content

### 中医药材表 (chinese\_medicines)

- id (主键)
- chinese\_medicine\_code
- chinese\_medicine\_name
- specification
- package\_specification
- chinese\_medicine\_standard
- execution\_standard
- shelf\_life
- minimum\_pricing\_unit
- adverse\_reaction\_monitoring
- listing\_filing\_number
- listing\_filing\_date
- listing\_filing\_status
- listing\_filing\_province
- manufacturer
- production\_address
- sales\_provinces
- chinese\_herbal\_piece\_code
- chinese\_herbal\_piece\_name
- chinese\_herbal\_piece\_standard
- medical\_insurance\_payment\_type
- historical\_version\_code
- medical\_insurance\_payment\_standard

### 西药药材表 (western\_medicines)

- id (主键)
- medicine\_code
- registered\_name
- commercial\_name
- registered\_dosage\_form
- actual\_dosage\_form
- registered\_specification
- actual\_specification
- packaging\_material
- minimum\_packaging\_quantity
- minimum\_preparation\_unit
- minimum\_packaging\_unit
- medicine\_enterprise
- marketing\_holder
- approval\_number
- original\_approval\_number
- medicine\_standard\_code
- repackaging\_enterprise\_name
- production\_enterprise
- market\_status
- medical\_insurance\_medicine\_name
- 2025\_category
- medical\_insurance\_dosage\_form
- number
- remark
- medical\_insurance\_payment\_standard
- dual\_channel\_management\_medicine

### 政策表 (policies)

- id (主键)
- policy\_number
- policy\_name
- financial\_classification
- national\_project\_code
- project\_code
- project\_name
- project\_name\_english
- project\_connotation
- required\_consumables
- optional\_consumables
- low\_value\_consumables\_grade
- basic\_manpower\_consumption
- technical\_difficulty
- risk\_level
- human\_resource\_consumption
- service\_output
- excluded\_content
- price\_composition
- additional\_charges
- extension\_items
- pricing\_unit
- price
- pricing\_instructions
- medical\_insurance\_attribute
- special\_case\_adjustment\_coefficient
- charge\_bill\_classification
- accounting\_subject\_classification
- medical\_record\_cost\_classification
- release\_date
- effective\_date
- policy\_content
- applicable\_scope
- remark

### 病例表 (cases)

- id (主键)
- case\_number
- patient\_name
- gender
- age
- diagnosis\_result
- treatment\_plan
- medicines\_used
- consumables\_used
- medical\_expenses
- medical\_insurance\_reimbursement
- remark

### 服务表 (services)

- id (主键)
- service\_code
- service\_name
- service\_category
- service\_price
- medical\_insurance\_payment\_type
- medical\_insurance\_payment\_standard
- remark

## 安装与运行

### 1. 数据库配置

1. 安装MySQL数据库
2. 执行 `database/yibao.sql` 脚本创建数据库和表结构
3. 确保数据库连接信息正确配置（默认：用户名root，密码123456）

### 2. 后端配置

1. 确保安装了Java 11或更高版本
2. 确保安装了Maven
3. 修改 `backend/src/main/resources/application.properties` 中的数据库连接信息（如果需要）

### 3. 运行后端服务

```bash
cd backend
mvn spring-boot:run
```

### 4. 运行前端

直接在浏览器中打开 `frontend/index.html` 文件

### 5. 访问API文档

后端服务启动后，可以通过以下地址访问API文档：

- URL: `http://localhost:8089/api/swagger-ui.html`

## API接口

### 搜索接口

- URL: `http://localhost:8089/api/search`
- 方法: GET
- 参数: `keyword` (搜索关键词)
- 返回: 包含耗材、药品等搜索结果的JSON数据

### 管理接口

#### 耗材管理

- 添加耗材: `POST http://localhost:8089/api/admin/consumable`
- 更新耗材: `PUT http://localhost:8089/api/admin/consumable`
- 删除耗材: `DELETE http://localhost:8089/api/admin/consumable/{id}`

#### 中医药材管理

- 添加中医药材: `POST http://localhost:8089/api/admin/chinese-medicine`
- 更新中医药材: `PUT http://localhost:8089/api/admin/chinese-medicine`
- 删除中医药材: `DELETE http://localhost:8089/api/admin/chinese-medicine/{id}`

#### 西药药材管理

- 添加西药药材: `POST http://localhost:8089/api/admin/western-medicine`
- 更新西药药材: `PUT http://localhost:8089/api/admin/western-medicine`
- 删除西药药材: `DELETE http://localhost:8089/api/admin/western-medicine/{id}`

#### 政策管理

- 添加政策: `POST http://localhost:8089/api/admin/policy`
- 更新政策: `PUT http://localhost:8089/api/admin/policy`
- 删除政策: `DELETE http://localhost:8089/api/admin/policy/{id}`

#### 病例管理

- 添加病例: `POST http://localhost:8089/api/admin/case`
- 更新病例: `PUT http://localhost:8089/api/admin/case`
- 删除病例: `DELETE http://localhost:8089/api/admin/case/{id}`

#### 服务管理

- 添加服务: `POST http://localhost:8089/api/admin/service`
- 更新服务: `PUT http://localhost:8089/api/admin/service`
- 删除服务: `DELETE http://localhost:8089/api/admin/service/{id}`

## 注意事项

- 本系统为演示版本，实际使用时需要根据具体需求进行调整
- 数据库连接信息需要根据实际环境进行配置
- 前端页面需要根据后端API返回的数据进行调整

