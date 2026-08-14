package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.fj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 937})
public class C7075fj {

    /* JADX INFO: renamed from: a */
    public int f28983a;

    /* JADX INFO: renamed from: vf */
    public boolean f28984vf;

    public C7075fj(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("landing_page_conf");
        if (jSONObjectOptJSONObject != null) {
            this.f28984vf = jSONObjectOptJSONObject.optInt("swipe_back_type", 0) == 1;
            this.f28983a = jSONObjectOptJSONObject.optInt("filter_track", 0);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m27851vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("swipe_back_type", this.f28984vf ? 1 : 0);
            jSONObject2.put("filter_track", this.f28983a);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            jSONObject.put("landing_page_conf", jSONObject2);
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
    }

    /* JADX INFO: renamed from: t */
    private static C7075fj m27849t(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28366rb();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m27850vf(C7088k c7088k) {
        C7075fj c7075fjM27849t = m27849t(c7088k);
        if (c7075fjM27849t == null) {
            return false;
        }
        return c7075fjM27849t.f28984vf;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m27848a(C7088k c7088k) {
        C7075fj c7075fjM27849t = m27849t(c7088k);
        return c7075fjM27849t != null && c7075fjM27849t.f28983a == 1;
    }
}
