# 睿选生活

一个仿美团/点评的 O2O 本地生活服务平台后端项目，提供商户、探店博客、优惠券、秒杀等功能。

---

## 📋 项目简介

海米点评是一个基于 Spring Boot 的 O2O（Online To Offline）应用，实现了类似美团/点评的核心功能，包括商户信息管理、用户系统、探店博客分享、团购优惠券购买及秒杀活动等。

### 核心特性

- **商户服务**：支持按类型查询、名称搜索、邻近推荐等功能
- **社交博客**：用户可发布探店博客，支持点赞、评论等互动
- **关注系统**：用户可以关注其他用户，查看关注用户的动态
- **优惠券系统**：支持普通优惠券和秒杀优惠券
- **秒杀活动**：实现高并发场景下的秒杀功能，使用 Redis Stream 异步处理订单
- **分布式锁**：基于 Redis 实现分布式锁，防止超卖问题

---

## 🛠️ 技术栈

| 类别 | 技术/框架 | 版本 |
|------|----------|------|
| 基础框架 | Spring Boot | 2.7.18 |
| 开发语言 | Java | 1.8 |
| 数据库 | MySQL | 8.0.33 |
| ORM 框架 | MyBatis-Plus | 3.4.3 |
| 缓存 | Redis | Lettuce + Jedis Pool |
| 分布式锁 | Redisson | 3.13.6 |
| 工具类 | Hutool | 5.7.17 |
| 代码简化 | Lombok | - |
| 切面编程 | AspectJ | - |

---

## 📁 项目结构

```
hm-dianping/
├── src/main/java/com/hmdp/
│   ├── HmDianPingApplication.java          # 启动类
│   │
│   ├── controller/                          # REST 控制器层
│   │   ├── ShopController.java              # 商户相关接口
│   │   ├── ShopTypeController.java          # 商户类型相关接口
│   │   ├── BlogController.java              # 博客相关接口
│   │   ├── BlogCommentsController.java      # 博客评论相关接口
│   │   ├── UserController.java              # 用户相关接口
│   │   ├── FollowController.java            # 关注相关接口
│   │   ├── VoucherController.java           # 优惠券相关接口
│   │   ├── VoucherOrderController.java      # 优惠券订单相关接口
│   │   └── UploadController.java            # 文件上传接口
│   │
│   ├── service/                             # 服务接口层
│   │   ├── IShopService.java
│   │   ├── IUserService.java
│   │   ├── IBlogService.java
│   │   ├── IVoucherService.java
│   │   └── ...
│   │
│   ├── service/impl/                        # 服务实现层
│   │   ├── ShopServiceImpl.java
│   │   ├── UserServiceImpl.java
│   │   ├── BlogServiceImpl.java
│   │   └── ...
│   │
│   ├── entity/                              # 实体类
│   │   ├── User.java
│   │   ├── UserInfo.java
│   │   ├── Shop.java
│   │   ├── ShopType.java
│   │   ├── Blog.java
│   │   ├── BlogComments.java
│   │   ├── Follow.java
│   │   ├── Voucher.java
│   │   ├── SeckillVoucher.java
│   │   └── VoucherOrder.java
│   │
│   ├── mapper/                              # MyBatis Mapper 接口
│   │   ├── ShopMapper.java
│   │   ├── UserMapper.java
│   │   ├── BlogMapper.java
│   │   └── ...
│   │
│   ├── dto/                                 # 数据传输对象
│   │   ├── LoginFormDTO.java
│   │   ├── Result.java
│   │   ├── UserDTO.java
│   │   └── ScrollResult.java
│   │
│   ├── config/                              # 配置类
│   │   ├── MybatisConfig.java               # MyBatis 配置
│   │   ├── RedissonConfig.java              # Redisson 分布式锁配置
│   │   ├── MvcConfig.java                   # MVC 配置
│   │   └── WebExceptionAdvice.java          # 全局异常处理
│   │
│   └── utils/                               # 工具类
│       ├── LoginInterceptor.java            # 登录拦截器
│       ├── RefreshTokenInterceptor.java     # Token 刷新拦截器
│       ├── CacheClient.java                 # 缓存客户端
│       ├── SimpleRedisLock.java             # 简易 Redis 分布式锁
│       ├── RedissonLock                     # Redisson 分布式锁封装
│       ├── RedisIdWorker.java               # Redis 分布式 ID 生成器
│       ├── RedisData.java                   # Redis 数据封装
│       ├── RegexUtils.java                  # 正则工具类
│       └── UserHolder.java                  # 用户上下文持有者
│
└── src/main/resources/
    ├── application.yaml                     # 应用配置文件
    ├── db/hmdp.sql                          # 数据库初始化脚本
    └── mapper/                              # MyBatis XML 映射文件
        └── VoucherMapper.xml
```

---

## 💾 数据库设计

### 数据表清单

