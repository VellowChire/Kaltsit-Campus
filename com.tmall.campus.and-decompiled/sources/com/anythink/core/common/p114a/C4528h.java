package com.anythink.core.common.p114a;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.a.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4528h {

    /* JADX INFO: renamed from: a */
    final String f11045a = C4528h.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    Map<String, Integer> f11046b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    Map<String, Integer> f11047c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    int f11048d = 0;

    /* JADX INFO: renamed from: e */
    int f11049e = 0;

    /* JADX INFO: renamed from: a */
    public final synchronized void m7869a(C4527g c4527g) {
        if (c4527g != null) {
            try {
                String strM7861b = c4527g.m7861b();
                int iM7865d = c4527g.m7865d();
                if (iM7865d == 4) {
                    m7870a(strM7861b);
                } else if (iM7865d == 6) {
                    m7872b(strM7861b);
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7870a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f11048d++;
            this.f11046b.put(str, Integer.valueOf(m7868a(this.f11046b, str) + 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m7872b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f11049e++;
            this.f11047c.put(str, Integer.valueOf(m7868a(this.f11047c, str) + 1));
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7871a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<Map.Entry<String, Integer>> it = this.f11046b.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    int iM7868a = m7868a(this.f11046b, key);
                    int iM7868a2 = m7868a(this.f11047c, key);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("dsp_id", key);
                    jSONObject2.put("show_c", iM7868a);
                    jSONObject2.put("click_c", iM7868a2);
                    jSONArray.put(jSONObject2);
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("ad_fc", jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m7868a(Map<String, Integer> map, String str) {
        Integer num;
        if (map == null || (num = map.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
