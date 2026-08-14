package com.fluid.afm.handler;

/* JADX INFO: loaded from: classes4.dex */
public class EventHandlerManager {
    private static BackgroundTaskHandler sBackgroundTaskHandler;
    private static ImageHandler sImageHandler;
    private static LogHandler sLogHandler;

    public static BackgroundTaskHandler getBackgroundTaskHandler() {
        BackgroundTaskHandler backgroundTaskHandler = sBackgroundTaskHandler;
        return backgroundTaskHandler != null ? backgroundTaskHandler : TaskHandlerInstanceHolder.INSTANCE;
    }

    public static void setBackgroundTaskHandler(BackgroundTaskHandler backgroundTaskHandler) {
        sBackgroundTaskHandler = backgroundTaskHandler;
    }

    public static LogHandler getLogHandler() {
        LogHandler logHandler = sLogHandler;
        return logHandler != null ? logHandler : LogHandlerInstanceHolder.INSTANCE;
    }

    public static void setLogHandler(LogHandler logHandler) {
        sLogHandler = logHandler;
    }

    public static ImageHandler getImageHandler() {
        ImageHandler imageHandler = sImageHandler;
        return imageHandler != null ? imageHandler : ImageHandlerInstanceHolder.INSTANCE;
    }

    public static void setImageHandler(ImageHandler imageHandler) {
        sImageHandler = imageHandler;
    }

    public static class TaskHandlerInstanceHolder {
        private static final BackgroundTaskHandler INSTANCE = new DefaultTaskHandler();

        private TaskHandlerInstanceHolder() {
        }
    }

    public static class LogHandlerInstanceHolder {
        private static final LogHandler INSTANCE = new DefaultLogHandler();

        private LogHandlerInstanceHolder() {
        }
    }

    public static class ImageHandlerInstanceHolder {
        private static final DefualtImageHandler INSTANCE = new DefualtImageHandler();

        private ImageHandlerInstanceHolder() {
        }
    }
}
