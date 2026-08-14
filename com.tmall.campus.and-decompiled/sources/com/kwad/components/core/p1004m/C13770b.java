package com.kwad.components.core.p1004m;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.m.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13770b {
    /* JADX INFO: renamed from: aA */
    public static boolean m63963aA(Context context) {
        boolean zM63961l;
        if (context == null) {
            return false;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("ksadsdk_local_ad_force_active", 0);
        C13769a c13769a = new C13769a();
        if (sharedPreferences.contains("ksadsdk_local_ad_force_active_data")) {
            String string = sharedPreferences.getString("ksadsdk_local_ad_force_active_data", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    c13769a.parseJson(new JSONObject(string));
                } catch (Exception e) {
                    C14994c.printStackTraceOnly(e);
                }
            }
            zM63961l = c13769a.m63961l(C14969e.m68131JZ(), C14969e.m68175Ka());
            C14994c.m68247d("LocalAdForceActiveHelper", "addCount contains success: " + zM63961l);
        } else {
            C14994c.m68247d("LocalAdForceActiveHelper", "addCount not contains");
            c13769a.m63962to();
            zM63961l = true;
        }
        if (zM63961l) {
            sharedPreferences.edit().putString("ksadsdk_local_ad_force_active_data", c13769a.toJson().toString()).apply();
        }
        return zM63961l;
    }
}
