package com.automationexercise.utils.report;

// ✅ Add this line:
import com.automationexercise.FileUtils;
import com.automationexercise.utils.TerminalUtils;
import com.automationexercise.utils.logs.LogsManager;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.automationexercise.utils.dataReader.PropertyReader.getProperty;
import static com.automationexercise.utils.logs.TimeManager.getTimeStamp;
import static com.automationexercise.utils.report.AllureConstants.HISTORY_FOLDER;
import static com.automationexercise.utils.report.AllureConstants.RESULTS_HISTORY_FOLDER;

public class AllureReportGenerator {

    // Generate Allure report
    public static void generateReport(boolean isSingleFile) {
        Path outputFolder = isSingleFile ? AllureConstants.REPORT_PATH : AllureConstants.FULL_REPORT_PATH;
        List<String> command = new ArrayList<>(List.of(
                AllureBinaryManager.getExecutable().toString(),
                        "generate",
                AllureConstants.RESULTS_FOLDER.toString(),
                "-o",outputFolder.toString(),
                "--clean"
        ));
        if (isSingleFile) command.add("--single-file");
        TerminalUtils.executeTerminalCommand(command.toArray(new String[0]));

    }

    // Rename Report
    public static String renameReport() {
        String newFileName = AllureConstants.REPORT_PREFIX + getTimeStamp() + AllureConstants.REPORT_EXTENSION;

        Path relativeReportDir = AllureConstants.USER_DIR.relativize(AllureConstants.REPORT_PATH);
        Path sourceFile = relativeReportDir.resolve(AllureConstants.INDEX_HTML);
        Path targetFile = relativeReportDir.resolve(newFileName);

        FileUtils.renameFile(sourceFile.toString(), targetFile.toString());
        return newFileName;
    }


    //open Allure report in browser
    public static void openReport(String reportFileName) {
        if(!getProperty("executionType").toLowerCase().contains("Local")) return;
        Path reportPath = AllureConstants.REPORT_PATH.resolve(reportFileName);
        switch (OSUtils.getCurrentOS()){
            case WINDOWS -> TerminalUtils.executeTerminalCommand("cmd.exe","/c","start",reportPath.toString());
            case MAC, LINUX -> TerminalUtils.executeTerminalCommand("open",reportPath.toString());
            default -> LogsManager.warning("Opening Allure Resport is not supported in this OS");
        }
    }
    //copy history folder to results folder
    public static void copyHistory(){
        try {
            FileUtils.copyDirectory(HISTORY_FOLDER.toFile(),RESULTS_HISTORY_FOLDER.toFile());
        }
        catch (Exception e){
            LogsManager.error("Error while copying history",e.getMessage());

        }
    }

}
