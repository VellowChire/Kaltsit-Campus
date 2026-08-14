package com.byazt.aze;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aze.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 68})
public class C7138lg {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m29191vf(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inner_app_used", m29183a(context));
            jSONObject.put("inner_free", m29182a());
            jSONObject.put("inner_total", m29187t());
            jSONObject.put("sdcard_app_used", m29188t(context));
            jSONObject.put("sdcard_free", m29185dt());
            jSONObject.put("sdcard_total", m29186i());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static long m29183a(Context context) {
        try {
            return m29189t(C9151a.m42946vf(context).getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m29182a() {
        try {
            return m29184a(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    private static long m29187t() {
        try {
            return m29190vf(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    private static long m29188t(Context context) {
        File fileM42947vf;
        try {
            if (!m29192vf() || (fileM42947vf = C9151a.m42947vf(context, null)) == null) {
                return 0L;
            }
            return m29189t(fileM42947vf.getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static long m29185dt() {
        try {
            if (m29192vf()) {
                return Environment.getExternalStorageDirectory().getFreeSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    private static long m29186i() {
        try {
            if (m29192vf()) {
                return Environment.getExternalStorageDirectory().getTotalSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29192vf() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* JADX INFO: renamed from: vf */
    public static long m29190vf(File file) {
        try {
            return new StatFs(file.getPath()).getTotalBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m29184a(File file) {
        try {
            return new StatFs(file.getPath()).getFreeBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    public static long m29189t(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = m29189t(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }
}
