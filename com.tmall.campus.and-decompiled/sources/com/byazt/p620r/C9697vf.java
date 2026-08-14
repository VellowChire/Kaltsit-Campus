package com.byazt.p620r;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.r.vf */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 16})
public class C9697vf {

    /* JADX INFO: renamed from: a */
    public int f43572a = -1;

    /* JADX INFO: renamed from: dt */
    public String f43573dt;

    /* JADX INFO: renamed from: i */
    public String f43574i;

    /* JADX INFO: renamed from: t */
    public String f43575t;

    /* JADX INFO: renamed from: vf */
    public String f43576vf;

    /* JADX INFO: renamed from: vf */
    public String m46492vf() {
        return m46491a().toString();
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m46491a() {
        JSONObject jSONObject = new JSONObject();
        m46493vf(jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m46493vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ah_plan_type", this.f43576vf);
            jSONObject.put("error_code", String.valueOf(this.f43572a));
            jSONObject.put(MUSAppMonitor.ERROR_MSG, this.f43575t);
            jSONObject.put("real_device_plan", this.f43573dt);
            jSONObject.put("device_plans", this.f43574i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9697vf m46490vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C9697vf c9697vf = new C9697vf();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c9697vf.f43574i = jSONObject.optString("device_plans", null);
            c9697vf.f43573dt = jSONObject.optString("real_device_plan", null);
            c9697vf.f43575t = jSONObject.optString(MUSAppMonitor.ERROR_MSG, null);
            c9697vf.f43576vf = jSONObject.optString("ah_plan_type", null);
            String strOptString = jSONObject.optString("error_code");
            if (TextUtils.isEmpty(strOptString)) {
                c9697vf.f43572a = -1;
            } else {
                c9697vf.f43572a = Integer.parseInt(strOptString);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return c9697vf;
    }
}
