package com.kwad.components.p890ad.interstitial.p923c;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15554ai;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.c.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13185b extends C15131a {

    /* JADX INFO: renamed from: kc */
    private static SimpleDateFormat f55926kc = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: kd */
    public long f55927kd = -1;

    /* JADX INFO: renamed from: mA */
    public int f55928mA = 0;

    /* JADX INFO: renamed from: mB */
    public int f55929mB = 0;

    /* JADX INFO: renamed from: b */
    private static boolean m60218b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return f55926kc.format(new Date(j)).equals(f55926kc.format(new Date(j2)));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static void m60216J(Context context) {
        String strM70873Vj = C15554ai.m70873Vj();
        C13185b c13185b = new C13185b();
        if (TextUtils.isEmpty(strM70873Vj)) {
            c13185b.f55928mA = 1;
            c13185b.f55927kd = System.currentTimeMillis();
            C15554ai.m70904ai(context, c13185b.toJson().toString());
            return;
        }
        try {
            c13185b.parseJson(new JSONObject(strM70873Vj));
            if (m60218b(c13185b.f55927kd, System.currentTimeMillis())) {
                c13185b.f55928mA++;
            } else {
                c13185b.f55928mA = 1;
                c13185b.f55929mB = 0;
                c13185b.f55927kd = System.currentTimeMillis();
            }
            C15554ai.m70904ai(context, c13185b.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m60217K(Context context) {
        String strM70873Vj = C15554ai.m70873Vj();
        C13185b c13185b = new C13185b();
        if (TextUtils.isEmpty(strM70873Vj)) {
            c13185b.f55929mB = 1;
            c13185b.f55927kd = System.currentTimeMillis();
            C15554ai.m70904ai(context, c13185b.toJson().toString());
            return;
        }
        try {
            c13185b.parseJson(new JSONObject(strM70873Vj));
            if (m60218b(c13185b.f55927kd, System.currentTimeMillis())) {
                c13185b.f55929mB++;
            } else {
                c13185b.f55929mB = 1;
                c13185b.f55928mA = 0;
                c13185b.f55927kd = System.currentTimeMillis();
            }
            C15554ai.m70904ai(context, c13185b.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: dV */
    public static int m60219dV() {
        String strM70873Vj = C15554ai.m70873Vj();
        if (TextUtils.isEmpty(strM70873Vj)) {
            return 0;
        }
        C13185b c13185b = new C13185b();
        try {
            c13185b.parseJson(new JSONObject(strM70873Vj));
            return c13185b.f55928mA;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: dW */
    public static int m60220dW() {
        String strM70873Vj = C15554ai.m70873Vj();
        if (TextUtils.isEmpty(strM70873Vj)) {
            return 0;
        }
        C13185b c13185b = new C13185b();
        try {
            c13185b.parseJson(new JSONObject(strM70873Vj));
            return c13185b.f55929mB;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 0;
        }
    }
}
