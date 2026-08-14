package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.jr */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 509})
public class C7086jr {

    /* JADX INFO: renamed from: a */
    public int f29152a;

    /* JADX INFO: renamed from: dt */
    public int f29153dt;

    /* JADX INFO: renamed from: fo */
    public int f29154fo;

    /* JADX INFO: renamed from: g */
    public int f29155g;

    /* JADX INFO: renamed from: h */
    public boolean f29156h;

    /* JADX INFO: renamed from: i */
    public int f29157i;

    /* JADX INFO: renamed from: ju */
    public int f29158ju;

    /* JADX INFO: renamed from: l */
    public String f29159l;

    /* JADX INFO: renamed from: lg */
    public int f29160lg;

    /* JADX INFO: renamed from: mj */
    public boolean f29161mj;

    /* JADX INFO: renamed from: qa */
    public boolean f29162qa;

    /* JADX INFO: renamed from: t */
    public boolean f29163t;

    /* JADX INFO: renamed from: vf */
    public boolean f29164vf;

    /* JADX INFO: renamed from: w */
    public int f29165w;

    /* JADX INFO: renamed from: y */
    public int f29166y;

    /* JADX INFO: renamed from: z */
    public String f29167z;

    public C7086jr(JSONObject jSONObject) {
        this.f29154fo = 0;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_draw");
        if (jSONObjectOptJSONObject != null) {
            this.f29152a = jSONObjectOptJSONObject.optInt("max_draw_play_time", 10);
            this.f29153dt = jSONObjectOptJSONObject.optInt("draw_rewarded_play_time", 30);
            this.f29157i = jSONObjectOptJSONObject.optInt("skip_btn_left_style", 0);
            this.f29165w = jSONObjectOptJSONObject.optInt("skip_btn_right_style", 0);
            this.f29161mj = jSONObjectOptJSONObject.optBoolean("auto_slide", false);
            this.f29166y = jSONObjectOptJSONObject.optInt("show_time_type", 0);
            this.f29155g = jSONObjectOptJSONObject.optInt("tip_time", 0);
            this.f29154fo = jSONObjectOptJSONObject.optInt("show_type", 0);
            this.f29163t = jSONObjectOptJSONObject.optBoolean("single_max_countdown", false);
            this.f29167z = jSONObjectOptJSONObject.optString("top_template_url");
            this.f29159l = jSONObjectOptJSONObject.optString("top_template_md5");
            this.f29158ju = jSONObjectOptJSONObject.optInt("top_template_timeout");
            this.f29156h = jSONObjectOptJSONObject.optBoolean("can_cancel");
            this.f29160lg = jSONObjectOptJSONObject.optInt("init_status_time", 0);
            this.f29162qa = jSONObjectOptJSONObject.optBoolean("is_pause_tip_by_express", false);
        } else {
            this.f29152a = 10;
            this.f29153dt = 30;
        }
        if (jSONObject.optJSONObject("group_info") != null) {
            this.f29164vf = !TextUtils.isEmpty(r6.optString("group_id"));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28095vf(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("max_draw_play_time", this.f29152a);
            jSONObject2.put("draw_rewarded_play_time", this.f29153dt);
            jSONObject2.put("skip_btn_left_style", this.f29157i);
            jSONObject2.put("skip_btn_right_style", this.f29165w);
            jSONObject2.put("auto_slide", this.f29161mj);
            jSONObject2.put("show_time_type", this.f29166y);
            jSONObject2.put("show_type", this.f29154fo);
            jSONObject2.put("tip_time", this.f29155g);
            jSONObject2.put("single_max_countdown", this.f29163t);
            jSONObject2.put("top_template_url", this.f29167z);
            jSONObject2.put("top_template_md5", this.f29159l);
            jSONObject2.put("top_template_timeout", this.f29158ju);
            jSONObject2.put("can_cancel", this.f29156h);
            jSONObject2.put("init_status_time", this.f29160lg);
            jSONObject2.put("is_pause_tip_by_express", this.f29162qa);
            jSONObject.put("reward_draw", jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: cz */
    private static C7086jr m28079cz(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28218gk();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28091vf(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return false;
        }
        return c7086jrM28079cz.f29164vf;
    }

    /* JADX INFO: renamed from: a */
    public static int m28078a(C7088k c7088k) {
        int i;
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz != null && (i = c7086jrM28079cz.f29152a) > 0) {
            return i;
        }
        return 10;
    }

    /* JADX INFO: renamed from: t */
    public static int m28090t(C7088k c7088k) {
        int i;
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz != null && (i = c7086jrM28079cz.f29153dt) > 0) {
            return i;
        }
        return 30;
    }

    /* JADX INFO: renamed from: dt */
    public static int m28080dt(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 0;
        }
        return c7086jrM28079cz.f29157i;
    }

    /* JADX INFO: renamed from: i */
    public static int m28084i(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 0;
        }
        return c7086jrM28079cz.f29165w;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28092w(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return false;
        }
        return c7086jrM28079cz.f29161mj;
    }

    /* JADX INFO: renamed from: mj */
    public static int m28088mj(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 10;
        }
        if (c7086jrM28079cz.f29166y == 1) {
            return Math.min((int) Math.max(C7104ox.m28720mj(c7088k), m28090t(c7088k)), 60);
        }
        return m28090t(c7088k);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m28093y(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        return c7086jrM28079cz != null && m28091vf(c7088k) && c7086jrM28079cz.f29154fo == 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m28082g(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 25;
        }
        return c7086jrM28079cz.f29155g;
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m28081fo(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return false;
        }
        return c7086jrM28079cz.f29163t;
    }

    /* JADX INFO: renamed from: z */
    public static String m28094z(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return null;
        }
        return c7086jrM28079cz.f29167z;
    }

    /* JADX INFO: renamed from: l */
    public static String m28086l(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return null;
        }
        return c7086jrM28079cz.f29159l;
    }

    /* JADX INFO: renamed from: ju */
    public static int m28085ju(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 0;
        }
        return c7086jrM28079cz.f29158ju;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m28083h(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return false;
        }
        return c7086jrM28079cz.f29156h;
    }

    /* JADX INFO: renamed from: lg */
    public static int m28087lg(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return 0;
        }
        return c7086jrM28079cz.f29160lg;
    }

    /* JADX INFO: renamed from: qa */
    public static boolean m28089qa(C7088k c7088k) {
        C7086jr c7086jrM28079cz = m28079cz(c7088k);
        if (c7086jrM28079cz == null) {
            return false;
        }
        return c7086jrM28079cz.f29162qa;
    }
}
