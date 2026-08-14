package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.wh */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1199})
public class C7120wh {

    /* JADX INFO: renamed from: a */
    public int f29645a;

    /* JADX INFO: renamed from: dt */
    public String f29646dt;

    /* JADX INFO: renamed from: i */
    public int f29647i;

    /* JADX INFO: renamed from: mj */
    public String f29648mj;

    /* JADX INFO: renamed from: t */
    public String f29649t;

    /* JADX INFO: renamed from: vf */
    public String f29650vf;

    /* JADX INFO: renamed from: w */
    public int f29651w;

    /* JADX INFO: renamed from: y */
    public String f29652y;

    /* JADX INFO: renamed from: vf */
    public String m28965vf() {
        return this.f29650vf;
    }

    /* JADX INFO: renamed from: a */
    public int m28953a() {
        return this.f29645a;
    }

    /* JADX INFO: renamed from: vf */
    public void m28967vf(String str) {
        this.f29650vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m28966vf(int i) {
        this.f29645a = i;
    }

    /* JADX INFO: renamed from: t */
    public String m28962t() {
        return this.f29649t;
    }

    /* JADX INFO: renamed from: a */
    public void m28955a(String str) {
        this.f29649t = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m28956dt() {
        return this.f29646dt;
    }

    /* JADX INFO: renamed from: t */
    public void m28964t(String str) {
        this.f29646dt = str;
    }

    /* JADX INFO: renamed from: i */
    public int m28959i() {
        return this.f29647i;
    }

    /* JADX INFO: renamed from: a */
    public void m28954a(int i) {
        this.f29647i = i;
    }

    /* JADX INFO: renamed from: w */
    public int m28968w() {
        return this.f29651w;
    }

    /* JADX INFO: renamed from: t */
    public void m28963t(int i) {
        this.f29651w = i;
    }

    /* JADX INFO: renamed from: mj */
    public String m28961mj() {
        return this.f29648mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m28957dt(String str) {
        this.f29648mj = str;
    }

    /* JADX INFO: renamed from: y */
    public String m28969y() {
        return this.f29652y;
    }

    /* JADX INFO: renamed from: i */
    public void m28960i(String str) {
        this.f29652y = str;
    }

    public String toString() {
        return m28958g().toString();
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m28958g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wc_skip_type", m28953a());
            jSONObject.put("wc_miniapp_link", m28965vf());
            jSONObject.put("adv_id", m28962t());
            jSONObject.put("site_id", m28956dt());
            jSONObject.put("wc_open_method", m28968w());
            jSONObject.put("wc_miniapp_sdk", m28961mj());
            jSONObject.put("wc_appid", m28969y());
        } catch (Throwable th) {
            C8826qa.m41120a("toString failed:" + th.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static C7120wh m28952vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7120wh c7120wh = new C7120wh();
        try {
            c7120wh.m28966vf(jSONObject.optInt("wc_skip_type"));
            c7120wh.m28967vf(jSONObject.optString("wc_miniapp_link"));
            c7120wh.m28955a(jSONObject.optString("adv_id"));
            c7120wh.m28964t(jSONObject.optString("site_id"));
            c7120wh.m28963t(jSONObject.optInt("wc_open_method"));
            c7120wh.m28957dt(jSONObject.optString("wc_miniapp_sdk"));
            c7120wh.m28960i(jSONObject.optString("wc_appid"));
        } catch (Throwable th) {
            C8826qa.m41120a("parse WechatData failed:" + th.getMessage());
        }
        return c7120wh;
    }
}
