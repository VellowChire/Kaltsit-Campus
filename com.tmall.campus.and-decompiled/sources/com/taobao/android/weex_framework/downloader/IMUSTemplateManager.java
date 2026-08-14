package com.taobao.android.weex_framework.downloader;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex_framework.MUSMonitorInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IMUSTemplateManager {

    public interface DownloadCallback {
        @AnyThread
        void onFailed(String str, String str2);

        @AnyThread
        void onSuccess(TemplateFile templateFile);
    }

    public static class TemplateTasksResult {
        public long allTime;
        public int downloadCount;
        public int downloadSuccessCount;

        @NonNull
        public final Map<String, TemplateFile> result = new HashMap();
    }

    @AnyThread
    void clearAllCache();

    void clearLocalReplace();

    @AnyThread
    void downloadOrLoadCache(String str, @Nullable String str2, @Nullable String str3, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull DownloadCallback downloadCallback);

    @AnyThread
    void downloadOrLoadCache(String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull DownloadCallback downloadCallback);

    @AnyThread
    void downloadOrLoadCacheNoZCache(String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull DownloadCallback downloadCallback);

    @AnyThread
    String dumpTemplateRecordInfo();

    Map<String, String> getLocalReplaceSnapshot();

    @WorkerThread
    boolean hasCache(String str);

    @WorkerThread
    boolean hasPreBuild(String str);

    boolean isForceDownload();

    boolean isForcePreBuild();

    boolean isLocalReplace(MUSMonitorInfo mUSMonitorInfo);

    boolean isSkipMd5Check();

    @WorkerThread
    TemplateTasksResult lazyDownloadOrLoadCache(List<DownloadTask> list, long j, @Nullable MUSMonitorInfo mUSMonitorInfo);

    @Nullable
    @WorkerThread
    TemplateFile loadTemplateCache(String str);

    @Nullable
    @WorkerThread
    TemplateFile loadTemplateCacheWithPreBuild(String str, String str2);

    @Nullable
    @WorkerThread
    TemplateFile loadTemplatePreBuild(String str);

    @Deprecated
    void removeCache(String str);

    @AnyThread
    void setForceDownload(boolean z);

    @AnyThread
    void setForceUsePreBuild(boolean z);

    void setLocalReplace(String str, @Nullable String str2);

    @AnyThread
    void setPreBuildAssets(String str, String str2);

    @AnyThread
    void setSkipCheckMd5(boolean z);

    @WorkerThread
    TemplateTasksResult syncDownloadOrLoadCache(List<DownloadTask> list, long j, @Nullable MUSMonitorInfo mUSMonitorInfo);

    public static class DownloadTask {

        @Nullable
        public String md5;

        @Nullable
        public String tItemType;
        public String url;

        public DownloadTask(String str, @Nullable String str2, @Nullable String str3) {
            this.url = str;
            this.tItemType = str2;
            this.md5 = str3;
        }

        public DownloadTask(String str) {
            this.url = str;
        }
    }

    public static class TemplateFile {
        private final byte[] binary;
        private final boolean isCache;
        private final boolean isPreBuild;
        private final String replaceUrl;
        private final String requestType;
        private final String url;
        private final String zcacheInfo;

        public byte[] getBinary() {
            return this.binary;
        }

        public String getUrl() {
            return this.url;
        }

        public boolean isPreBuild() {
            return this.isPreBuild;
        }

        public boolean isCache() {
            return this.isCache;
        }

        public String getRequestType() {
            return this.requestType;
        }

        public String getZcacheInfo() {
            return this.zcacheInfo;
        }

        public static TemplateFile cache(byte[] bArr, String str) {
            return cache(bArr, str, "unknow");
        }

        public static TemplateFile cache(byte[] bArr, String str, String str2) {
            return new TemplateFile(bArr, str, false, true, null, str2, null);
        }

        public static TemplateFile cache(byte[] bArr, String str, String str2, String str3) {
            return new TemplateFile(bArr, str, false, true, null, str2, str3);
        }

        public static TemplateFile download(byte[] bArr, String str) {
            return download(bArr, str, "none");
        }

        public static TemplateFile download(byte[] bArr, String str, String str2) {
            return new TemplateFile(bArr, str, false, false, null, str2, null);
        }

        public static TemplateFile download(byte[] bArr, String str, String str2, String str3) {
            return new TemplateFile(bArr, str, false, false, null, str2, str3);
        }

        public static TemplateFile replaced(byte[] bArr, String str, String str2) {
            return new TemplateFile(bArr, str, false, false, str2, "weex_cache", null);
        }

        public static TemplateFile preBuild(byte[] bArr, String str) {
            return preBuild(bArr, str, "none");
        }

        public static TemplateFile preBuild(byte[] bArr, String str, String str2) {
            return new TemplateFile(bArr, str, true, false, null, str2, null);
        }

        private TemplateFile(byte[] bArr, String str, boolean z, boolean z2, String str2, String str3, String str4) {
            this.binary = bArr;
            this.url = str;
            this.isPreBuild = z;
            this.isCache = z2;
            this.replaceUrl = str2;
            this.requestType = str3;
            this.zcacheInfo = str4;
        }

        public boolean isReplaced() {
            return this.replaceUrl != null;
        }

        public String getReplaceUrl() {
            return this.replaceUrl;
        }
    }
}
