package com.taobao.downloader.util;

import android.content.Context;
import com.taobao.downloader.Configuration;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class MonitorUtil {

    public static class DownloadStat {
        public String biz;
        public long connectTime;
        public double downloadSpeed;
        public long downloadTime;
        public String error_code;
        public String error_msg;
        public boolean range;
        public long size;
        public long startTime = System.currentTimeMillis();
        public boolean success;
        public long traffic;
        public URL url;
    }

    public static void monitorSuccess(String str, String str2) {
        try {
            Context context = Configuration.sContext;
        } catch (Throwable unused) {
        }
    }

    public static void monitorFail(String str, String str2, String str3, String str4) {
        Context context = Configuration.sContext;
    }
}
