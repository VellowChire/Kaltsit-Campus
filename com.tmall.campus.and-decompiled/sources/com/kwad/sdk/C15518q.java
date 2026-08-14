package com.kwad.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.anythink.core.common.p119f.C4581f;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.sdk.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15518q {
    private static boolean aGQ;
    private static long aGz;

    /* JADX INFO: renamed from: He */
    public static void m70604He() {
        if (aGQ) {
            return;
        }
        aGQ = true;
        aGz = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: s */
    public static void m70612s(Throwable th) {
        m70605a(th, Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: a */
    public static void m70605a(Throwable th, String str) {
        try {
            C15477p.m70459a(C15673a.buG, str);
            C13589a.reportSdkCaughtException(th);
        } catch (Throwable unused) {
        }
        m70608bi(ServiceProvider.m70651Ud());
        C14994c.m68247d("SDKRevertHelper", "onInitError revert");
    }

    /* JADX INFO: renamed from: bh */
    public static void m70607bh(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aGz;
        C14994c.m68247d("SDKRevertHelper", "onException revert time: " + jElapsedRealtime);
        if (jElapsedRealtime < 10000) {
            m70608bi(context);
        }
    }

    /* JADX INFO: renamed from: bi */
    private static void m70608bi(Context context) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putString("curversion", "").putBoolean("initFail", true).apply();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: bj */
    public static void m70609bj(Context context) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putBoolean("initFail", false).apply();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: bk */
    public static boolean m70610bk(Context context) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getBoolean("initFail", false);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m70606b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getString(str, str2);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return str2;
        }
    }

    public static void checkInitSDK(Context context) {
        try {
            if (C15472o.m70427Gs().m70448Fx()) {
                return;
            }
            KsAdSDK.init(context, m70611bl(context));
        } catch (Throwable th) {
            C13589a.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bl */
    private static SdkConfig m70611bl(Context context) {
        SdkConfig sdkConfigCreate;
        try {
            sdkConfigCreate = SdkConfig.create(m70606b(context, C4581f.a.f12026a, ""));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            sdkConfigCreate = null;
        }
        return sdkConfigCreate == null ? new SdkConfig.Builder().build() : sdkConfigCreate;
    }
}
