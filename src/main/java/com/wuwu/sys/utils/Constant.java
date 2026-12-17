package com.wuwu.sys.utils;

/**
 * 当前系统会用到的系统常量
 */
public class Constant {
    //文件上传的默认路径
    public static final String UPLOAD_DIRECTORY = System.getenv().getOrDefault(
            "CLASS_RESERVE_UPLOAD_DIR",
            new java.io.File(System.getProperty("java.io.tmpdir"), "class-reserve-uploads").getPath());
    public static final String LOGIN_USER = "loginUser";
    public static final String LOGIN_MENUS = "loginMenus";

    public static final String LIST_PAGE_UTILS = "pageUtils";
    public static final String UPDATE_ENTITY = "entity";
    public static final String DEPARTS = "departs";
    public static final String ROLE_STUDENT = "学生";
    public static final String PARAMETER_ID = "id";
    public static final String BASE_ACTION_LIST = "list";
    public static final String BASE_ACTION_SAVEORUPDATE = "saveOrUpdate";
    public static final String BASE_ACTION_REMOVE = "remove";
    public static final String BASE_ACTION_FINDBYID = "findById";
    public static final String BASE_ACTION_SAVEORUPDATEPAGE = "saveOrUpdatePage";
}
