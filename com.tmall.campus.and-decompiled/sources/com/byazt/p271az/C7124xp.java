package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.xp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 473})
public class C7124xp {

    /* JADX INFO: renamed from: a */
    public C7068dd f29702a;

    /* JADX INFO: renamed from: dt */
    public String f29703dt;

    /* JADX INFO: renamed from: i */
    public C7081h f29704i;

    /* JADX INFO: renamed from: t */
    public C7074f f29705t;

    /* JADX INFO: renamed from: vf */
    public C7065cz f29706vf;

    /* JADX INFO: renamed from: vf */
    public static C7124xp m29014vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7124xp c7124xp = new C7124xp();
        C7065cz c7065cz = new C7065cz();
        c7124xp.f29706vf = c7065cz;
        c7065cz.m27666a(jSONObject.optString(C4582g.a.f12065q, ""));
        c7124xp.f29702a = C7068dd.m27744vf(jSONObject.optJSONObject("saas_info"));
        c7124xp.f29705t = C7074f.m27826vf(jSONObject.optJSONObject("live_info"));
        c7124xp.f29703dt = jSONObject.optString("ecom_live_params");
        c7124xp.f29704i = C7081h.m28000vf(jSONObject.optJSONObject("coupon"));
        if (TextUtils.isEmpty(c7124xp.f29706vf.m27665a())) {
            return null;
        }
        return c7124xp;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m29019vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            C7065cz c7065cz = this.f29706vf;
            if (c7065cz != null) {
                jSONObject.put(C4582g.a.f12065q, c7065cz.m27665a());
            }
            C7068dd c7068dd = this.f29702a;
            if (c7068dd != null) {
                jSONObject.put("saas_info", c7068dd.m27749vf());
            }
            C7074f c7074f = this.f29705t;
            if (c7074f != null) {
                jSONObject.put("live_info", c7074f.m27834vf());
            }
            String str = this.f29703dt;
            if (str != null) {
                jSONObject.put("ecom_live_params", str);
            }
            C7081h c7081h = this.f29704i;
            if (c7081h != null) {
                jSONObject.put("coupon", c7081h.m28005vf());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public C7081h m29015a() {
        return this.f29704i;
    }

    /* JADX INFO: renamed from: t */
    public C7065cz m29018t() {
        return this.f29706vf;
    }

    /* JADX INFO: renamed from: dt */
    public C7068dd m29016dt() {
        return this.f29702a;
    }

    /* JADX INFO: renamed from: i */
    public String m29017i() {
        return this.f29703dt;
    }

    /* JADX INFO: renamed from: w */
    public C7074f m29020w() {
        return this.f29705t;
    }
}