| 表名 | 说明 | 主要字段 |
|------|------|----------|
| `tb_user` | 用户账号表 | id, phone, password, nick_name, icon |
| `tb_user_info` | 用户详细信息表 | user_id, city, level, fans, following, avatar |
| `tb_shop` | 商户信息表 | id, name, type_id, images, area, address, x, y, avg_price, sold, comments, score |
| `tb_shop_type` | 商户类型表 | id, name, icon, sort |
| `tb_blog` | 探店博客表 | id, shop_id, user_id, title, images, content, liked, comments |
| `tb_blog_comments` | 博客评论表 | id, user_id, blog_id, parent_id, answer_id, content, liked |
| `tb_follow` | 关注关系表 | id, user_id, follow_user_id |
| `tb_voucher` | 优惠券表 | id, shop_id, title, sub_title, rules, pay_value, value_factor, stock, type, createTime |
| `tb_seckill_voucher` | 秒杀优惠券表 | voucher_id, stock, begin_time, end_time |
| `tb_voucher_order` | 优惠券订单表 | id, user_id, voucher_id, pay_type, status, create_time |
| `tb_sign` | 用户签到表 | id, user_id, year, month, date, is_backup |

### 商户类型

| ID | 类型名称 | 图标路径 |
|----|---------|---------|
| 1 | 美食 | /types/ms.png |
| 2 | KTV | /types/KTV.png |
| 3 | 丽人·美发 | /types/lrmf.png |
| 4 | 健身运动 | /types/jsyd.png |
| 5 | 按摩·足疗 | /types/amzl.png |
| 6 | 美容 SPA | /types/spa.png |
| 7 | 亲子游乐 | /types/qzyl.png |
| 8 | 酒吧 | /types/jiuba.png |
| 9 | 轰趴馆 | /types/hpg.png |
| 10 | 美睫·美甲 | /types/mjmj.png |

---

## 🔌 API 接口文档

### 基础地址
```
http://localhost:8081
```

### 商户相关接口 (/shop)

| 请求 | 路径 | 说明 |
|------|------|------|
| GET | `/{id}` | 获取商户详情 |
| GET | `/of/type` | 按类型分页查询商户 |
| GET | `/of/nearby` | 查询附近商户 |
| GET | `/search` | 按名称模糊搜索商户 |
| POST | `/add` | 添加商户（需登录） |
| PUT | `/{id}` | 更新商户信息（需登录） |

**示例：按类型查询**
```bash
GET /shop/of/type?type=1&page=1&pageSize=5
```

**示例：查询附近商户**
```bash
GET /shop/of/nearby?lat=30.316078&lon=120.149192&type=1&page=1&pageSize=5
```

### 用户相关接口 (/user)

| 请求 | 路径 | 说明 |
|------|------|------|
| POST | `/sendcode` | 发送短信验证码 |
| POST | `/login` | 用户登录 |
| POST | `/logout` | 用户退出登录 |
| GET | `/me` | 获取当前登录用户 |
| GET | `/{id}` | 根据 ID 获取用户 |
| GET | `/info/{id}` | 获取用户详细信息 |
| PUT | `/info` | 更新用户信息（需登录） |

**示例：登录**
```bash
POST /user/login
Content-Type: application/json

{
  "phone": "13838411438",
  "password": "c6e0eeac7b9bc6ed810da75a231cd5a6"
}
```

### 博客相关接口 (/blog)

| 请求 | 路径 | 说明 |
|------|------|------|
| POST | `/` | 创建博客（需登录） |
| PUT | `/like/{id}` | 点赞/取消点赞博客 |
| GET | `/{id}` | 根据 ID 获取博客详情 |
| GET | `/hot` | 查询热门文章 |
| GET | `/likes/{id}` | 查询点赞该博客的用户 |
| GET | `/of/user` | 查询某用户的博客 |
| GET | `/of/follow` | 查询关注用户的博客（需登录） |
| GET | `/of/me` | 查询自己的博客（需登录） |

**示例：创建博客**
```bash
POST /blog
Content-Type: application/json

{
  "shopId": 1,
  "title": "探店心得",
  "images": "/imgs/blog1.jpg,/imgs/blog2.jpg",
  "content": "这里是博客内容..."
}
```

### 关注相关接口 (/follow)

| 请求 | 路径 | 说明 |
|------|------|------|
| POST | `/ {followUserId}` | 关注用户 |
| DELETE | `/ {followUserId}` | 取消关注用户 |
| GET | `/ {userId}/self` | 判断是否关注某用户 |
| GET | `/ {userId}/fans` | 查询用户的粉丝列表 |
| GET | `/ {userId}/following` | 查询用户的关注列表 |

### 优惠券相关接口 (/voucher)

| 请求 | 路径 | 说明 |
|------|------|------|
| POST | `/` | 添加普通优惠券 |
| POST | `/seckill` | 添加秒杀优惠券 |
| GET | `/list/{shopId}` | 查询某商户的优惠券列表 |

