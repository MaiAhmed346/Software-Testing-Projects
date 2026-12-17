package com.automationexercise;

import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;

import java.io.File;

public class FileUtils {
    private static final String USER_DIR = PropertyReader.getProperty("user.dir")+ File.separator;
    private FileUtils() {
        // Prevent instantiation
    }
    // Renaming
    public static void renameFile(String oldName, String newName) {
        try {
            File oldFile = new File(USER_DIR + oldName);
            File newFile = new File(USER_DIR + newName);
            if (oldFile.exists()) {
                boolean isRenamed = oldFile.renameTo(newFile);
                if (isRenamed) {
                    LogsManager.info(String.format("Renaming file %s to %s", oldName, newName));
                } else {
                    LogsManager.error("old.txt WAS found, but Windows blocked renameTo()! Check if new.txt already exists or old.txt is open.");
                }
            } else {
                LogsManager.error("File NOT found at: " + oldFile.getAbsolutePath());
            }
        } catch (Exception e) {
            LogsManager.error("Error renaming file: " + e.getMessage());
        }
    }


    // Creating Directory
    public static void createDirectory(String path) {
        try {
            File file = new File(USER_DIR + path);
            if (!file.exists()) {
                file.mkdirs();
                LogsManager.info("Created directory: "+path);
            }
        }
        catch (Exception e) {
            LogsManager.error("Error creating directory: " +path, e.getMessage());
        }
    }
    //force delete
    public static void forceDelete(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    File[] files = file.listFiles();
                    if (files != null) {
                        for (File f : files) {
                            forceDelete(f);
                        }
                    }
                }
                if (!file.getName().equals("logs.log")) {
                    LogsManager.info(String.format("Deleting file: %s", file.getAbsolutePath()));
                }
                if (!file.delete()) {
                    System.err.println("Could not delete (file may be locked): " + file.getAbsolutePath());
                }
            }
        } catch (Exception e) {
            System.err.println("Error trying to delete file: " + file.getAbsolutePath() + " - " + e.getMessage());
        }
    }
    public static void clearFile(File file) {
        try {
            if (file.exists()) {
                new java.io.FileWriter(file, false).close();
            }
        } catch (Exception e) {
            System.err.println("Error trying to clear file: " + file.getAbsolutePath() + " - " + e.getMessage());
        }
    }

    // cleaning Directory my function
   /** public static void cleanDirectory(String directoryPAth) {
        File dir = new File(directoryPAth);
        if (dir.exists() && dir.isDirectory()){
            File[] files = dir.listFiles();
            if (files != null){
                for (File file : files){
                    if(file.isFile()){
                        file.delete();
                }
            }
        } else {
            dir.mkdir();}
        }
    }
    */
    // cleaning Directory course function
    public static void CleanDirectory(File file) {
        try {
            org.apache.commons.io.FileUtils.deleteQuietly(file);
            }
        catch (Exception e) {
            LogsManager.error("Failed to delete file: " + file.getAbsolutePath(), e.getMessage());
        }
    }

    public static void copyDirectory(File sourceDir, File destDir) {
        try {
            org.apache.commons.io.FileUtils.copyDirectory(sourceDir, destDir);
            LogsManager.info("Copied directory from " + sourceDir.getAbsolutePath() + " to " + destDir.getAbsolutePath());
        } catch (Exception e) {
            LogsManager.error("Failed to copy directory: " + e.getMessage());
        }
    }
}
