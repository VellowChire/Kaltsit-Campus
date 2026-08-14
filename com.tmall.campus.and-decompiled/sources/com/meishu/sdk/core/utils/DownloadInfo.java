package com.meishu.sdk.core.utils;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.io.File;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadInfo implements Serializable {
    public static final int STATUS_COMPLETE = 2;
    public static final int STATUS_INTERRUPTED = 1;
    public static final int STATUS_NONE = 0;
    private static final String TAG = "Download.DownloadInfo";
    public String cacheFile;
    public String deeplinkUrl;
    public String displayName;
    public String downloadFile;
    public String fileName;
    public String key;
    public int notificationId;
    public String packageName;
    public String[] reportDownloadStart;
    public String[] reportDownloadSuccess;
    public String[] reportInstallStart;
    public String[] reportInstallSucc;
    public String url;
    public int retryTime = 0;
    private Context context = AdSdk.getContext();
    public boolean downloadStartReported = false;
    public boolean downloadSuccessReported = false;
    public boolean installStartReported = false;
    public boolean installSuccessReported = false;
    public boolean hasNotifiedOpen = false;

    public DownloadInfo(String str, File file, String str2, InterfaceC16465c interfaceC16465c) {
        this.url = null;
        this.fileName = null;
        this.downloadFile = null;
        this.cacheFile = null;
        this.packageName = null;
        int i = 0;
        this.displayName = null;
        this.key = interfaceC16465c.toString();
        this.packageName = interfaceC16465c.mo72070a().getPackageName();
        this.url = str;
        this.displayName = str2;
        this.fileName = makeFileName(str);
        this.cacheFile = new File(file, this.fileName + ".TempFile").getAbsolutePath();
        this.downloadFile = new File(file, this.fileName).getAbsolutePath();
        String[] dn_start = interfaceC16465c.mo72070a().getDn_start();
        this.reportDownloadStart = dn_start;
        if (dn_start != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.reportDownloadStart;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = C16078f.m71855a(strArr[i2], interfaceC16465c);
                i2++;
            }
        }
        String[] dn_succ = interfaceC16465c.mo72070a().getDn_succ();
        this.reportDownloadSuccess = dn_succ;
        if (dn_succ != null) {
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.reportDownloadSuccess;
                if (i3 >= strArr2.length) {
                    break;
                }
                strArr2[i3] = C16078f.m71855a(strArr2[i3], interfaceC16465c);
                i3++;
            }
        }
        String[] dn_inst_start = interfaceC16465c.mo72070a().getDn_inst_start();
        this.reportInstallStart = dn_inst_start;
        if (dn_inst_start != null) {
            int i4 = 0;
            while (true) {
                String[] strArr3 = this.reportInstallStart;
                if (i4 >= strArr3.length) {
                    break;
                }
                strArr3[i4] = C16078f.m71855a(strArr3[i4], interfaceC16465c);
                i4++;
            }
        }
        String[] dn_inst_succ = interfaceC16465c.mo72070a().getDn_inst_succ();
        this.reportInstallSucc = dn_inst_succ;
        if (dn_inst_succ != null) {
            while (true) {
                String[] strArr4 = this.reportInstallSucc;
                if (i >= strArr4.length) {
                    break;
                }
                strArr4[i] = C16078f.m71855a(strArr4[i], interfaceC16465c);
                i++;
            }
        }
        this.deeplinkUrl = interfaceC16465c.mo72070a().getDeep_link();
    }

    private static final String makeFileName(String str) {
        try {
            return C16101m1.m71934a(MessageDigest.getInstance("MD5").digest(str.getBytes())).toLowerCase() + ".apk";
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "tempName.apk";
        }
    }

    public int downloadStatus() {
        if (new File(this.downloadFile).exists()) {
            return 2;
        }
        return new File(this.cacheFile).exists() ? 1 : 0;
    }

    public String getDisplayName() {
        String str = this.displayName;
        return str == null ? "" : str;
    }

    public void onDownloadFailed() {
        LogUtil.m71801d(TAG, "onDownloadFailed: 下载失败");
    }

    public void onDownloadStart() {
        if (this.downloadStartReported) {
            LogUtil.m71801d(TAG, "Report dn_start reported abandon(reported)");
            return;
        }
        this.downloadStartReported = true;
        String[] strArr = this.reportDownloadStart;
        if (strArr != null) {
            LogUtil.m71801d(TAG, "Report send dn_start");
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    C15973a.m71710a(this.context, str);
                }
            }
        }
        LogUtil.m71801d(TAG, "onDownloaded: 下载开始");
    }

    public void onDownloaded() {
        if (this.downloadSuccessReported) {
            LogUtil.m71801d(TAG, "Report dn_succ reported abandon(reported)");
            return;
        }
        this.downloadSuccessReported = true;
        String[] strArr = this.reportDownloadSuccess;
        if (strArr != null) {
            LogUtil.m71801d(TAG, "Report send dn_succ");
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    C15973a.m71710a(this.context, str);
                }
            }
        }
        LogUtil.m71801d(TAG, "onDownloaded: 下载完成");
    }

    public void onInstallStart() {
        if (this.installStartReported) {
            LogUtil.m71801d(TAG, "Report dn_inst_start abandon(reported)");
            return;
        }
        this.installStartReported = true;
        String[] strArr = this.reportInstallStart;
        if (strArr != null) {
            LogUtil.m71801d(TAG, "Report send dn_inst_start");
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    C15973a.m71710a(this.context, str);
                }
            }
        }
        LogUtil.m71801d(TAG, "onInstallStart: 开始安装");
    }

    public void onInstallSucc() {
        if (this.installSuccessReported) {
            LogUtil.m71801d(TAG, "Report dn_inst_succ abandon(reported)");
            return;
        }
        this.installSuccessReported = true;
        String[] strArr = this.reportInstallSucc;
        if (strArr != null) {
            LogUtil.m71801d(TAG, "Report send dn_inst_succ");
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    C15973a.m71710a(this.context, str);
                }
            }
        }
        LogUtil.m71801d(TAG, "onInstallStart: 安装成功");
    }

    public String toString() {
        return String.format("DownloadInfo: DisplayName: %s\r\nUrl: %s\r\nDownloadFile:%s", this.displayName, this.url, this.downloadFile);
    }
}
