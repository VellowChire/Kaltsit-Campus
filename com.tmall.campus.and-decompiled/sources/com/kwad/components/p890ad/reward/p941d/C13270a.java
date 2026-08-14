package com.kwad.components.p890ad.reward.p941d;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13270a {
    /* JADX INFO: renamed from: b */
    private static boolean m60973b(long j, long j2) {
        return j > 0 && j2 > 0 && j / 2460601000L == j2 / 2460601000L;
    }

    /* JADX INFO: renamed from: c */
    private static void m60975c(@NonNull Context context, int i) {
        int iM70936ds = C15554ai.m70936ds(context);
        if (iM70936ds % i == 0) {
            C15554ai.m70957m(context, 1);
        } else {
            C15554ai.m70957m(context, iM70936ds + 1);
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m60976d(@NonNull Context context, int i) {
        return i != 0 && C15554ai.m70936ds(context) % i == 0;
    }

    /* JADX INFO: renamed from: S */
    public static void m60972S(@NonNull Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C13271b c13271b = new C13271b();
        String strM70937dt = C15554ai.m70937dt(context);
        int i = 0;
        if (!TextUtils.isEmpty(strM70937dt)) {
            try {
                c13271b.parseJson(new JSONObject(strM70937dt));
                if (m60973b(c13271b.f56569kd, jCurrentTimeMillis)) {
                    i = c13271b.f56570vn;
                }
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        c13271b.f56569kd = jCurrentTimeMillis;
        c13271b.f56570vn = i + 1;
        C15554ai.m70905aj(context, c13271b.toJson().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m60977e(@NonNull Context context, int i) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C13271b c13271b = new C13271b();
        String strM70937dt = C15554ai.m70937dt(context);
        if (!TextUtils.isEmpty(strM70937dt)) {
            try {
                c13271b.parseJson(new JSONObject(strM70937dt));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
            i2 = m60973b(c13271b.f56569kd, jCurrentTimeMillis) ? c13271b.f56570vn : 0;
        }
        return i2 < i;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m60974b(@NonNull Context context, AdInfo adInfo) {
        if (!C15132a.m68803aM(adInfo)) {
            return false;
        }
        int iMax = Math.max(C15132a.m68804aN(adInfo) + 1, 1);
        boolean zM60976d = m60976d(context, iMax);
        m60975c(context, iMax);
        return zM60976d && m60977e(context, C15132a.m68805aO(adInfo));
    }
}
