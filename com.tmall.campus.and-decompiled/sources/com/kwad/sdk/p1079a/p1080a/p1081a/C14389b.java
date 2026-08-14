package com.kwad.sdk.p1079a.p1080a.p1081a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14389b {
    public static int auj = 0;

    /* JADX INFO: renamed from: vL */
    public static long f59559vL = -1;

    /* JADX INFO: renamed from: m */
    private static boolean m66312m(long j) {
        return m66311ir() > 0 && j > 0 && m66311ir() / 2460601000L == j / 2460601000L;
    }

    /* JADX INFO: renamed from: J */
    public static void m66309J(Context context) {
        C14388a c14388a = new C14388a();
        if (m66312m(System.currentTimeMillis())) {
            auj++;
        } else {
            auj = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f59559vL = jCurrentTimeMillis;
        c14388a.auj = auj;
        c14388a.f59558kd = jCurrentTimeMillis;
        C15554ai.m70915at(context, c14388a.toJson().toString());
    }

    /* JADX INFO: renamed from: ir */
    private static long m66311ir() {
        long j = f59559vL;
        if (j != -1) {
            return j;
        }
        String strM70885Vv = C15554ai.m70885Vv();
        if (TextUtils.isEmpty(strM70885Vv)) {
            return 0L;
        }
        C14388a c14388a = new C14388a();
        try {
            c14388a.parseJson(new JSONObject(strM70885Vv));
            f59559vL = c14388a.f59558kd;
            auj = c14388a.auj;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        return f59559vL;
    }

    /* JADX INFO: renamed from: dV */
    public static int m66310dV() {
        if (!m66312m(System.currentTimeMillis())) {
            auj = 0;
        }
        return auj;
    }
}
