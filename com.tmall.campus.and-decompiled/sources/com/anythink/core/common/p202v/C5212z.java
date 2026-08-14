package com.anythink.core.common.p202v;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5212z {

    /* JADX INFO: renamed from: A */
    public static final String f17845A = "it_src";

    /* JADX INFO: renamed from: a */
    public static final String f17846a = "platform";

    /* JADX INFO: renamed from: b */
    public static final String f17847b = "os_vn";

    /* JADX INFO: renamed from: c */
    public static final String f17848c = "os_vc";

    /* JADX INFO: renamed from: d */
    public static final String f17849d = "package_name";

    /* JADX INFO: renamed from: e */
    public static final String f17850e = "app_vn";

    /* JADX INFO: renamed from: f */
    public static final String f17851f = "app_vc";

    /* JADX INFO: renamed from: g */
    public static final String f17852g = "brand";

    /* JADX INFO: renamed from: h */
    public static final String f17853h = "model";

    /* JADX INFO: renamed from: i */
    public static final String f17854i = "screen";

    /* JADX INFO: renamed from: j */
    public static final String f17855j = "network_type";

    /* JADX INFO: renamed from: k */
    public static final String f17856k = "mnc";

    /* JADX INFO: renamed from: l */
    public static final String f17857l = "mcc";

    /* JADX INFO: renamed from: m */
    public static final String f17858m = "language";

    /* JADX INFO: renamed from: n */
    public static final String f17859n = "timezone";

    /* JADX INFO: renamed from: o */
    public static final String f17860o = "sdk_ver";

    /* JADX INFO: renamed from: p */
    public static final String f17861p = "gp_ver";

    /* JADX INFO: renamed from: q */
    public static final String f17862q = "nw_ver";

    /* JADX INFO: renamed from: r */
    public static final String f17863r = "ua";

    /* JADX INFO: renamed from: s */
    public static final String f17864s = "orient";

    /* JADX INFO: renamed from: t */
    public static final String f17865t = "system";

    /* JADX INFO: renamed from: u */
    public static final String f17866u = "android_id";

    /* JADX INFO: renamed from: v */
    public static final String f17867v = "gaid";

    /* JADX INFO: renamed from: w */
    public static final String f17868w = "channel";

    /* JADX INFO: renamed from: x */
    public static final String f17869x = "sub_channel";

    /* JADX INFO: renamed from: y */
    public static final String f17870y = "upid";

    /* JADX INFO: renamed from: z */
    public static final String f17871z = "ps_id";

    /* JADX INFO: renamed from: b */
    private static JSONObject m14770b() {
        JSONObject jSONObject = new JSONObject();
        Context contextM8317g = C4569s.m8182b().m8317g();
        try {
            jSONObject.put("platform", 1);
            jSONObject.put("os_vn", C5198l.m14530e());
            jSONObject.put("os_vc", C5198l.m14526d());
            jSONObject.put("package_name", C5198l.m14546j(contextM8317g));
            jSONObject.put("app_vn", C5198l.m14539h(contextM8317g));
            jSONObject.put("app_vc", C5198l.m14537g(contextM8317g));
            jSONObject.put("brand", C5198l.m14519b());
            jSONObject.put("model", C5198l.m14514a());
            jSONObject.put("screen", C5198l.m14543i(contextM8317g));
            jSONObject.put("network_type", String.valueOf(C5198l.m14551l(contextM8317g)));
            jSONObject.put("mnc", C5198l.m14524c(contextM8317g));
            jSONObject.put("mcc", C5198l.m14520b(contextM8317g));
            jSONObject.put("language", C5198l.m14531e(contextM8317g));
            jSONObject.put("timezone", C5198l.m14523c());
            jSONObject.put("sdk_ver", C5201o.m14605a());
            jSONObject.put("gp_ver", C5198l.m14536g());
            jSONObject.put("ua", C5198l.m14542i());
            jSONObject.put("orient", C5198l.m14533f(contextM8317g));
            jSONObject.put("system", 1);
            if (!TextUtils.isEmpty(C4569s.m8182b().m8330n())) {
                jSONObject.put("channel", C4569s.m8182b().m8330n());
            }
            if (!TextUtils.isEmpty(C4569s.m8182b().m8332o())) {
                jSONObject.put("sub_channel", C4569s.m8182b().m8332o());
            }
            jSONObject.put("upid", C4569s.m8182b().m8227D());
            jSONObject.put("ps_id", C4569s.m8182b().m8338r());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    private static JSONObject m14771c() {
        String strM15182I;
        Context contextM8317g = C4569s.m8182b().m8317g();
        JSONObject jSONObject = new JSONObject();
        C5263b c5263bM15374b = C5265d.m15352a(contextM8317g).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            try {
                strM15182I = c5263bM15374b.m15182I();
            } catch (Exception unused) {
            }
        } else {
            strM15182I = "";
        }
        boolean z = true;
        if (!TextUtils.isEmpty(strM15182I)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strM15182I);
                if (!jSONObject2.isNull("a")) {
                    if (jSONObject2.optInt("a") != 1) {
                        z = false;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        jSONObject.put("android_id", z ? C5198l.m14527d(contextM8317g) : "");
        jSONObject.put("gaid", C5198l.m14534f());
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c != null) {
            c4568rM8298c.fillRequestData(jSONObject, c5263bM15374b);
        }
        if (ATSDK.isCnSDK()) {
            jSONObject.put("is_cn_sdk", "1");
        } else {
            jSONObject.put("is_cn_sdk", "0");
        }
        String strM14549k = C5198l.m14549k(contextM8317g);
        jSONObject.put("it_src", TextUtils.isEmpty(strM14549k) ? "" : strM14549k);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m14769a() {
        JSONObject jSONObjectM14770b = m14770b();
        JSONObject jSONObjectM14771c = m14771c();
        try {
            jSONObjectM14770b.put("app_id", C4569s.m8182b().m8334p());
            Iterator<String> itKeys = jSONObjectM14771c.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM14770b.put(next, jSONObjectM14771c.opt(next));
            }
        } catch (JSONException unused) {
        }
        return jSONObjectM14770b;
    }
}
