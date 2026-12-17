package com.automationexercise.utils.report;

public class OSUtils {
    public enum OS {WINDOWS,LINUX,MAC,OTHER}
    public static OS getCurrentOS() {
        String osName = System.getProperty("os.name").toLowerCase();
        if(osName.contains("win")) return OS.WINDOWS;
        else if(osName.contains("nix")) return OS.LINUX;
        else if(osName.contains("mac")) return OS.MAC;
        else return OS.OTHER;
    }

}
