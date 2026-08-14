package com.p1574uc.crashsdk.p1575a;

import android.util.Log;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23678g;
import com.p1574uc.crashsdk.JNIBridge;

/* JADX INFO: renamed from: com.uc.crashsdk.a.a */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public final class C23665a {
    /* JADX INFO: renamed from: a */
    public static void m81029a(String str) {
        if (C23678g.m81429M()) {
            Log.d("crashsdk", str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81032b(String str) {
        if (C23678g.m81429M()) {
            Log.w("crashsdk", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81030a(String str, String str2) {
        if (C23678g.m81429M()) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81031a(String str, String str2, Throwable th) {
        if (C23678g.m81429M()) {
            if (th == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81033b(String str, String str2) {
        if (C23673b.f73915d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81034c(String str, String str2) {
        if (C23673b.f73915d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m81035d(String str, String str2) {
        if (C23673b.f73915d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
