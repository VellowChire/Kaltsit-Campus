package com.smartdigimkt.p1297b3;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.b3.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17551r {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f65145a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f65146b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final synchronized void m76516a(C17550q c17550q) {
        try {
            c17550q.toString();
            String str = TextUtils.isEmpty(c17550q.f65141b) ? "" : c17550q.f65141b;
            int i = c17550q.f65143d;
            if (i == 4) {
                m76519b(str);
            } else if (i == 6) {
                m76517a(str);
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m76519b(String str) {
        Integer num;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap concurrentHashMap = this.f65145a;
                this.f65145a.put(str, Integer.valueOf(((concurrentHashMap == null || (num = (Integer) concurrentHashMap.get(str)) == null) ? 0 : num.intValue()) + 1));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76517a(String str) {
        Integer num;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap concurrentHashMap = this.f65146b;
                this.f65146b.put(str, Integer.valueOf(((concurrentHashMap == null || (num = (Integer) concurrentHashMap.get(str)) == null) ? 0 : num.intValue()) + 1));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76518a(JSONObject jSONObject) {
        Integer num;
        Integer num2;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f65145a.entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                ConcurrentHashMap concurrentHashMap = this.f65145a;
                int iIntValue = 0;
                int iIntValue2 = (concurrentHashMap == null || (num2 = (Integer) concurrentHashMap.get(str)) == null) ? 0 : num2.intValue();
                ConcurrentHashMap concurrentHashMap2 = this.f65146b;
                if (concurrentHashMap2 != null && (num = (Integer) concurrentHashMap2.get(str)) != null) {
                    iIntValue = num.intValue();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("dsp_id", str);
                jSONObject2.put("show_c", iIntValue2);
                jSONObject2.put("click_c", iIntValue);
                jSONArray.put(jSONObject2);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("ad_fc", jSONArray);
            }
        } catch (Throwable unused) {
        }
    }
}
