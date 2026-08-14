package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p353ep.C7669a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 527})
public class C7063c {

    /* JADX INFO: renamed from: a */
    public int f28822a;

    /* JADX INFO: renamed from: c */
    public int f28823c;

    /* JADX INFO: renamed from: cp */
    public String f28824cp;

    /* JADX INFO: renamed from: cz */
    public int f28825cz;

    /* JADX INFO: renamed from: dt */
    public int f28826dt;

    /* JADX INFO: renamed from: e */
    public int f28827e;

    /* JADX INFO: renamed from: fo */
    public int f28828fo;

    /* JADX INFO: renamed from: g */
    public int f28829g;

    /* JADX INFO: renamed from: h */
    public int f28830h;

    /* JADX INFO: renamed from: i */
    public int f28831i;

    /* JADX INFO: renamed from: jq */
    public int f28832jq;

    /* JADX INFO: renamed from: ju */
    public int f28833ju;

    /* JADX INFO: renamed from: l */
    public int f28834l;

    /* JADX INFO: renamed from: lg */
    public int f28835lg;

    /* JADX INFO: renamed from: mj */
    public int f28836mj;

    /* JADX INFO: renamed from: ot */
    public int f28837ot;

    /* JADX INFO: renamed from: p */
    public String f28838p;

    /* JADX INFO: renamed from: qa */
    public int f28839qa;

    /* JADX INFO: renamed from: t */
    public int f28840t;

    /* JADX INFO: renamed from: tn */
    public int f28841tn;

    /* JADX INFO: renamed from: vf */
    public int f28842vf;

    /* JADX INFO: renamed from: w */
    public int f28843w;

    /* JADX INFO: renamed from: y */
    public int f28844y;

    /* JADX INFO: renamed from: z */
    public int f28845z;

    /* JADX INFO: renamed from: vf */
    public static boolean m27640vf(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        return c7063cM27621c != null && c7063cM27621c.f28825cz == 1;
    }

    /* JADX INFO: renamed from: c */
    private static C7063c m27621c(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.mo28414u_();
    }

