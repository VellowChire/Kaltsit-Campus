package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.util.Log;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23217h {

    /* JADX INFO: renamed from: a */
    private static boolean f72452a = false;

    /* JADX INFO: renamed from: b */
    private static boolean f72453b;

    /* JADX INFO: renamed from: c */
    private static boolean f72454c;

    /* JADX INFO: renamed from: a */
    private static int m79521a(byte[] bArr, int i) {
        int iMin = Math.min(i + 4000, bArr.length - 1);
        for (int i2 = iMin; i2 > iMin + AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo; i2--) {
            if (bArr[i2] == 10) {
                return i2;
            }
        }
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    public static void m79522a(Exception exc) {
        if (!f72453b || f72454c || exc == null) {
            return;
        }
        Log.e("Monitor.Exception", "", exc);
    }

    /* JADX INFO: renamed from: a */
    public static void m79523a(String str, String str2) {
        if (!f72452a || f72454c) {
            return;
        }
        m79528b(str, str2, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m79524a(String str, String str2, Throwable th) {
        if (!f72453b || f72454c) {
            return;
        }
        m79528b(str, str2, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m79525a(boolean z) {
        f72454c = z;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79526a() {
        return f72453b;
    }

    /* JADX INFO: renamed from: b */
    public static void m79527b(String str, String str2) {
        if (!f72453b || f72454c) {
            return;
        }
        m79528b(str, str2, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m79528b(String str, String str2, Throwable th) {
        String str3 = null;
        if (str2 != null) {
            try {
                byte[] bytes = str2.getBytes();
                int length = bytes.length;
                if (length <= 4000) {
                    Log.i(str, str2, th);
                    return;
                }
                int i = 0;
                while (i < length + AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo) {
                    int iM79521a = m79521a(bytes, i);
                    int i2 = iM79521a - i;
                    Log.i(str, new String(bytes, i, i2), null);
                    if (i2 < 4000) {
                        iM79521a++;
                    }
                    i = iM79521a;
                }
                if (length <= i) {
                    return;
                } else {
                    str3 = new String(bytes, i, length - i);
                }
            } catch (Exception e) {
                m79522a(e);
                return;
            }
        }
        Log.i(str, str3, th);
    }

    /* JADX INFO: renamed from: b */
    public static void m79529b(boolean z) {
        f72453b = z;
    }
}
