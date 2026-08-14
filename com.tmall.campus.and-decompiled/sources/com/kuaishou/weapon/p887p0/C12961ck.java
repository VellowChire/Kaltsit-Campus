package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ck */
/* JADX INFO: loaded from: classes5.dex */
public class C12961ck {

    /* JADX INFO: renamed from: a */
    private String f54392a;

    /* JADX INFO: renamed from: b */
    private String f54393b;

    /* JADX INFO: renamed from: c */
    private String f54394c;

    /* JADX INFO: renamed from: d */
    private String f54395d;

    /* JADX INFO: renamed from: e */
    private String f54396e;

    /* JADX INFO: renamed from: f */
    private String f54397f;

    /* JADX INFO: renamed from: g */
    private String f54398g;

    /* JADX INFO: renamed from: h */
    private String f54399h;

    /* JADX INFO: renamed from: i */
    private String f54400i;

    /* JADX INFO: renamed from: j */
    private String f54401j;

    /* JADX INFO: renamed from: k */
    private String f54402k;

    /* JADX INFO: renamed from: l */
    private String f54403l;

    public C12961ck(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        this.f54400i = sb.toString();
        this.f54394c = str;
        this.f54398g = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m58401a() {
        return this.f54392a;
    }

    /* JADX INFO: renamed from: a */
    public void m58403a(String str) {
        this.f54392a = str;
    }

    /* JADX INFO: renamed from: b */
    public String m58404b() {
        return this.f54393b;
    }

    /* JADX INFO: renamed from: b */
    public void m58405b(String str) {
        this.f54393b = str;
    }

    /* JADX INFO: renamed from: c */
    public String m58406c() {
        return this.f54394c;
    }

    /* JADX INFO: renamed from: c */
    public void m58407c(String str) {
        this.f54394c = str;
    }

    /* JADX INFO: renamed from: d */
    public String m58408d() {
        return this.f54395d;
    }

    /* JADX INFO: renamed from: d */
    public void m58409d(String str) {
        this.f54395d = str;
    }

    /* JADX INFO: renamed from: e */
    public String m58410e() {
        return this.f54396e;
    }

    /* JADX INFO: renamed from: e */
    public void m58411e(String str) {
        this.f54396e = str;
    }

    /* JADX INFO: renamed from: f */
    public String m58412f() {
        return this.f54397f;
    }

    /* JADX INFO: renamed from: f */
    public void m58413f(String str) {
        this.f54397f = str;
    }

    /* JADX INFO: renamed from: g */
    public String m58414g() {
        return this.f54398g;
    }

    /* JADX INFO: renamed from: g */
    public void m58415g(String str) {
        this.f54398g = str;
    }

    /* JADX INFO: renamed from: h */
    public String m58416h() {
        return this.f54399h;
    }

    /* JADX INFO: renamed from: h */
    public void m58417h(String str) {
        this.f54399h = str;
    }

    /* JADX INFO: renamed from: i */
    public String m58418i() {
        return this.f54400i;
    }

    /* JADX INFO: renamed from: i */
    public void m58419i(String str) {
        this.f54400i = str;
    }

    /* JADX INFO: renamed from: j */
    public String m58420j() {
        return this.f54401j;
    }

    /* JADX INFO: renamed from: j */
    public void m58421j(String str) {
        this.f54401j = str;
    }

    /* JADX INFO: renamed from: k */
    public String m58422k() {
        return this.f54402k;
    }

    /* JADX INFO: renamed from: k */
    public void m58423k(String str) {
        this.f54402k = str;
    }

    /* JADX INFO: renamed from: l */
    public String m58424l() {
        return this.f54403l;
    }

    /* JADX INFO: renamed from: l */
    public void m58425l(String str) {
        this.f54403l = str;
    }

    /* JADX INFO: renamed from: n */
    private JSONObject m58400n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", this.f54392a);
            jSONObject.put("2", this.f54393b);
            jSONObject.put("3", this.f54394c);
            jSONObject.put("4", this.f54395d);
            jSONObject.put("5", this.f54396e);
            jSONObject.put("6", this.f54397f);
            jSONObject.put("7", this.f54398g);
            jSONObject.put("8", this.f54399h);
            jSONObject.put("9", this.f54400i);
            jSONObject.put(AgooConstants.ACK_BODY_NULL, this.f54401j);
            jSONObject.put(AgooConstants.ACK_PACK_NULL, this.f54403l);
            jSONObject.put(AgooConstants.ACK_FLAG_NULL, "com.kuaishou.weapon");
            jSONObject.put(AgooConstants.ACK_PACK_NOBIND, WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58402a(Context context) {
        try {
            m58403a(m58398b(context));
            m58405b(m58399m());
            m58409d(C12929bf.m58247q(context));
            m58411e(C12929bf.m58248r(context));
            m58413f(C12929bf.m58249s(context));
            m58417h("5.4.3");
            m58421j(C12941br.m58347a(context));
            m58425l(WeaponHI.sKSAppkey);
            return m58400n();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58398b(Context context) {
        try {
            String str = WeaponHI.sKDeviceId;
            if (!TextUtils.isEmpty(str)) {
                C12930bg.f54282v = 1;
                return str;
            }
        } catch (Exception unused) {
        }
        try {
            C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if (zM58613e || zM58613e2) {
                String str2 = "ANDROID_" + Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (!TextUtils.isEmpty(str2)) {
                    C12930bg.f54282v = 3;
                    return str2;
                }
            }
        } catch (Exception unused2) {
        }
        C12930bg.f54282v = 4;
        return "";
    }

    /* JADX INFO: renamed from: m */
    public static String m58399m() {
        try {
            if (!TextUtils.isEmpty(WeaponHI.skProductName)) {
                return WeaponHI.skProductName;
            }
            return "UNKNOWN_PRODUCT";
        } catch (Exception unused) {
            return "UNKNOWN_PRODUCT";
        }
    }
}
