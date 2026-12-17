package com.automationexercise.media;

import com.automation.remarks.video.RecorderFactory;
import com.automation.remarks.video.recorder.IVideoRecorder;
import com.automation.remarks.video.recorder.VideoRecorder;
import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import ws.schild.jave.Encoder;
import ws.schild.jave.MultimediaObject;
import ws.schild.jave.encode.AudioAttributes;
import ws.schild.jave.encode.EncodingAttributes;
import ws.schild.jave.encode.VideoAttributes;

import java.io.File;

public class ScreenRecordManager {
    public final static String RECORDINGS_PATH = System.getProperty("user.dir") + "/screenshots";
    private static final ThreadLocal<IVideoRecorder> recorder = new ThreadLocal<>();

    public static void startRecording() {
        if (PropertyReader.getProperty("recordTests").equalsIgnoreCase("true")) {
            try {
                File recordingsDir = new File(RECORDINGS_PATH);
                if (!recordingsDir.exists()) {
                    recordingsDir.mkdirs();
                }

                recorder.set(RecorderFactory.getRecorder(VideoRecorder.conf().recorderType()));
                recorder.get().start();
                LogsManager.info("Recording Started");
            } catch (Exception e) {
                LogsManager.error("Failed to start recording: " + e.getMessage());
            }
        }
    }

    public static void stopRecording(String testMethodName) {
        try {
            if (recorder.get() != null) {
                String videoFilePath = String.valueOf(recorder.get().stopAndSave(testMethodName));
                File videoFile = new File(videoFilePath);

                LogsManager.info("Video Path: " + videoFile.getAbsolutePath());
                File mp4File = encodeRecording(videoFile);
                LogsManager.info("Video file saved at: " + mp4File.getAbsolutePath());
            }
        } catch (Exception e) {
            LogsManager.error("Failed to stop recording: " + e.getMessage());
            throw new RuntimeException("Failed to stop recording", e);
        } finally {
            recorder.remove();
        }
    }

    private static File encodeRecording(File sourceFile) {
        File targetFile = new File(sourceFile.getParent(), sourceFile.getName().replace(".avi", ".mp4"));
        try {
            AudioAttributes audio = new AudioAttributes();
            audio.setCodec("aac");

            VideoAttributes video = new VideoAttributes();
            video.setCodec("libx264");

            EncodingAttributes attrs = new EncodingAttributes();
            attrs.setOutputFormat("mp4");
            attrs.setAudioAttributes(audio);
            attrs.setVideoAttributes(video);

            Encoder encoder = new Encoder();
            encoder.encode(new MultimediaObject(sourceFile), targetFile, attrs);

            if (sourceFile.exists()) {
                sourceFile.delete();
                LogsManager.info("Deleted original AVI file: " + sourceFile.getName());
            }
        } catch (Exception e) {
            LogsManager.error("Failed to encode video to MP4: " + e.getMessage());
        }
        return targetFile;
    }
}
