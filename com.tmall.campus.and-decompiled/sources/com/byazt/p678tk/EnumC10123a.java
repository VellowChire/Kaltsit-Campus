package com.byazt.p678tk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tk.a */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC10123a {
    INSTANCE;


    /* JADX INFO: renamed from: a */
    public Map<String, C10124t> f45679a = new HashMap();

    EnumC10123a() {
    }

    /* JADX INFO: renamed from: vf */
    public C10124t m49303vf(String str) {
        return this.f45679a.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m49304vf(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
                C10124t c10124t = new C10124t(jSONObject2);
                this.f45679a.put(c10124t.m49310t(), c10124t);
            } catch (JSONException unused) {
            }
        }
    }
}
