package com.p1574uc.webview.internal.stats;

import android.text.TextUtils;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.export.extension.IStatsHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23821a {

    /* JADX INFO: renamed from: a */
    private static final String f74819a = "a";

    /* JADX INFO: renamed from: a */
    public static boolean m82304a(List<C23824d> list) {
        if (IStatsHandler.Instance.get() == null) {
            Log.m81514b();
            return false;
        }
        boolean z = !EnvInfo.m81487g();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lt", "ev");
            jSONObject.put("ct", "corepv");
            HashMap map = new HashMap();
            C23829i.m82347a();
            C23829i.m82349a(map);
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            JSONArray jSONArray = new JSONArray();
            for (C23824d c23824d : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ev_ac", c23824d.f74840a);
                for (Map.Entry<String, String> entry2 : c23824d.f74841b.entrySet()) {
                    jSONObject2.put(entry2.getKey(), entry2.getValue());
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("items", jSONArray);
            jSONObject.put("stat_size", String.valueOf(jSONObject.toString().length()));
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                z |= !r0.stat(r10);
                Log.m81514b();
            }
        } catch (Throwable th) {
            Log.m81522w(f74819a, "IStatsHandler failed", th);
        }
        return !z;
    }
}
