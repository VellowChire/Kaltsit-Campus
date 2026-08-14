package com.byazt.p271az;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.mp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1764})
public class C7096mp {

    /* JADX INFO: renamed from: a */
    public String f29390a;

    /* JADX INFO: renamed from: dt */
    public int f29391dt;

    /* JADX INFO: renamed from: fo */
    public int f29392fo;

    /* JADX INFO: renamed from: g */
    public int f29393g;

    /* JADX INFO: renamed from: i */
    public String f29394i;

    /* JADX INFO: renamed from: ju */
    public boolean f29395ju;

    /* JADX INFO: renamed from: l */
    public int f29396l;

    /* JADX INFO: renamed from: mj */
    public String f29397mj;

    /* JADX INFO: renamed from: t */
    public int f29398t;

    /* JADX INFO: renamed from: vf */
    public int f29399vf;

    /* JADX INFO: renamed from: w */
    public String f29400w;

    /* JADX INFO: renamed from: y */
    public String f29401y;

    /* JADX INFO: renamed from: z */
    public int f29402z;

    public C7096mp(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("live_ad")) == null) {
            return;
        }
        this.f29395ju = true;
        m28601vf(jSONObjectOptJSONObject.optInt("live_show_time", 60));
        this.f29390a = jSONObjectOptJSONObject.optString("live_author_nickname");
        this.f29398t = jSONObjectOptJSONObject.optInt("live_author_follower_count", -1);
        this.f29391dt = jSONObjectOptJSONObject.optInt("live_watch_count", -1);
        this.f29394i = jSONObjectOptJSONObject.optString("live_description");
        this.f29400w = jSONObjectOptJSONObject.optString("live_feed_url");
        this.f29397mj = jSONObjectOptJSONObject.optString("live_cover_image_url");
        this.f29401y = jSONObjectOptJSONObject.optString("live_avatar_url");
        this.f29393g = jSONObjectOptJSONObject.optInt("live_avatar_width");
        this.f29392fo = jSONObjectOptJSONObject.optInt("live_avatar_height");
        this.f29402z = jSONObjectOptJSONObject.optInt("live_cover_width");
        this.f29396l = jSONObjectOptJSONObject.optInt("live_cover_height");
    }

    /* JADX INFO: renamed from: vf */
    public boolean m28603vf() {
        return this.f29395ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m28602vf(JSONObject jSONObject) {
        if (this.f29395ju) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("live_show_time", this.f29399vf);
                jSONObject2.put("live_author_nickname", this.f29390a);
                jSONObject2.put("live_author_follower_count", this.f29398t);
                jSONObject2.put("live_watch_count", this.f29391dt);
                jSONObject2.put("live_description", this.f29394i);
                jSONObject2.put("live_feed_url", this.f29400w);
                jSONObject2.put("live_cover_image_url", this.f29397mj);
                jSONObject2.put("live_avatar_url", this.f29401y);
                jSONObject2.put("live_cover_width", this.f29402z);
                jSONObject2.put("live_cover_height", this.f29396l);
                jSONObject2.put("live_avatar_width", this.f29393g);
                jSONObject2.put("live_avatar_height", this.f29392fo);
                jSONObject2.put("isValid", this.f29395ju);
                jSONObject.put("live_ad", jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static C7096mp m28591h(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28491wi();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28597vf(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return false;
        }
        return c7096mpM28591h.f29395ju;
    }

    /* JADX INFO: renamed from: a */
    public static int m28587a(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29399vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m28601vf(int i) {
        if (i <= 0 || i > 300) {
            i = 60;
        }
        this.f29399vf = i;
    }

    /* JADX INFO: renamed from: t */
    public static String m28596t(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return "";
        }
        return c7096mpM28591h.f29390a;
    }

    /* JADX INFO: renamed from: dt */
    public static int m28588dt(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29398t;
    }

    /* JADX INFO: renamed from: i */
    public static int m28592i(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29391dt;
    }

    /* JADX INFO: renamed from: w */
    public static String m28598w(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return "";
        }
        return c7096mpM28591h.f29394i;
    }

    /* JADX INFO: renamed from: mj */
    public static String m28595mj(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return "";
        }
        return c7096mpM28591h.f29400w;
    }

    /* JADX INFO: renamed from: y */
    public static String m28599y(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return "";
        }
        return c7096mpM28591h.f29397mj;
    }

    /* JADX INFO: renamed from: g */
    public static String m28590g(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return "";
        }
        return c7096mpM28591h.f29401y;
    }

    /* JADX INFO: renamed from: fo */
    public static int m28589fo(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29393g;
    }

    /* JADX INFO: renamed from: z */
    public static int m28600z(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29392fo;
    }

    /* JADX INFO: renamed from: l */
    public static int m28594l(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29402z;
    }

    /* JADX INFO: renamed from: ju */
    public static int m28593ju(C7088k c7088k) {
        C7096mp c7096mpM28591h = m28591h(c7088k);
        if (c7096mpM28591h == null) {
            return 0;
        }
        return c7096mpM28591h.f29396l;
    }
}
