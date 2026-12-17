package com.automationexercise.utils.logs;

public class TimeManager {
    public static String getTimeStamp() {
        return String.valueOf(System.currentTimeMillis());
    }
    public static String getSimpleTimeStamp() {
        return new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
    }
}
