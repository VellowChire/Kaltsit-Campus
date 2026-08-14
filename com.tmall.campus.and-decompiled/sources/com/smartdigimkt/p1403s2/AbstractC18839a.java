package com.smartdigimkt.p1403s2;

import com.smartdigimkt.p1428w2.C19172a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.s2.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18839a {
    /* JADX INFO: renamed from: a */
    public static void m77586a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            C19172a.m78099a().m78103a(obj, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77588b(Object obj, String str) {
        try {
            C19172a.m78099a().m78106b(obj, str);
        } catch (Exception e) {
            m77586a(obj, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77587a(Object obj, JSONObject jSONObject) {
        try {
            new JSONObject().put("data", jSONObject);
            C19172a.m78099a().m78106b(obj, jSONObject.toString());
        } catch (Exception e) {
            m77586a(obj, e.getMessage());
        }
    }
}
