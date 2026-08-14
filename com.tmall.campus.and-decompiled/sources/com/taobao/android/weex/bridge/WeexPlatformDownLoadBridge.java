package com.taobao.android.weex.bridge;

import android.os.Build;
import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.taobao.android.alimuise.MUSTemplateManager;
import com.taobao.android.weex.downloader.DownloadCallback;
import com.taobao.android.weex.downloader.WeexPreDownloader;
import com.taobao.android.weex.west.MultipartUtility;
import com.taobao.android.weex.west.ZipUtils;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSMonitorInfo;
import com.taobao.android.weex_framework.downloader.IMUSTemplateManager;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformDownLoadBridge implements Serializable {
    private static native void nativeDownloadFail(long j, String str, String str2, long j2);

    private static native void nativeDownloadSuccess(long j, byte[] bArr, boolean z, String str, long j2);

    public static void uploadFile(String str, String str2) {
    }

    @CalledByNative
    public static boolean TryPreDownload(String str, final long j, final long j2, final long j3) {
        return WeexPreDownloader.tryPreDownload(str, new DownloadCallback() { // from class: com.taobao.android.weex.bridge.WeexPlatformDownLoadBridge.1
            @Override // com.taobao.android.weex.downloader.DownloadCallback
            public void onSuccess(IMUSTemplateManager.TemplateFile templateFile) {
                WeexPlatformDownLoadBridge.DownloadSuccess(j2, templateFile.getBinary(), templateFile.isCache(), templateFile.getZcacheInfo(), j);
            }

            @Override // com.taobao.android.weex.downloader.DownloadCallback
            public void onFailed(String str2, String str3) {
                WeexPlatformDownLoadBridge.DownloadFail(j3, str2, str3, j);
            }
        });
    }

    @CalledByNative
    public static void DownloadScript(String str, long j, long j2, long j3) {
        downloadInternal(str, j, j2, j3);
    }

    private static void downloadInternal(String str, final long j, final long j2, final long j3) {
        MUSTemplateManager.getInstance().downloadOrLoadCacheNoZCache(str, null, null, true, new MUSMonitorInfo(str, str), new IMUSTemplateManager.DownloadCallback() { // from class: com.taobao.android.weex.bridge.WeexPlatformDownLoadBridge.2
            @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
            public void onSuccess(IMUSTemplateManager.TemplateFile templateFile) {
                WeexPlatformDownLoadBridge.DownloadSuccess(j2, templateFile.getBinary(), templateFile.isCache(), templateFile.getRequestType(), j);
            }

            @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
            public void onFailed(String str2, String str3) {
                WeexPlatformDownLoadBridge.DownloadFail(j3, str2, str3, j);
            }
        });
    }

    public static void DownloadSuccess(long j, byte[] bArr, boolean z, String str, long j2) {
        try {
            nativeDownloadSuccess(j, bArr, z, str, j2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void DownloadFail(long j, String str, String str2, long j2) {
        try {
            nativeDownloadFail(j, str, str2, j2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.bridge.WeexPlatformDownLoadBridge$3 */
    public static class RunnableC203003 implements Runnable {
        final /* synthetic */ String[] val$testFile;
        final /* synthetic */ String val$url;

        public RunnableC203003(String str, String[] strArr) {
            this.val$url = str;
            this.val$testFile = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            MultipartUtility.uploadFileToServer(this.val$url, this.val$testFile, MUSEnvironment.getWXConfig().get("deviceModel") + SymbolExpUtil.SYMBOL_COMMA + MUSEnvironment.getWXConfig().get("ttid") + "&device=" + MUSEnvironment.getWXConfig().get("deviceModel") + "&platform=Android&sysversion=" + Build.VERSION.RELEASE);
        }
    }

    public static void zipFile(String str, String str2) {
        ZipUtils.zipFiles(str, str2);
    }
}
