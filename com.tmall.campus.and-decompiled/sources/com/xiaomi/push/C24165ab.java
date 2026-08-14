package com.xiaomi.push;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.File;

/* JADX INFO: renamed from: com.xiaomi.push.ab */
/* JADX INFO: loaded from: classes8.dex */
public class C24165ab {
    /* JADX INFO: renamed from: a */
    public static long m84010a() {
        File externalStorageDirectory;
        if (!m84012b() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null && !TextUtils.isEmpty(externalStorageDirectory.getPath())) {
            try {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                return ((long) statFs.getBlockSize()) * (((long) statFs.getAvailableBlocks()) - 4);
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84011a() {
        try {
            return Environment.getExternalStorageState().equals("removed");
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m84012b() {
        try {
            return true ^ Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            Log.e("XMPush-", "check SDCard is busy: " + e);
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m84013c() {
        return m84010a() <= 102400;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m84014d() {
        return (m84012b() || m84013c() || m84011a()) ? false : true;
    }
}
