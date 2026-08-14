package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p326dk.C7521vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 86})
public class C7115tn {

    /* JADX INFO: renamed from: a */
    public int f29577a;

    /* JADX INFO: renamed from: dt */
    public int f29578dt;

    /* JADX INFO: renamed from: fo */
    public int f29579fo;

    /* JADX INFO: renamed from: g */
    public String f29580g;

    /* JADX INFO: renamed from: i */
    public int f29581i;

    /* JADX INFO: renamed from: mj */
    public boolean f29582mj;

    /* JADX INFO: renamed from: t */
    public int f29583t;

    /* JADX INFO: renamed from: vf */
    public String f29584vf;

    /* JADX INFO: renamed from: w */
    public int f29585w;

    /* JADX INFO: renamed from: y */
    public String f29586y;

    public C7115tn(JSONObject jSONObject) {
        this.f29577a = 0;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("reward_browse_type", 0);
        this.f29577a = iOptInt;
        if (iOptInt < 0 || iOptInt > 3) {
            this.f29577a = 0;
        }
        if (this.f29577a == 2) {
            this.f29577a = 3;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("direct_landing_page_info");
        if (jSONObjectOptJSONObject != null) {
            this.f29584vf = jSONObjectOptJSONObject.optString("direct_landing_url");
            this.f29583t = jSONObjectOptJSONObject.optInt("display_duration", 0);
            this.f29578dt = jSONObjectOptJSONObject.optInt("close_time", 0);
            this.f29581i = jSONObjectOptJSONObject.optInt("page_type");
            this.f29585w = jSONObjectOptJSONObject.optInt("show_type");
            this.f29582mj = jSONObjectOptJSONObject.optBoolean("is_landing_with_sound", false);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward_browse_banner");
            if (jSONObjectOptJSONObject2 != null) {
                this.f29586y = jSONObjectOptJSONObject2.optString("ugen_url");
                this.f29580g = jSONObjectOptJSONObject2.optString("ugen_md5");
            }
            this.f29579fo = jSONObjectOptJSONObject.optInt("close_btn_position");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28865vf(JSONObject jSONObject) {
        try {
            jSONObject.put("reward_browse_type", this.f29577a);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("direct_landing_url", this.f29584vf);
            jSONObject2.put("display_duration", this.f29583t);
            jSONObject2.put("close_time", this.f29578dt);
            jSONObject2.put("page_type", this.f29581i);
            jSONObject2.put("show_type", this.f29585w);
            jSONObject2.put("close_btn_position", this.f29579fo);
            jSONObject2.put("is_landing_with_sound", this.f29582mj);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ugen_url", this.f29586y);
            jSONObject3.put("ugen_md5", this.f29580g);
            jSONObject2.put("reward_browse_banner", jSONObject3);
            jSONObject.put("direct_landing_page_info", jSONObject2);
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28861vf(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return (c7115tnM28854jq == null || m28850fo(c7088k) == 0 || TextUtils.isEmpty(c7115tnM28854jq.f29584vf)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28847a(C7088k c7088k) {
        if (m28861vf(c7088k)) {
            return m28851g(c7088k);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28860t(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && c7115tnM28854jq.f29577a == 1 && c7115tnM28854jq.f29581i == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m28849dt(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && m28861vf(c7088k) && c7115tnM28854jq.f29577a == 1 && c7115tnM28854jq.f29581i == 2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m28853i(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null || c7115tnM28854jq.f29581i != 4) {
            return false;
        }
        int iM54586z = C11136po.m54586z(c7088k);
        return iM54586z == 3 || iM54586z == 4 || iM54586z == 5 || iM54586z == 9;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28862w(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && c7115tnM28854jq.f29581i == 3;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m28858mj(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && c7115tnM28854jq.f29585w == 3;
    }

    /* JADX INFO: renamed from: y */
    public static String m28863y(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null) {
            return "";
        }
        return c7115tnM28854jq.f29584vf;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m28851g(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null) {
            return false;
        }
        return c7115tnM28854jq.f29582mj;
    }

    /* JADX INFO: renamed from: fo */
    public static int m28850fo(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null) {
            return 0;
        }
        return c7115tnM28854jq.f29577a;
    }

    /* JADX INFO: renamed from: jq */
    private static C7115tn m28854jq(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28520yb();
    }

    /* JADX INFO: renamed from: z */
    public static int m28864z(C7088k c7088k) {
        int i;
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq != null && (i = c7115tnM28854jq.f29583t) >= 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static int m28856l(C7088k c7088k) {
        int i;
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq != null && (i = c7115tnM28854jq.f29578dt) >= 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m28855ju(C7088k c7088k) {
        return m28854jq(c7088k) != null && m28850fo(c7088k) == 3 && m28861vf(c7088k);
    }

    /* JADX INFO: renamed from: h */
    public static C7521vf m28852h(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null || TextUtils.isEmpty(c7115tnM28854jq.f29586y)) {
            return null;
        }
        C7521vf c7521vf = new C7521vf();
        c7521vf.m32187t(c7115tnM28854jq.f29586y);
        c7521vf.m32184a(c7115tnM28854jq.f29580g);
        c7521vf.m32190vf(c7115tnM28854jq.f29586y);
        return c7521vf;
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m28857lg(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && c7115tnM28854jq.f29579fo == 1;
    }

    /* JADX INFO: renamed from: qa */
    public static boolean m28859qa(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        return c7115tnM28854jq != null && c7115tnM28854jq.f29579fo == 2;
    }

    /* JADX INFO: renamed from: cz */
    public static int m28848cz(C7088k c7088k) {
        C7115tn c7115tnM28854jq = m28854jq(c7088k);
        if (c7115tnM28854jq == null) {
            return 0;
        }
        return c7115tnM28854jq.f29579fo;
    }
}
