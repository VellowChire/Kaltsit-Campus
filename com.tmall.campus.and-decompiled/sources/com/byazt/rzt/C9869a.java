package com.byazt.rzt;

import com.byazt.p271az.C7088k;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rzt.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 659, 63})
public class C9869a {

    /* JADX INFO: renamed from: a */
    public String f44366a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f44367dt;

    /* JADX INFO: renamed from: t */
    public String f44368t;

    /* JADX INFO: renamed from: vf */
    public C7088k f44369vf;

    /* JADX INFO: renamed from: vf */
    public static C9869a m47414vf() {
        return new C9869a();
    }

    /* JADX INFO: renamed from: vf */
    public static C9869a m47415vf(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        C7088k c7088kM44827vf = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            strOptString = jSONObject.optString("tag", null);
        } catch (Exception unused) {
            strOptString = null;
            strOptString2 = null;
        }
        try {
            strOptString2 = jSONObject.optString("label", null);
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("extra");
                try {
                    c7088kM44827vf = C9416vf.m44827vf(jSONObject.optJSONObject("material_meta"));
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                jSONObjectOptJSONObject = null;
            }
        } catch (Exception unused4) {
            strOptString2 = null;
            jSONObjectOptJSONObject = strOptString2;
        }
        return m47414vf().m47420vf(strOptString).m47416a(strOptString2).m47417a(jSONObjectOptJSONObject).m47419vf(c7088kM44827vf);
    }

    /* JADX INFO: renamed from: vf */
    public C9869a m47419vf(C7088k c7088k) {
        this.f44369vf = c7088k;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9869a m47420vf(String str) {
        this.f44366a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9869a m47416a(String str) {
        this.f44368t = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9869a m47417a(JSONObject jSONObject) {
        this.f44367dt = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m47418a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tag", this.f44366a);
            jSONObject.put("label", this.f44368t);
            JSONObject jSONObject2 = this.f44367dt;
            if (jSONObject2 != null) {
                jSONObject.put("extra", jSONObject2);
            }
            C7088k c7088k = this.f44369vf;
            if (c7088k != null) {
                jSONObject.put("material_meta", c7088k.m28288ll());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
