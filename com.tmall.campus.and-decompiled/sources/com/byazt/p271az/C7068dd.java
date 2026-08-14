package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.dd */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 59})
public class C7068dd {

    /* JADX INFO: renamed from: a */
    public int f28896a;

    /* JADX INFO: renamed from: dt */
    public int f28897dt;

    /* JADX INFO: renamed from: i */
    public int f28898i;

    /* JADX INFO: renamed from: t */
    public long f28899t;

    /* JADX INFO: renamed from: vf */
    public int f28900vf;

    /* JADX INFO: renamed from: vf */
    public static C7068dd m27744vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7068dd c7068dd = new C7068dd();
        c7068dd.f28900vf = jSONObject.optInt("auth_type");
        c7068dd.f28896a = jSONObject.optInt("auth_time");
        c7068dd.f28899t = jSONObject.optLong("auth_out_time");
        c7068dd.f28897dt = jSONObject.optInt("video_open_deeplink");
        c7068dd.f28898i = jSONObject.optInt("reject_in");
        return c7068dd;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m27749vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auth_type", this.f28900vf);
            jSONObject.put("auth_time", this.f28896a);
            jSONObject.put("auth_out_time", this.f28899t);
            jSONObject.put("video_open_deeplink", this.f28897dt);
            jSONObject.put("reject_in", this.f28898i);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public int m27745a() {
        return this.f28900vf;
    }

    /* JADX INFO: renamed from: t */
    public int m27748t() {
        return this.f28896a;
    }

    /* JADX INFO: renamed from: dt */
    public int m27746dt() {
        return this.f28897dt;
    }

    /* JADX INFO: renamed from: i */
    public long m27747i() {
        return this.f28899t;
    }

    /* JADX INFO: renamed from: w */
    public int m27750w() {
        return this.f28898i;
    }
}
