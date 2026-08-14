package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.g1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12631g1 {

    /* JADX INFO: renamed from: c */
    public static C12631g1 f53301c;

    /* JADX INFO: renamed from: a */
    public Context f53302a;

    /* JADX INFO: renamed from: b */
    public final Object f53303b = new Object();

    /* JADX INFO: renamed from: a */
    public static C12631g1 m56807a() {
        if (f53301c == null) {
            m56808b();
        }
        return f53301c;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m56808b() {
        if (f53301c == null) {
            f53301c = new C12631g1();
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m56809a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                C12672y.m57052b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m56810a(Context context) {
        synchronized (this.f53303b) {
            try {
                if (this.f53302a != null) {
                    return;
                }
                this.f53302a = context;
                C12633h0.m56816a().m56818a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56811a(String str, int i) {
        C12633h0.m56816a().m56819a(str, i);
    }

    /* JADX INFO: renamed from: a */
    public void m56812a(String str, int i, String str2, LinkedHashMap<String, String> linkedHashMap) {
        C12633h0.m56816a().m56820a(str, i, str2, m56809a(linkedHashMap));
    }

    /* JADX INFO: renamed from: a */
    public void m56813a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            C12633h0.m56816a().m56820a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            C12672y.m57060f("hmsSdk", "onEvent():JSON structure Exception!");
        }
    }
}
