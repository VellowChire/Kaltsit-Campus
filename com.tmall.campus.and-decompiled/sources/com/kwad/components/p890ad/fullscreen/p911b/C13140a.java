package com.kwad.components.p890ad.fullscreen.p911b;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.fullscreen.p910a.C13138b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13140a {
    /* JADX INFO: renamed from: H */
    public static void m59976H(Context context) {
        C13141b c13141bM59977I = m59977I(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c13141bM59977I == null) {
            c13141bM59977I = new C13141b(jCurrentTimeMillis, 1);
        } else if (!c13141bM59977I.m59981m(jCurrentTimeMillis)) {
            c13141bM59977I.f55683kd = jCurrentTimeMillis;
            c13141bM59977I.f55684ke = 1;
        } else {
            c13141bM59977I.f55684ke++;
        }
        m59978a(context, c13141bM59977I);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m59979b(Context context, AdTemplate adTemplate) {
        C13141b c13141bM59977I = m59977I(context);
        return (c13141bM59977I == null || !c13141bM59977I.m59980Q(C13138b.m59973dg())) && C15133b.m69087ea(adTemplate);
    }

    /* JADX INFO: renamed from: a */
    private static void m59978a(Context context, C13141b c13141b) {
        if (context == null || c13141b == null) {
            C14994c.m68247d("FullScreenLocalHelper", "saveFullScreenLocalInfo illegal arguments.");
        } else {
            context.getSharedPreferences("ksadsdk_fullscreen_local_ad_count", 0).edit().putString("key_local_info", c13141b.toJson().toString()).apply();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: I */
    private static C13141b m59977I(Context context) {
        if (context == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(context.getSharedPreferences("ksadsdk_fullscreen_local_ad_count", 0).getString("key_local_info", null));
            C13141b c13141b = new C13141b();
            c13141b.parseJson(jSONObject);
            return c13141b;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }
}
