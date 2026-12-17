# Class Reserve 教室预约与管理系统

基于 Java Servlet、JSP 和 MySQL，提供教室查询、借用申请、预约记录、学生信息和系统管理。

## 本地运行

使用 JDK 8、Maven、MySQL 8 和 Tomcat 9。

1. 在 MySQL 新建一个空的 class_reserve 数据库，并导入 [database/schema.sql](database/schema.sql)。该文件只包含 13 张表的定义。
2. 在启动 Tomcat 的环境中配置下列变量。

| 环境变量 | 配置内容 |
| --- | --- |
| CLASS_RESERVE_DB_URL | jdbc:mysql://localhost:3306/class_reserve?serverTimezone=UTC |
| CLASS_RESERVE_DB_USER | 有权访问该数据库的 MySQL 用户 |
| CLASS_RESERVE_DB_PASSWORD | 该 MySQL 用户的密码 |
| CLASS_RESERVE_UPLOAD_DIR | 可选。应用可写的本地上传目录，默认在 Java 临时目录下 |

3. 在项目根目录执行 mvn clean package，将生成的 target/Class_Reserve.war 作为 Tomcat 的根应用部署。原有页面中的绝对路径以根应用为基准。启动后打开 [登录页](http://localhost:8080/login.jsp)。
4. 首次启动前，在本地空库中创建自己的管理员账号和基础菜单。下面的示例适用于刚导入表结构的空库。执行前请用自己的值替换两个占位符。

    ~~~sql
    START TRANSACTION;

    INSERT INTO sys_role (name) VALUES ('管理员');
    SET @admin_role = LAST_INSERT_ID();
    INSERT INTO sys_role (id, name) VALUES (4, '学生');

    INSERT INTO sys_user (username, password, nickname, role_id, rolename)
    VALUES ('<自定义管理员账号>', '<自定义本地密码>', '管理员', @admin_role, '管理员');

    INSERT INTO sys_menu (name, parent_id, seq) VALUES ('系统管理', -1, 1);
    SET @system_menu = LAST_INSERT_ID();

    INSERT INTO sys_menu (name, url, parent_id, seq) VALUES
      ('菜单管理', '/sys/menuServlet?action=list', @system_menu, 1),
      ('角色管理', '/sys/roleServlet?action=list', @system_menu, 2),
      ('用户管理', '/sys/userServlet?action=list', @system_menu, 3);

    INSERT INTO sys_role_menu (role_id, menu_id)
    SELECT @admin_role, id FROM sys_menu WHERE id = @system_menu OR parent_id = @system_menu;

    COMMIT;
    ~~~

首次登录后可通过菜单和角色管理页面配置其余业务入口及权限。请使用本地测试账号和自行准备的测试数据。

