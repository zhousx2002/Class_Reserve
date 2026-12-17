package com.wuwu.sys.utils;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.apache.commons.dbutils.QueryRunner;

import javax.sql.DataSource;

/**
 * 操作数据库的工具类
 */
public class MyDbUtils {
    //定义的数据源
    private static MysqlDataSource dataSource;
    static {
        //完成数据源的初始化操作
        dataSource = new MysqlDataSource();
        dataSource.setUrl(requiredEnvironmentVariable("CLASS_RESERVE_DB_URL"));
        dataSource.setUser(requiredEnvironmentVariable("CLASS_RESERVE_DB_USER"));
        dataSource.setPassword(requiredEnvironmentVariable("CLASS_RESERVE_DB_PASSWORD"));
    }
    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing environment variable " + name);
        }
        return value;
    }

    public static QueryRunner getQueryRunner(){
        return new QueryRunner(dataSource);
    }
}
