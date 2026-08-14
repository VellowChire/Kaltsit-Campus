package com.taobao.android.weex;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexScriptDownloader {

    public interface DownloadCallback {
        @AnyThread
        void onFailed(String str, String str2);

        @AnyThread
        void onSuccess(TemplateFile templateFile);
    }

    public interface TemplateFile {
        byte[] getBinary();

        String getUrl();

        boolean isCache();
    }

    @AnyThread
    void downloadOrLoadCache(DownloadTask downloadTask, @NonNull DownloadCallback downloadCallback);

    @WorkerThread
    boolean hasCache(String str);

    @Nullable
    @WorkerThread
    TemplateFile loadTemplateCache(String str);

    public static class DownloadTask {
        private boolean mForceDownload;

        @Nullable
        private String mMd5;
        private String mUrl;

        public DownloadTask(String str) {
            this.mUrl = str;
        }

        public DownloadTask(String str, @Nullable String str2) {
            this.mUrl = str;
            this.mMd5 = str2;
        }

        public void setForceDownload(boolean z) {
            this.mForceDownload = z;
        }

        public void setUrl(String str) {
            this.mUrl = str;
        }

        public void setMd5(@Nullable String str) {
            this.mMd5 = str;
        }

        public boolean isForceDownload() {
            return this.mForceDownload;
        }

        public String getUrl() {
            return this.mUrl;
        }

        @Nullable
        public String getMd5() {
            return this.mMd5;
        }
    }
}
