package com.kwad.sdk.core.p1116f;

import android.content.Context;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.f.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15039b {
    public static String doSign(Context context, String str) {
        return KWEGIDDFP.doSign(context, str);
    }

    public static void handlePolicy(JSONObject jSONObject) {
        KWEGIDDFP.handlePolicy(jSONObject);
    }
}
