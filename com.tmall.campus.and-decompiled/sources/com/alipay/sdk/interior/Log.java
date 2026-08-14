package com.alipay.sdk.interior;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p087u.C3777e;

/* JADX INFO: loaded from: classes2.dex */
public class Log {

    /* JADX INFO: renamed from: a */
    public static long f4904a;

    public interface ISdkLogCallback {
        void onLogLine(String str);
    }

    public static boolean forcedLogReport(Context context) {
        try {
            C3771b.m2902d().m2905a(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - f4904a < 600) {
                return false;
            }
            f4904a = jElapsedRealtime;
            C3718a.m2598a(context);
            return true;
        } catch (Exception e) {
            C3777e.m2955a(e);
            return false;
        }
    }

    public static void setupLogCallback(ISdkLogCallback iSdkLogCallback) {
        C3777e.m2952a(iSdkLogCallback);
    }
}
