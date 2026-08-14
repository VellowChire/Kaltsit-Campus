package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 80})
public class C7119w {

    /* JADX INFO: renamed from: a */
    public String f29631a;

    /* JADX INFO: renamed from: dt */
    public String f29632dt;

    /* JADX INFO: renamed from: fo */
    public String f29633fo;

    /* JADX INFO: renamed from: g */
    public JSONArray f29634g;

    /* JADX INFO: renamed from: h */
    public HashMap<String, String> f29635h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public String f29636i;

    /* JADX INFO: renamed from: ju */
    public JSONArray f29637ju;

    /* JADX INFO: renamed from: l */
    public float f29638l;

    /* JADX INFO: renamed from: mj */
    public String f29639mj;

    /* JADX INFO: renamed from: t */
    public String f29640t;

    /* JADX INFO: renamed from: vf */
    public String f29641vf;

    /* JADX INFO: renamed from: w */
    public String f29642w;

    /* JADX INFO: renamed from: y */
    public String f29643y;

    /* JADX INFO: renamed from: z */
    public String f29644z;

    public C7119w() {
    }

    public C7119w(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m28928dt(jSONObject.optString("developer_name"));
        m28925a(jSONObject.optString("app_version"));
        m28926a(jSONObject.optJSONArray("permissions"));
        m28935i(jSONObject.optString("privacy_policy_url"));
        m28932g(jSONObject.optString("package_name"));
        m28930fo(jSONObject.optString("app_name"));
        m28943vf((float) jSONObject.optDouble("score", 0.0d));
        m28946vf(jSONObject.optJSONArray("creative_tags"));
        m28944vf(jSONObject.optString("permissions_url"));
        m28948w(jSONObject.optString("desc_url"));
        m28939mj(jSONObject.optString("reg_number"));
        m28950y(jSONObject.optString("reg_url"));
    }

    /* JADX INFO: renamed from: vf */
    public void m28945vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f29635h.put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public HashMap<String, String> m28942vf() {
        return this.f29635h;
    }

    /* JADX INFO: renamed from: a */
    public String m28924a() {
        return this.f29636i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28944vf(String str) {
        this.f29636i = str;
    }

    /* JADX INFO: renamed from: t */
    public float m28940t() {
        return this.f29638l;
    }

    /* JADX INFO: renamed from: vf */
    public void m28943vf(float f) {
        this.f29638l = f;
    }

    /* JADX INFO: renamed from: dt */
    public JSONArray m28927dt() {
        return this.f29637ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m28946vf(JSONArray jSONArray) {
        this.f29637ju = jSONArray;
    }

    /* JADX INFO: renamed from: i */
    public String m28934i() {
        return this.f29641vf;
    }

    /* JADX INFO: renamed from: a */
    public void m28925a(String str) {
        this.f29641vf = str;
    }

    /* JADX INFO: renamed from: w */
    public String m28947w() {
        return this.f29631a;
    }

    /* JADX INFO: renamed from: t */
    public void m28941t(String str) {
        this.f29631a = str;
    }

    /* JADX INFO: renamed from: mj */
    public String m28938mj() {
        return this.f29640t;
    }

    /* JADX INFO: renamed from: dt */
    public void m28928dt(String str) {
        this.f29640t = str;
    }

    /* JADX INFO: renamed from: y */
    public String m28949y() {
        return this.f29632dt;
    }

    /* JADX INFO: renamed from: i */
    public void m28935i(String str) {
        this.f29632dt = str;
    }

    /* JADX INFO: renamed from: g */
    public String m28931g() {
        return this.f29642w;
    }

    /* JADX INFO: renamed from: w */
    public void m28948w(String str) {
        this.f29642w = str;
    }

    /* JADX INFO: renamed from: fo */
    public String m28929fo() {
        return this.f29639mj;
    }

    /* JADX INFO: renamed from: mj */
    public void m28939mj(String str) {
        this.f29639mj = str;
    }

    /* JADX INFO: renamed from: z */
    public String m28951z() {
        return this.f29643y;
    }

    /* JADX INFO: renamed from: y */
    public void m28950y(String str) {
        this.f29643y = str;
    }

    /* JADX INFO: renamed from: l */
    public JSONArray m28937l() {
        return this.f29634g;
    }

    /* JADX INFO: renamed from: a */
    public void m28926a(JSONArray jSONArray) {
        this.f29634g = jSONArray;
    }

    /* JADX INFO: renamed from: ju */
    public String m28936ju() {
        return this.f29633fo;
    }

    /* JADX INFO: renamed from: g */
    public void m28932g(String str) {
        this.f29633fo = str;
    }

    /* JADX INFO: renamed from: h */
    public String m28933h() {
        return this.f29644z;
    }

    /* JADX INFO: renamed from: fo */
    public void m28930fo(String str) {
        this.f29644z = str;
    }
}
