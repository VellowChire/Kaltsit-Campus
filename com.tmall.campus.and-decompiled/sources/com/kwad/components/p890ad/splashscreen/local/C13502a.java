package com.kwad.components.p890ad.splashscreen.local;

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

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.local.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13502a extends C15131a {

    /* JADX INFO: renamed from: kc */
    private static SimpleDateFormat f57915kc = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: kd */
    public long f57916kd = 0;

    /* JADX INFO: renamed from: ke */
    public int f57917ke = 0;

    /* JADX INFO: renamed from: b */
    private static boolean m62355b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return f57915kc.format(new Date(j)).equals(f57915kc.format(new Date(j2)));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public static void m62354V(Context context) {
        String strM70875Vl = C15554ai.m70875Vl();
        C13502a c13502a = new C13502a();
        if (TextUtils.isEmpty(strM70875Vl)) {
            c13502a.f57917ke = 1;
            c13502a.f57916kd = System.currentTimeMillis();
            C15554ai.m70907al(context, c13502a.toJson().toString());
            return;
        }
        try {
            c13502a.parseJson(new JSONObject(strM70875Vl));
            if (m62355b(c13502a.f57916kd, System.currentTimeMillis())) {
                c13502a.f57917ke++;
            } else {
                c13502a.f57917ke = 1;
            }
            c13502a.f57916kd = System.currentTimeMillis();
            C15554ai.m70907al(context, c13502a.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }
}
