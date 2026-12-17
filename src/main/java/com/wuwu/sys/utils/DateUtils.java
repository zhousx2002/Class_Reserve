package com.wuwu.sys.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class DateUtils {
    public static final String DATE_PARTTERN1 = "yyyy-MM-dd HH:mm:ss";
    /**
     * 字符串转换为Date类型
     * @param msg
     * @param parttern
     * @return
     */
    public static Date stringToDate(String msg,String parttern){
        Date date;
        SimpleDateFormat format = new SimpleDateFormat(parttern);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            date = format.parse(msg);
            return date;
        } catch (ParseException e) {
            date = null;
        }
        return date;
    }
}
