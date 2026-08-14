package com.byazt.p271az;

import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p119f.C4590o;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.tencent.p1478mm.opensdk.constants.ConstantsAPI;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 417})
public class C7081h {

    /* JADX INFO: renamed from: a */
    public String f29103a;

    /* JADX INFO: renamed from: cz */
    public String f29104cz;

    /* JADX INFO: renamed from: dt */
    public long f29105dt;

    /* JADX INFO: renamed from: fo */
    public long f29106fo;

    /* JADX INFO: renamed from: g */
    public String f29107g;

    /* JADX INFO: renamed from: h */
    public String f29108h;

    /* JADX INFO: renamed from: i */
    public boolean f29109i;

    /* JADX INFO: renamed from: jq */
    public String f29110jq;

    /* JADX INFO: renamed from: ju */
    public long f29111ju;

    /* JADX INFO: renamed from: l */
    public int f29112l;

    /* JADX INFO: renamed from: lg */
    public String f29113lg;

    /* JADX INFO: renamed from: mj */
    public int f29114mj;

    /* JADX INFO: renamed from: qa */
    public String f29115qa;

    /* JADX INFO: renamed from: t */
    public String f29116t;

    /* JADX INFO: renamed from: vf */
    public long f29117vf;

    /* JADX INFO: renamed from: w */
    public int f29118w;

    /* JADX INFO: renamed from: y */
    public long f29119y;

    /* JADX INFO: renamed from: z */
    public long f29120z;

    /* JADX INFO: renamed from: vf */
    public static C7081h m28000vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7081h c7081h = new C7081h();
        c7081h.f29117vf = jSONObject.optLong("user_id");
        c7081h.f29103a = jSONObject.optString("coupon_meta_id");
        c7081h.f29116t = jSONObject.optString("unique_id");
        c7081h.f29105dt = jSONObject.optLong("device_id");
        c7081h.f29109i = jSONObject.optBoolean("has_coupon");
        c7081h.f29118w = jSONObject.optInt("coupon_scene");
        c7081h.f29114mj = jSONObject.optInt("type");
        c7081h.f29119y = jSONObject.optLong("threshold");
        c7081h.f29107g = jSONObject.optString("scene_key");
        c7081h.f29106fo = jSONObject.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
        c7081h.f29120z = jSONObject.optLong("amount");
        c7081h.f29112l = jSONObject.optInt("action");
        c7081h.f29111ju = jSONObject.optLong("style");
        c7081h.f29108h = jSONObject.optString(C4556f.f11233a);
        c7081h.f29113lg = jSONObject.optString(C4590o.a.f12154g);
        c7081h.f29115qa = jSONObject.optString("button_text");
        c7081h.f29104cz = jSONObject.optString("extra");
        c7081h.f29110jq = jSONObject.optString("toast");
        return c7081h;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m28005vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", this.f29117vf);
            jSONObject.put("coupon_meta_id", this.f29103a);
            jSONObject.put("unique_id", this.f29116t);
            jSONObject.put("device_id", this.f29105dt);
            jSONObject.put("has_coupon", this.f29109i);
            jSONObject.put("coupon_scene", this.f29118w);
            jSONObject.put("type", this.f29114mj);
            jSONObject.put("threshold", this.f29119y);
            jSONObject.put("scene_key", this.f29107g);
            jSONObject.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, this.f29106fo);
            jSONObject.put("amount", this.f29120z);
            jSONObject.put("action", this.f29112l);
            jSONObject.put("style", this.f29111ju);
            jSONObject.put(C4556f.f11233a, this.f29108h);
            jSONObject.put(C4590o.a.f12154g, this.f29113lg);
            jSONObject.put("button_text", this.f29115qa);
            jSONObject.put("extra", this.f29104cz);
            jSONObject.put("toast", this.f29110jq);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m28001a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("user_id", this.f29117vf);
            jSONObject.put("coupon_meta_id", this.f29103a);
            jSONObject.put("unique_id", this.f29116t);
            jSONObject.put("device_id", this.f29105dt);
            jSONObject.put("type", this.f29114mj);
            jSONObject.put("scene_key", this.f29107g);
            jSONObject.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, this.f29106fo);
            jSONObject.put("value", this.f29120z);
            jSONObject.put("threshold", this.f29119y);
            jSONObject.put("extra", this.f29104cz);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m28008vf(String str) {
        this.f29110jq = str;
    }

    /* JADX INFO: renamed from: t */
    public int m28004t() {
        return this.f29118w;
    }

    /* JADX INFO: renamed from: vf */
    public void m28009vf(boolean z) {
        this.f29109i = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m28006vf(int i) {
        this.f29118w = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28007vf(long j) {
        this.f29120z = j;
    }

    public int getType() {
        return this.f29114mj;
    }

    /* JADX INFO: renamed from: dt */
    public String m28003dt() {
        return this.f29110jq;
    }

    /* JADX INFO: renamed from: a */
    public boolean m28002a(boolean z) {
        boolean z2 = this.f29109i && this.f29120z > 0;
        if (z) {
            if (!z2) {
                return false;
            }
            int i = this.f29118w;
            if (i != 0 && i != 5) {
                return false;
            }
        } else if (!z2 || this.f29118w != 5) {
            return false;
        }
        return true;
    }
}