    /* JADX INFO: renamed from: a */
    public static int m27620a(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 0;
        }
        return c7063cM27621c.m27652w();
    }

    /* JADX INFO: renamed from: t */
    public static String m27637t(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return "close_obm";
        }
        int iM27652w = c7063cM27621c.m27652w();
        String strMo28178e = c7088k.mo28178e();
        if (iM27652w == 1 && !TextUtils.isEmpty(strMo28178e)) {
            return "open";
        }
        return "close_" + iM27652w + "_" + strMo28178e;
    }

    /* JADX INFO: renamed from: dt */
    public static int m27624dt(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 1;
        }
        return c7063cM27621c.f28836mj;
    }

    /* JADX INFO: renamed from: i */
    public static int m27629i(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 0;
        }
        return c7063cM27621c.f28844y;
    }

    /* JADX INFO: renamed from: w */
    public static int m27641w(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return -1;
        }
        return c7063cM27621c.f28834l;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m27634mj(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        return c7063cM27621c != null && c7063cM27621c.f28829g == 1;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m27643y(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        return c7063cM27621c != null && c7063cM27621c.f28828fo == 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m27626g(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 300;
        }
        return c7063cM27621c.f28845z;
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m27625fo(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        return c7063cM27621c != null && c7063cM27621c.f28833ju == 1;
    }

    /* JADX INFO: renamed from: z */
    public static int m27644z(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 0;
        }
        return c7063cM27621c.f28842vf;
    }

    /* JADX INFO: renamed from: l */
    public static int m27632l(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 1;
        }
        return c7063cM27621c.f28822a;
    }

    /* JADX INFO: renamed from: vf */
    public static int m27639vf(C7063c c7063c) {
        if (c7063c == null) {
            return 1;
        }
        return c7063c.f28822a;
    }

    /* JADX INFO: renamed from: ju */
    public static int m27631ju(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 1;
        }
        return c7063cM27621c.f28840t;
    }

    /* JADX INFO: renamed from: a */
    public static int m27619a(C7063c c7063c) {
        if (c7063c == null) {
            return 1;
        }
        return c7063c.f28840t;
    }

    /* JADX INFO: renamed from: t */
    public static int m27636t(C7063c c7063c) {
        if (c7063c == null) {
            return 1;
        }
        return c7063c.f28826dt;
    }

    /* JADX INFO: renamed from: dt */
    public static int m27623dt(C7063c c7063c) {
        if (c7063c == null) {
            return 1;
        }
        return c7063c.f28830h;
    }

    /* JADX INFO: renamed from: i */
    public static int m27628i(C7063c c7063c) {
        if (c7063c == null) {
            return 31457280;
        }
        return c7063c.f28835lg * 1048576;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m27642w(C7063c c7063c) {
        return c7063c != null && c7063c.f28839qa == 1;
    }

    /* JADX INFO: renamed from: h */
    public static int m27627h(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 0;
        }
        return c7063cM27621c.f28827e;
    }

    /* JADX INFO: renamed from: lg */
    public static int m27633lg(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 1;
        }
        return c7063cM27621c.f28831i;
    }

    /* JADX INFO: renamed from: qa */
    public static int m27635qa(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return 0;
        }
        return c7063cM27621c.f28832jq;
    }

    /* JADX INFO: renamed from: cz */
    public static String m27622cz(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return "";
        }
        return c7063cM27621c.f28824cp;
    }

    /* JADX INFO: renamed from: jq */
    public static String m27630jq(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        if (c7063cM27621c == null) {
            return "";
        }
        return c7063cM27621c.f28838p;
    }

    public C7063c(JSONObject jSONObject) {
        this.f28842vf = 0;
        this.f28822a = 1;
        this.f28840t = 1;
        this.f28826dt = 1;
        this.f28831i = 1;
        this.f28843w = 0;
        this.f28836mj = 1;
        this.f28844y = 0;
        this.f28829g = 0;
        this.f28828fo = 0;
        this.f28845z = 300;
        this.f28834l = -1;
        this.f28833ju = 1;
        this.f28830h = 1;
        this.f28835lg = 31457280;
        this.f28839qa = 0;
        this.f28825cz = 0;
        this.f28832jq = 0;
        this.f28841tn = 0;
        this.f28823c = 0;
        this.f28837ot = 0;
        this.f28827e = 0;
        if (jSONObject == null) {
            return;
        }
        this.f28836mj = jSONObject.optInt("auto_open", 1);
        this.f28844y = jSONObject.optInt("download_mode", 0);
        this.f28829g = jSONObject.optInt("auto_control", 0);
        this.f28828fo = jSONObject.optInt("auto_control_choose", 0);
        this.f28845z = jSONObject.optInt("auto_control_time", 300);
        this.f28834l = jSONObject.optInt(C4582g.a.f12060l, -1);
        this.f28833ju = jSONObject.optInt("if_suspend_download", 1);
        this.f28842vf = jSONObject.optInt("if_send_click", 0);
        this.f28822a = jSONObject.optInt("dl_popup", 1);
        this.f28840t = jSONObject.optInt("market_popup", 1);
        this.f28826dt = jSONObject.optInt("if_pop_lp", 1);
        this.f28831i = jSONObject.optInt("pop_up_style_id", 1);
        this.f28830h = jSONObject.optInt("dl_network", 1);
        this.f28835lg = jSONObject.optInt("dl_size", 31457280);
        this.f28839qa = jSONObject.optInt("if_toast_market", 0);
        this.f28825cz = jSONObject.optInt("enable_download_opt", 0);
        this.f28837ot = jSONObject.optInt("show_7factors_card", 0);
        if (C7669a.m33293vf()) {
            this.f28832jq = 0;
        } else {
            this.f28832jq = jSONObject.optInt("dl_suspend_popup", 0);
        }
        this.f28841tn = jSONObject.optInt("is_use_obm_convert", 0);
        this.f28823c = jSONObject.optInt("enable_notification", 0);
        this.f28843w = jSONObject.optInt("open_market_in_app", 0);
        this.f28827e = jSONObject.optInt("resume_task", 0);
        this.f28824cp = jSONObject.optString("ugen_url");
        String strOptString = jSONObject.optString("ugen_md5");
        this.f28838p = strOptString;
        C9488fo.m45374vf(this.f28824cp, strOptString, (InterfaceC9492t) null);
    }

    /* JADX INFO: renamed from: vf */
    public int m27650vf() {
        return this.f28822a;
    }

    /* JADX INFO: renamed from: a */
    public int m27645a() {
        return this.f28844y;
    }

    /* JADX INFO: renamed from: t */
    public boolean m27649t() {
        return this.f28837ot == 1;
    }

    /* JADX INFO: renamed from: dt */
    public int m27646dt() {
        return this.f28834l;
    }

    /* JADX INFO: renamed from: i */
    public boolean m27647i() {
        return this.f28833ju == 1;
    }

    /* JADX INFO: renamed from: w */
    public int m27652w() {
        return this.f28841tn;
    }

    /* JADX INFO: renamed from: tn */
    public static boolean m27638tn(C7088k c7088k) {
        C7063c c7063cM27621c = m27621c(c7088k);
        return c7063cM27621c != null && c7063cM27621c.f28843w == 1;
    }

    /* JADX INFO: renamed from: mj */
    public int m27648mj() {
        return this.f28832jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m27651vf(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("auto_open", this.f28836mj);
            jSONObject2.put("download_mode", this.f28844y);
            jSONObject2.put(C4582g.a.f12060l, this.f28834l);
            jSONObject2.put("auto_control", this.f28829g);
            jSONObject2.put("auto_control_choose", this.f28828fo);
            jSONObject2.put("auto_control_time", this.f28845z);
            jSONObject2.put("if_suspend_download", this.f28833ju);
            jSONObject2.put("if_send_click", this.f28842vf);
            jSONObject2.put("dl_popup", this.f28822a);
            jSONObject2.put("market_popup", this.f28840t);
            jSONObject2.put("if_pop_lp", this.f28826dt);
            jSONObject2.put("pop_up_style_id", this.f28831i);
            jSONObject2.put("dl_network", this.f28830h);
            jSONObject2.put("dl_size", this.f28835lg);
            jSONObject2.put("if_toast_market", this.f28839qa);
            jSONObject2.put("enable_download_opt", this.f28825cz);
            jSONObject2.put("dl_suspend_popup", this.f28832jq);
            jSONObject2.put("is_use_obm_convert", this.f28841tn);
            jSONObject2.put("ugen_url", this.f28824cp);
            jSONObject2.put("ugen_md5", this.f28838p);
            jSONObject2.put("enable_notification", this.f28823c);
            jSONObject2.put("show_7factors_card", this.f28837ot);
            jSONObject2.put("open_market_in_app", this.f28843w);
            jSONObject2.put("resume_task", this.f28827e);
            jSONObject.put("download_conf", jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }
}
