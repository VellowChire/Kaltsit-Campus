package com.kwad.components.p890ad.reward.p945h;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13295a {

    /* JADX INFO: renamed from: vL */
    public static long f56740vL = -1;

    /* JADX INFO: renamed from: vM */
    public static int f56741vM;

    /* JADX INFO: renamed from: m */
    private static boolean m61160m(long j) {
        return m61159ir() > 0 && j > 0 && m61159ir() / 2460601000L == j / 2460601000L;
    }

    /* JADX INFO: renamed from: J */
    public static void m61157J(Context context) {
        C13296b c13296b = new C13296b();
        if (m61160m(System.currentTimeMillis())) {
            f56741vM++;
        } else {
            f56741vM = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f56740vL = jCurrentTimeMillis;
        c13296b.f56743vN = f56741vM;
        c13296b.f56742kd = jCurrentTimeMillis;
        C15554ai.m70906ak(context, c13296b.toJson().toString());
    }

    /* JADX INFO: renamed from: ir */
    private static long m61159ir() {
        long j = f56740vL;
        if (j != -1) {
            return j;
        }
        String strM70874Vk = C15554ai.m70874Vk();
        if (TextUtils.isEmpty(strM70874Vk)) {
            return 0L;
        }
        C13296b c13296b = new C13296b();
        try {
            c13296b.parseJson(new JSONObject(strM70874Vk));
            f56740vL = c13296b.f56742kd;
            f56741vM = c13296b.f56743vN;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        return f56740vL;
    }

    /* JADX INFO: renamed from: dV */
    public static int m61158dV() {
        if (!m61160m(System.currentTimeMillis())) {
            f56741vM = 0;
        }
        return f56741vM;
    }
}
