package com.byazt.p763xd;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, 63})
public final class C10663a {

    /* JADX INFO: renamed from: a */
    public String f48611a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f48612dt;

    /* JADX INFO: renamed from: vf */
    public boolean f48615vf;

    /* JADX INFO: renamed from: t */
    public long f48614t = 0;

    /* JADX INFO: renamed from: i */
    public boolean f48613i = C10664dt.f48616a;

    /* JADX INFO: renamed from: vf */
    public static C10663a m52096vf(JSONObject jSONObject) {
        C10663a c10663a = new C10663a();
        if (jSONObject != null) {
            c10663a.m52101vf(jSONObject.optString("ec_mall_back_url"));
            c10663a.f48615vf = jSONObject.optBoolean("sub_process", false);
            c10663a.f48614t = jSONObject.optLong("init_delay", C10664dt.f48620vf);
            c10663a.f48612dt = jSONObject.optJSONObject("live_tob_init_extra");
            c10663a.m52101vf(jSONObject.optString("ec_mall_back_url"));
            c10663a.f48613i = jSONObject.optBoolean("init_after_click", C10664dt.f48616a);
        }
        return c10663a;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ec_mall_back_url", this.f48611a);
            jSONObject.put("sub_process", this.f48615vf);
            jSONObject.put("init_delay", this.f48614t);
            jSONObject.put("live_tob_init_extra", this.f48612dt);
            jSONObject.put("init_after_click", this.f48613i);
        } catch (Exception e) {
            C8826qa.m41123a("AppLiveConfig", e);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52102vf() {
        return this.f48615vf;
    }

    /* JADX INFO: renamed from: a */
    public long m52097a() {
        return this.f48614t;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m52100t() {
        return this.f48612dt;
    }

    /* JADX INFO: renamed from: dt */
    public String m52098dt() {
        return this.f48611a;
    }

    /* JADX INFO: renamed from: vf */
    public void m52101vf(String str) {
        this.f48611a = str;
    }

    /* JADX INFO: renamed from: i */
    public boolean m52099i() {
        return this.f48613i;
    }
}
