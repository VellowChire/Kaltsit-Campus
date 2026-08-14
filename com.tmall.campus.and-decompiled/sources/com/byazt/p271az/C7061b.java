package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.ogx.C9285a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.b */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 545})
public class C7061b {

    /* JADX INFO: renamed from: a */
    public int f28806a;

    /* JADX INFO: renamed from: dt */
    public int f28807dt;

    /* JADX INFO: renamed from: i */
    public int f28808i;

    /* JADX INFO: renamed from: t */
    public String f28809t;

    /* JADX INFO: renamed from: vf */
    public int f28810vf;

    /* JADX INFO: renamed from: w */
    public boolean f28811w;

    public C7061b(JSONObject jSONObject) {
        this.f28811w = false;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_live");
        if (jSONObjectOptJSONObject != null) {
            this.f28811w = true;
            m27596a(jSONObjectOptJSONObject.optInt("reward_live_type", 1));
            m27602t(jSONObjectOptJSONObject.optInt("reward_live_style", 1));
            m27604vf(jSONObjectOptJSONObject.optString("reward_live_text"));
            m27608vf(jSONObjectOptJSONObject.optInt("reward_start_time", 5));
            m27597dt(jSONObjectOptJSONObject.optInt("reward_close_time", 10));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m27609vf(JSONObject jSONObject) {
        if (this.f28811w) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("reward_live_type", this.f28810vf);
                jSONObject2.put("reward_live_style", this.f28806a);
                jSONObject2.put("reward_live_text", this.f28809t);
                jSONObject2.put("reward_start_time", this.f28807dt);
                jSONObject2.put("reward_close_time", this.f28808i);
                jSONObject2.put("isValid", this.f28811w);
                jSONObject.put("reward_live", jSONObject2);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m27605vf(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return false;
        }
        return c7061bM27599g.f28811w;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27610vf() {
        return this.f28811w;
    }

    /* JADX INFO: renamed from: a */
    public static int m27595a(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return 1;
        }
        return c7061bM27599g.f28810vf;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m27603t(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        return c7061bM27599g == null || !c7061bM27599g.f28811w || c7061bM27599g.f28810vf == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m27598dt(C7088k c7088k) {
        int i;
        C7061b c7061bM27599g = m27599g(c7088k);
        return c7061bM27599g != null && c7061bM27599g.f28811w && C9285a.m43852vf().m43873vf(c7088k) && ((i = c7061bM27599g.f28810vf) == 3 || i == 4);
    }

    /* JADX INFO: renamed from: a */
    private void m27596a(int i) {
        if (i != 2 && i != 3 && i != 4 && i != 1) {
            i = 1;
        }
        this.f28810vf = i;
    }

    /* JADX INFO: renamed from: i */
    public static int m27600i(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return 1;
        }
        return c7061bM27599g.f28806a;
    }

    /* JADX INFO: renamed from: t */
    private void m27602t(int i) {
        if (i != 1 && i != 2 && i != 3) {
            i = 1;
        }
        this.f28806a = i;
    }

    /* JADX INFO: renamed from: w */
    public static String m27606w(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return "去抖音观看直播\n可提前5s获得奖励哦";
        }
        return c7061bM27599g.f28809t;
    }

    /* JADX INFO: renamed from: vf */
    private void m27604vf(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.f28806a == 3) {
                str = "5s后将为你自动打开抖音\n在抖音观看直播\n可提前5s获得奖励哦";
            } else {
                str = "去抖音观看直播\n可提前5s获得奖励哦";
            }
        }
        this.f28809t = str;
    }

    /* JADX INFO: renamed from: mj */
    public static int m27601mj(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return 5;
        }
        return Math.max(c7061bM27599g.f28807dt, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m27608vf(int i) {
        this.f28807dt = i;
    }

    /* JADX INFO: renamed from: y */
    public static int m27607y(C7088k c7088k) {
        C7061b c7061bM27599g = m27599g(c7088k);
        if (c7061bM27599g == null) {
            return 10;
        }
        return Math.max(c7061bM27599g.f28808i, 3);
    }

    /* JADX INFO: renamed from: dt */
    private void m27597dt(int i) {
        if (i <= 3) {
            i = 3;
        }
        this.f28808i = i;
    }

    /* JADX INFO: renamed from: g */
    private static C7061b m27599g(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28206fw();
    }
}
