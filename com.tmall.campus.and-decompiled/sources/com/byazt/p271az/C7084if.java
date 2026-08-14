package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.bhi.C7233a;
import com.byazt.p397gs.C8055dt;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.xlh.InterfaceC10749i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.if */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 307})
public class C7084if {

    /* JADX INFO: renamed from: g */
    public static JSONObject f29140g;

    /* JADX INFO: renamed from: a */
    public int f29141a;

    /* JADX INFO: renamed from: dt */
    public int f29142dt;

    /* JADX INFO: renamed from: i */
    public int f29143i;

    /* JADX INFO: renamed from: mj */
    public C7080gt f29144mj;

    /* JADX INFO: renamed from: t */
    public int f29145t;

    /* JADX INFO: renamed from: vf */
    public int f29146vf;

    /* JADX INFO: renamed from: w */
    public C7082hz f29147w;

    /* JADX INFO: renamed from: y */
    public JSONObject f29148y;

    public C7084if(JSONObject jSONObject, String str, C7101oi c7101oi) {
        this.f29146vf = 2;
        this.f29141a = 0;
        this.f29145t = 1;
        this.f29142dt = 0;
        this.f29143i = 100;
        if (jSONObject == null) {
            return;
        }
        this.f29146vf = jSONObject.optInt("render_control", c7101oi != null ? c7101oi.f29439mj : 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject != null) {
            this.f29141a = jSONObjectOptJSONObject.optInt("render_sequence", 0);
            this.f29145t = jSONObjectOptJSONObject.optInt("backup_render_control", 1);
            this.f29142dt = jSONObjectOptJSONObject.optInt("render_thread", 0);
            this.f29143i = jSONObjectOptJSONObject.optInt("reserve_time", 100);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject2 != null) {
            C7082hz c7082hz = new C7082hz();
            c7082hz.m28011a(jSONObjectOptJSONObject2.optString("id"));
            c7082hz.m28025t(jSONObjectOptJSONObject2.optString("md5"));
            c7082hz.m28013dt(jSONObjectOptJSONObject2.optString("url"));
            c7082hz.m28019i(jSONObjectOptJSONObject2.optString("data"));
            c7082hz.m28029w(jSONObjectOptJSONObject2.optString("diff_data"));
            c7082hz.m28023mj(jSONObjectOptJSONObject2.optString("dynamic_creative"));
            c7082hz.m28027vf(jSONObjectOptJSONObject2.optString("version"));
            c7082hz.m28031y(jSONObjectOptJSONObject2.optString("material_type"));
            c7082hz.m28017g(jSONObjectOptJSONObject2.optString("ugen_url"));
            c7082hz.m28015fo(jSONObjectOptJSONObject2.optString("ugen_md5"));
            c7082hz.m28021l(jSONObjectOptJSONObject2.optString("express_gesture_priority"));
            c7082hz.m28033z(jSONObjectOptJSONObject2.optString("engine_version"));
            this.f29147w = c7082hz;
            C8055dt c8055dtM28062vf = m28062vf(str);
            if (c8055dtM28062vf != null) {
                C8102a.m36397vf(c8055dtM28062vf);
            }
            C9488fo.m45374vf(c7082hz.m28016g(), c7082hz.m28014fo(), (InterfaceC9492t) null);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject3 != null) {
            C7080gt c7080gtM27990vf = C7080gt.m27990vf(jSONObjectOptJSONObject3);
            this.f29144mj = c7080gtM27990vf;
            C7233a.m29839vf().m29848vf(c7080gtM27990vf, str, "ad");
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject4 != null) {
            this.f29148y = jSONObjectOptJSONObject4;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m28064vf(C7088k c7088k, int i) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return;
        }
        c7084ifM28054h.f29146vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m28066vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
                if (jSONObjectOptJSONObject != null) {
                    f29140g = jSONObjectOptJSONObject.optJSONObject("dark_mode_config");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m28065vf(InterfaceC10749i interfaceC10749i) {
        try {
            interfaceC10749i.put("dark_mode_config", f29140g.toString());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28050a(InterfaceC10749i interfaceC10749i) {
        try {
            f29140g = new JSONObject(interfaceC10749i.getString("dark_mode_config", ""));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m28063vf() {
        return f29140g;
    }

    /* JADX INFO: renamed from: a */
    public void m28071a(JSONObject jSONObject) {
        try {
            jSONObject.put("render_control", this.f29146vf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("render_sequence", this.f29141a);
            jSONObject2.put("backup_render_control", this.f29145t);
            jSONObject2.put("render_thread", this.f29142dt);
            jSONObject2.put("reserve_time", this.f29143i);
            jSONObject.put("render", jSONObject2);
            if (this.f29147w != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", this.f29147w.m28010a());
                jSONObject3.put("md5", this.f29147w.m28024t());
                jSONObject3.put("url", this.f29147w.m28012dt());
                jSONObject3.put("data", this.f29147w.m28018i());
                jSONObject3.put("diff_data", this.f29147w.m28028w());
                jSONObject3.put("version", this.f29147w.m28026vf());
                jSONObject3.put("dynamic_creative", this.f29147w.m28022mj());
                jSONObject3.put("material_type", this.f29147w.m28030y());
                jSONObject3.put("ugen_url", this.f29147w.m28016g());
                jSONObject3.put("ugen_md5", this.f29147w.m28014fo());
                jSONObject3.put("engine_version", this.f29147w.m28032z());
                jSONObject3.put("express_gesture_priority", this.f29147w.m28020l());
                jSONObject.put("tpl_info", jSONObject3);
            }
            jSONObject.put("dynamic_creative", this.f29148y);
            C7080gt c7080gt = this.f29144mj;
            if (c7080gt != null) {
                jSONObject.put("tpl_info_v3", c7080gt.m27993g());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C8055dt m28062vf(String str) {
        C7082hz c7082hz = this.f29147w;
        if (c7082hz == null) {
            return null;
        }
        String strM28010a = c7082hz.m28010a();
        String strM28012dt = this.f29147w.m28012dt();
        String strM28024t = this.f29147w.m28024t();
        String strM28018i = this.f29147w.m28018i();
        return C8055dt.m36066vf().m36072vf(strM28010a).m36067a(strM28024t).m36071t(strM28012dt).m36069dt(strM28018i).m36070i(this.f29147w.m28026vf()).m36073w(String.valueOf(str));
    }

    /* JADX INFO: renamed from: h */
    private static C7084if m28054h(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28387sx();
    }

    /* JADX INFO: renamed from: vf */
    public static int m28061vf(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return 2;
        }
        return c7084ifM28054h.f29146vf;
    }

    /* JADX INFO: renamed from: a */
    public static int m28049a(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return 0;
        }
        return c7084ifM28054h.f29141a;
    }

    /* JADX INFO: renamed from: t */
    public static int m28059t(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return 1;
        }
        return c7084ifM28054h.f29145t;
    }

    /* JADX INFO: renamed from: dt */
    public static int m28051dt(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return 0;
        }
        return c7084ifM28054h.f29142dt;
    }

    /* JADX INFO: renamed from: i */
    public static int m28055i(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return 100;
        }
        return c7084ifM28054h.f29143i;
    }

    /* JADX INFO: renamed from: w */
    public static C7082hz m28068w(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return null;
        }
        return c7084ifM28054h.f29147w;
    }

    /* JADX INFO: renamed from: mj */
    public static C7080gt m28058mj(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return null;
        }
        return c7084ifM28054h.f29144mj;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m28069y(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return false;
        }
        C7082hz c7082hz = c7084ifM28054h.f29147w;
        if (c7082hz != null) {
            return !TextUtils.isEmpty(c7082hz.m28032z());
        }
        int i = c7084ifM28054h.f29141a;
        return i == 9 || i == 10;
    }

    /* JADX INFO: renamed from: g */
    public static C8055dt m28053g(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return null;
        }
        return c7084ifM28054h.m28062vf(String.valueOf(C11136po.m54514l(c7088k)));
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m28052fo(C7088k c7088k) {
        return c7088k != null && m28049a(c7088k) == 7;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m28070z(C7088k c7088k) {
        return c7088k != null && m28049a(c7088k) == 3;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m28057l(C7088k c7088k) {
        return c7088k != null && m28049a(c7088k) == 10;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28067vf(int i) {
        JSONObject jSONObject = f29140g;
        if (jSONObject == null) {
            return i == 1 || i == 5 || i == 8;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("support_slot_type");
            if (jSONArrayOptJSONArray == null) {
                return i == 1 || i == 5 || i == 8;
            }
            int length = jSONArrayOptJSONArray.length();
            if (length == 0) {
                return i == 1 || i == 5 || i == 8;
            }
            for (int i2 = 0; i2 < length; i2++) {
                if (i == jSONArrayOptJSONArray.optInt(i2)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return i == 1 || i == 5 || i == 8;
        }
    }

    /* JADX INFO: renamed from: ju */
    public static JSONObject m28056ju(C7088k c7088k) {
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null) {
            return null;
        }
        return c7084ifM28054h.f29148y;
    }

    /* JADX INFO: renamed from: vf */
    public static double m28060vf(C7088k c7088k, double d) {
        JSONObject jSONObject;
        double d2;
        C7084if c7084ifM28054h = m28054h(c7088k);
        if (c7084ifM28054h == null || c7084ifM28054h.f29146vf != 2) {
            return 0.0d;
        }
        int i = c7084ifM28054h.f29141a;
        if ((i != 10 && i != 9) || (jSONObject = c7084ifM28054h.f29148y) == null) {
            return 0.0d;
        }
        try {
            int iOptInt = jSONObject.optInt("layout_type");
            if (iOptInt <= 0) {
                return 0.0d;
            }
            switch (iOptInt) {
                case 1:
                case 2:
                    d2 = 0.8999999761581421d;
                    break;
                case 3:
                    d2 = 1.0d;
                    break;
                case 4:
                    d2 = 0.5d;
                    break;
                case 5:
                case 6:
                    d2 = 2.4000000953674316d;
                    break;
                case 7:
                    d2 = 2.0d;
                    break;
                default:
                    return 0.0d;
            }
            return d / d2;
        } catch (Exception unused) {
            return 0.0d;
        }
    }
}
