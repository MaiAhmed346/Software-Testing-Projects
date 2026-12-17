package com.automationexercise.utils.report;

import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;

import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AllureBinaryManager {

    private static class LazyHolder {
        static final String VERSION = resolveVersion();

        static {
            try {
                Path allureBinDir = AllureConstants.EXTRACTION_DIR
                        .resolve("allure-" + VERSION)
                        .resolve("bin");

                if (!Files.exists(allureBinDir)) {
                    Files.createDirectories(AllureConstants.EXTRACTION_DIR);
                    Path zipPath = downloadAllureZip(VERSION);
                    extractZipFile(zipPath, AllureConstants.EXTRACTION_DIR);
                    Files.deleteIfExists(zipPath);
                }
            } catch (Exception e) {
                LogsManager.error("Failed to initialize Allure binaries: " + e.getMessage());
            }
        }
    }

    private static String resolveVersion() {
        String version = PropertyReader.getProperty("allure.version");
        return (version != null && !version.trim().isEmpty()) ? version.trim() : "2.29.0";
    }

    private static Path downloadAllureZip(String version) throws IOException {
        String downloadUrl = AllureConstants.ALLURE_ZIP_BASE_URL
                + version + "/allure-commandline-" + version + ".zip";
        Path zipDestination = AllureConstants.EXTRACTION_DIR.resolve("allure-" + version + ".zip");

        try (BufferedInputStream in = new BufferedInputStream(URI.create(downloadUrl).toURL().openStream());
             FileOutputStream fileOutputStream = new FileOutputStream(zipDestination.toFile())) {
            byte[] dataBuffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
                fileOutputStream.write(dataBuffer, 0, bytesRead);
            }
        }
        return zipDestination;
    }

    private static void extractZipFile(Path zipFilePath, Path destDir) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zipFilePath))) {
            ZipEntry zipEntry;
            while ((zipEntry = zis.getNextEntry()) != null) {
                Path newPath = destDir.resolve(zipEntry.getName()).normalize();
                if (!newPath.startsWith(destDir)) {
                    throw new IOException("Bad zip entry: " + zipEntry.getName());
                }
                if (zipEntry.isDirectory()) {
                    Files.createDirectories(newPath);
                } else {
                    if (newPath.getParent() != null) {
                        Files.createDirectories(newPath.getParent());
                    }
                    Files.copy(zis, newPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    if (!System.getProperty("os.name").toLowerCase().contains("win")
                            && newPath.toString().endsWith("/bin/allure")) {
                        newPath.toFile().setExecutable(true);
                    }
                }
                zis.closeEntry();
            }
        }
    }

    public static void downloadAndExtract() {
        // Triggers LazyHolder initialization
        String ignored = LazyHolder.VERSION;
        LogsManager.info("Allure binaries ready (version " + ignored + ")");
    }

    public static String getExecutable() {
        String version = LazyHolder.VERSION;
        String binaryName = System.getProperty("os.name").toLowerCase().contains("win")
                ? "allure.bat"
                : "allure";

        return AllureConstants.EXTRACTION_DIR
                .resolve("allure-" + version)
                .resolve("bin")
                .resolve(binaryName)
                .toString();
    }
}
