package com.taobao.android.weex;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.alimuise.MUSTemplateManager;
import com.taobao.android.weex.WeexScriptDownloader;
import com.taobao.android.weex_framework.downloader.IMUSTemplateManager;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class WeexScriptDownloaderImpl implements WeexScriptDownloader {

    public static class Holder {
        public static final WeexScriptDownloaderImpl INS = new WeexScriptDownloaderImpl();

        private Holder() {
        }
    }

    public static WeexScriptDownloaderImpl getInstance() {
        return Holder.INS;
    }

    public static class TemplateFileImpl implements WeexScriptDownloader.TemplateFile {
        private final byte[] mBinary;
        private final boolean mIsCache;
        private final String mUrl;

        public TemplateFileImpl(byte[] bArr, String str, boolean z) {
            this.mBinary = bArr;
            this.mUrl = str;
            this.mIsCache = z;
        }

        @Override // com.taobao.android.weex.WeexScriptDownloader.TemplateFile
        public byte[] getBinary() {
            return this.mBinary;
        }

        @Override // com.taobao.android.weex.WeexScriptDownloader.TemplateFile
        public String getUrl() {
            return this.mUrl;
        }

        @Override // com.taobao.android.weex.WeexScriptDownloader.TemplateFile
        public boolean isCache() {
            return this.mIsCache;
        }
    }

    @Override // com.taobao.android.weex.WeexScriptDownloader
    public boolean hasCache(String str) {
        return MUSTemplateManager.getInstance().hasCache(str);
    }

    @Override // com.taobao.android.weex.WeexScriptDownloader
    @Nullable
    public WeexScriptDownloader.TemplateFile loadTemplateCache(String str) {
        IMUSTemplateManager.TemplateFile templateFileLoadTemplateCache = MUSTemplateManager.getInstance().loadTemplateCache(str);
        if (templateFileLoadTemplateCache == null) {
            return null;
        }
        return new TemplateFileImpl(templateFileLoadTemplateCache.getBinary(), templateFileLoadTemplateCache.getUrl(), templateFileLoadTemplateCache.isCache());
    }

    @Override // com.taobao.android.weex.WeexScriptDownloader
    public void downloadOrLoadCache(WeexScriptDownloader.DownloadTask downloadTask, @NonNull final WeexScriptDownloader.DownloadCallback downloadCallback) {
        MUSTemplateManager.getInstance().downloadOrLoadCache(downloadTask.getUrl(), null, downloadTask.getMd5(), downloadTask.isForceDownload(), null, new IMUSTemplateManager.DownloadCallback() { // from class: com.taobao.android.weex.WeexScriptDownloaderImpl.1
            @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
            public void onSuccess(IMUSTemplateManager.TemplateFile templateFile) {
                downloadCallback.onSuccess(templateFile == null ? null : new TemplateFileImpl(templateFile.getBinary(), templateFile.getUrl(), templateFile.isCache()));
            }

            @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
            public void onFailed(String str, String str2) {
                downloadCallback.onFailed(str, str2);
            }
        });
    }
}
