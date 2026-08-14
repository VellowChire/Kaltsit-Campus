package com.byazt.p271az;

import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.f */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 85})
public class C7074f {

    /* JADX INFO: renamed from: a */
    public boolean f28967a;

    /* JADX INFO: renamed from: dt */
    public String f28968dt;

    /* JADX INFO: renamed from: fo */
    public vf f28969fo;

    /* JADX INFO: renamed from: g */
    public a f28970g;

    /* JADX INFO: renamed from: i */
    public String f28971i;

    /* JADX INFO: renamed from: mj */
    public JSONArray f28972mj;

    /* JADX INFO: renamed from: t */
    public boolean f28973t;

    /* JADX INFO: renamed from: vf */
    public String f28974vf;

    /* JADX INFO: renamed from: w */
    public String f28975w;

    /* JADX INFO: renamed from: y */
    public int f28976y;

    /* JADX INFO: renamed from: vf */
    public static C7074f m27826vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7074f c7074f = new C7074f();
        c7074f.f28974vf = jSONObject.optString("promotion_id");
        c7074f.f28967a = jSONObject.optBoolean("is_silent_auth", false);
        c7074f.f28973t = jSONObject.optBoolean("enable_playable_auth", false);
        c7074f.f28968dt = jSONObject.optString("aweme_agreements");
        c7074f.f28971i = jSONObject.optString("aweme_privacy");
        c7074f.f28975w = jSONObject.optString("live_csj_libra_param");
        c7074f.f28972mj = jSONObject.optJSONArray("tasks");
        c7074f.f28976y = jSONObject.optInt("live_playable");
        c7074f.f28969fo = vf.m27842vf(jSONObject.optJSONObject(InnoMain.INNO_KEY_PRODUCT));
        c7074f.f28970g = a.m27838vf(jSONObject.optJSONObject("coupon"));
        return c7074f;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m27834vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("promotion_id", this.f28974vf);
            jSONObject.put("is_silent_auth", this.f28967a);
            jSONObject.put("enable_playable_auth", this.f28973t);
            jSONObject.put("aweme_agreements", this.f28968dt);
            jSONObject.put("aweme_privacy", this.f28971i);
            jSONObject.put("live_csj_libra_param", this.f28975w);
            jSONObject.put("tasks", this.f28972mj);
            jSONObject.put("live_playable", this.f28976y);
            vf vfVar = this.f28969fo;
            if (vfVar != null) {
                jSONObject.put(InnoMain.INNO_KEY_PRODUCT, vfVar.m27845i());
            }
            a aVar = this.f28970g;
            if (aVar != null) {
                jSONObject.put("coupon", aVar.m27840t());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public String m27827a() {
        return this.f28974vf;
    }

    /* JADX INFO: renamed from: t */
    public boolean m27833t() {
        return this.f28967a;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m27828dt() {
        return this.f28973t;
    }

    /* JADX INFO: renamed from: i */
    public String m27831i() {
        return this.f28968dt;
    }

    /* JADX INFO: renamed from: w */
    public String m27835w() {
        return this.f28971i;
    }

    /* JADX INFO: renamed from: mj */
    public String m27832mj() {
        return this.f28975w;
    }

    /* JADX INFO: renamed from: y */
    public JSONArray m27836y() {
        return this.f28972mj;
    }

    /* JADX INFO: renamed from: g */
    public boolean m27830g() {
        return this.f28976y == 2 && this.f28973t;
    }

    /* JADX INFO: renamed from: fo */
    public a m27829fo() {
        return this.f28970g;
    }

    /* JADX INFO: renamed from: z */
    public vf m27837z() {
        return this.f28969fo;
    }

    /* JADX INFO: renamed from: com.byazt.az.f$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2425})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f28977a;

        /* JADX INFO: renamed from: vf */
        public int f28978vf;

        /* JADX INFO: renamed from: vf */
        public static a m27838vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a aVar = new a();
            aVar.f28978vf = jSONObject.optInt("amount");
            aVar.f28977a = jSONObject.optInt("threshold");
            return aVar;
        }

        /* JADX INFO: renamed from: vf */
        public int m27841vf() {
            return this.f28978vf;
        }

        /* JADX INFO: renamed from: a */
        public int m27839a() {
            return this.f28977a;
        }

        /* JADX INFO: renamed from: t */
        public JSONObject m27840t() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("amount", this.f28978vf);
                jSONObject.put("threshold", this.f28977a);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.f$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, SecExceptionCode.SEC_ERROR_LBSRISK_GET_WUA_FAILED})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f28979a;

        /* JADX INFO: renamed from: dt */
        public double f28980dt;

        /* JADX INFO: renamed from: t */
        public double f28981t;

        /* JADX INFO: renamed from: vf */
        public String f28982vf;

        /* JADX INFO: renamed from: vf */
        public static vf m27842vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            vf vfVar = new vf();
            vfVar.f28982vf = jSONObject.optString("title");
            vfVar.f28979a = jSONObject.optString("image");
            vfVar.f28980dt = jSONObject.optDouble(C5255e.a.f18114h);
            vfVar.f28981t = jSONObject.optDouble("origin_price");
            return vfVar;
        }

        /* JADX INFO: renamed from: vf */
        public String m27847vf() {
            return this.f28982vf;
        }

        /* JADX INFO: renamed from: a */
        public String m27843a() {
            return this.f28979a;
        }

        /* JADX INFO: renamed from: t */
        public double m27846t() {
            return this.f28981t;
        }

        /* JADX INFO: renamed from: dt */
        public double m27844dt() {
            return this.f28980dt;
        }

        /* JADX INFO: renamed from: i */
        public JSONObject m27845i() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("title", this.f28982vf);
                jSONObject.put("image", this.f28979a);
                jSONObject.put(C5255e.a.f18114h, this.f28980dt);
                jSONObject.put("origin_price", this.f28981t);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }
}
