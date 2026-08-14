package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.au */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1456})
public class C7060au {

    /* JADX INFO: renamed from: a */
    public boolean f28802a;

    /* JADX INFO: renamed from: dt */
    public int f28803dt;

    /* JADX INFO: renamed from: t */
    public int f28804t;

    /* JADX INFO: renamed from: vf */
    public boolean f28805vf;

    public C7060au(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("window_landing");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        this.f28805vf = jSONObjectOptJSONObject.optBoolean("can_jump_to_landing", false);
        this.f28802a = jSONObjectOptJSONObject.optBoolean("can_click_to_landing", false);
        this.f28804t = jSONObjectOptJSONObject.optInt("auto_to_landing_type", 0);
        this.f28803dt = jSONObjectOptJSONObject.optInt("auto_to_landing_time", 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m27594vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("can_jump_to_landing", this.f28805vf);
            jSONObject2.put("can_click_to_landing", this.f28802a);
            jSONObject2.put("auto_to_landing_type", this.f28804t);
            jSONObject2.put("auto_to_landing_time", this.f28803dt);
            jSONObject.put("window_landing", jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41126t("parse json:" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m27593vf(C7088k c7088k) {
        C7060au c7060auM28872cp = C7116u.m28872cp(c7088k);
        if (c7060auM28872cp == null || !c7060auM28872cp.f28805vf || C7084if.m28061vf(c7088k) == 1) {
            return false;
        }
        if (C7084if.m28061vf(c7088k) == 2 && C7084if.m28049a(c7088k) == 3) {
            return false;
        }
        if (C7084if.m28061vf(c7088k) == 2 && C7084if.m28049a(c7088k) == 7) {
            return false;
        }
        return (c7088k.m28539zc() == 5 || c7088k.m28539zc() == 15) && !TextUtils.isEmpty(m27591i(c7088k));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m27589a(C7088k c7088k) {
        C7060au c7060auM28872cp = C7116u.m28872cp(c7088k);
        if (c7060auM28872cp == null) {
            return false;
        }
        return c7060auM28872cp.f28802a;
    }

    /* JADX INFO: renamed from: t */
    public static int m27592t(C7088k c7088k) {
        C7060au c7060auM28872cp = C7116u.m28872cp(c7088k);
        if (c7060auM28872cp == null) {
            return 0;
        }
        return c7060auM28872cp.f28804t;
    }

    /* JADX INFO: renamed from: dt */
    public static int m27590dt(C7088k c7088k) {
        C7060au c7060auM28872cp = C7116u.m28872cp(c7088k);
        if (c7060auM28872cp == null) {
            return 0;
        }
        return c7060auM28872cp.f28803dt;
    }

    /* JADX INFO: renamed from: i */
    public static String m27591i(C7088k c7088k) {
        if (c7088k == null) {
            return "";
        }
        return c7088k.mo28513y();
    }
}