### 秒杀订单接口 (/voucher-order)

| 请求 | 路径 | 说明 |
|------|------|------|
| POST | `/seckill/{id}` | 参与秒杀抢购 |

---

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.x
- MySQL 5.7+
- Redis 3.0+

### 安装步骤

#### 1. 克隆项目
```bash
git clone https://github.com/your-repo/hm-dianping.git
cd hm-dianping
```

#### 2. 导入数据库
```bash
mysql -u root -p < src/main/resources/db/hmdp.sql
```

或者手动执行 `src/main/resources/db/hmdp.sql` 文件中的 SQL 语句。

#### 3. 修改配置文件
编辑 `src/main/resources/application.yaml`，根据实际情况修改数据库和 Redis 连接配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/hmdp?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379
    password: your_redis_password
```

#### 4. 启动项目

**方式一：IDE 直接运行**
在 IDE 中运行 `HmDianPingApplication.java`

**方式二：Maven 命令**
```bash
mvn clean package
java -jar target/hm-dianping-0.0.1-SNAPSHOT.jar
```

**方式三：Maven Exec 插件**
```bash
mvn spring-boot:run
```

---

## 🔑 关键技术实现

### 1. 缓存策略

采用 **Cache-aside 模式**，使用逻辑过期而非物理过期：

```java
// 查询商户时先查缓存
public Shop queryWithPassThrough(Long id) {
    String key = RedisConstants.SHOP_KEY + id;
    
    // 从缓存读取
    Shop shop = cacheClient.get(key, Shop.class);
    
    if (shop != null) {
        return shop;
    }
    
    // 缓存不存在，从数据库查询
    shop = queryWithoutCache(id);
    
    // 处理空值情况，存入空对象并设置短 TTL
    if (shop == null) {
        cacheClient.setExpire(key, null, RedisConstants.CACHE_NULL_TTL, TimeUnit.MINUTES);
        return null;
    }
    
    // 存入缓存，设置逻辑过期时间
    cacheClient.setWithLogicalExpire(
        key, shop, 
        RedisConstants.CACHE_SHOP_TTL, 
        TimeUnit.MINUTES, 
        Shop.class
    );
    
    return shop;
}
```

### 2. 分布式锁实现

提供了两种分布式锁实现：

**SimpleRedisLock** - 基于 Redis SETNX 的原生实现：
```java
public class SimpleRedisLock implements ILock {
    private String lockKey;
    
    public boolean tryLock(long timeoutSec) {
        Boolean success = redisTemplate.opsForValue()
            .setIfAbsent(lockKey, Thread.currentThread().getId() + ":" + UUID.randomUUID(), 
                timeoutSec, TimeUnit.SECONDS);
        return Boolean.TRUE.equals(success);
    }
}
```

**RedissonLock** - 基于 Redisson 框架的实现：
```java
RLock rlock = redissonClient.getLock("lock:key");
rlock.lock();
try {
    // 业务逻辑
} finally {
    rlock.unlock();
}
```

### 3. 秒杀活动流程

```
┌─────────────┐     ┌──────────────┐     ┌──────────────┐
│   客户端     │────▶│   秒杀接口    │────▶│   Lua 脚本    │
└─────────────┘     └──────────────┘     └──────────────┘
                                             │
                    ✔ 检查库存            │
                    ✔ 检查重复购买         │
                                         ┌─▼──────────────┐
                                         │   Redis Stream  │
                                         └─────────────────┘
                                                   │
                                         ┌─────────▼──────────┐
                                         │   消息消费者        │
                                         │  (订单处理)        │
                                         └──────────────────┘
                                                   │
                                         ┌─────────▼──────────┐
                                         │    创建订单         │
                                         │    扣减库存         │
                                         └──────────────────┘
```

### 4. 会话管理

使用 Token 机制，存储在 Redis 中：

- Key 格式：`login:token:{userId}`
- 登录成功后生成随机 Token 作为 Value
- `LoginInterceptor` 拦截需要登录的请求
- `RefreshTokenInterceptor` 自动刷新即将过期的 Token

---

## 📝 项目总结

本项目完整实现了 O2O 平台的后端功能，涵盖了：

1. **基础 CRUD 操作**：商户、用户、博客等模块
2. **复杂业务场景**：秒杀活动、优惠券领取
3. **高性能优化**：Redis 缓存、逻辑过期策略
4. **高并发处理**：分布式锁、Lua 脚本、Redis Stream 异步处理
5. **安全认证**：Token 认证、权限控制

适合学习和实践：
- Spring Boot 实战开发
- Redis 缓存应用场景
- 分布式系统设计
- 高并发解决方案
- MyBatis-Plus 数据访问

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

---

## 📄 许可证

MIT License

---

## 👨‍💻 作者

本项目为学习项目，参考了尚硅谷黑马程序员的相关教程。

---

*最后更新时间：2024 年*