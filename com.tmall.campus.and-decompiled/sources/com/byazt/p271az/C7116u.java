package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10749i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.u */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES})
public class C7116u {

    /* JADX INFO: renamed from: a */
    public static int f29587a = 0;

    /* JADX INFO: renamed from: t */
    public static int f29588t = 0;

    /* JADX INFO: renamed from: vf */
    public static long f29589vf = 27000;

    /* JADX INFO: renamed from: c */
    public int f29590c;

    /* JADX INFO: renamed from: cp */
    public int f29591cp;

    /* JADX INFO: renamed from: cz */
    public double f29592cz;

    /* JADX INFO: renamed from: dt */
    public String f29593dt;

    /* JADX INFO: renamed from: e */
    public boolean f29594e;

    /* JADX INFO: renamed from: fo */
    public double f29595fo;

    /* JADX INFO: renamed from: g */
    public boolean f29596g;

    /* JADX INFO: renamed from: gn */
    public boolean f29597gn;

    /* JADX INFO: renamed from: h */
    public int f29598h;

    /* JADX INFO: renamed from: i */
    public int f29599i;

    /* JADX INFO: renamed from: jq */
    public boolean f29600jq;

    /* JADX INFO: renamed from: ju */
    public int f29601ju;

    /* JADX INFO: renamed from: l */
    public int f29602l;

    /* JADX INFO: renamed from: lg */
    public int f29603lg;

    /* JADX INFO: renamed from: mg */
    public int f29604mg;

    /* JADX INFO: renamed from: mj */
    public boolean f29605mj;

    /* JADX INFO: renamed from: n */
    public float f29606n;

    /* JADX INFO: renamed from: ot */
    public int f29607ot;

    /* JADX INFO: renamed from: p */
    public boolean f29608p;

    /* JADX INFO: renamed from: pw */
    public ArrayList<C7117vc> f29609pw;

    /* JADX INFO: renamed from: qa */
    public boolean f29610qa;

    /* JADX INFO: renamed from: r */
    public int f29611r;

    /* JADX INFO: renamed from: s */
    public int f29612s;

    /* JADX INFO: renamed from: td */
    public boolean f29613td;

    /* JADX INFO: renamed from: tn */
    public double f29614tn;

    /* JADX INFO: renamed from: w */
    public boolean f29615w;

    /* JADX INFO: renamed from: ww */
    public C7060au f29616ww;

    /* JADX INFO: renamed from: y */
    public double f29617y;

    /* JADX INFO: renamed from: yz */
    public boolean f29618yz;

    /* JADX INFO: renamed from: z */
    public String f29619z;

    public C7116u(JSONObject jSONObject) {
        this.f29591cp = 0;
        this.f29608p = false;
        this.f29594e = false;
        this.f29609pw = new ArrayList<>();
        this.f29606n = 1.0f;
        this.f29612s = 0;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward");
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("retain_dialog_config");
            if (jSONArrayOptJSONArray != null) {
                this.f29609pw = new ArrayList<>();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        this.f29609pw.add(new C7117vc(jSONObjectOptJSONObject2));
                    }
                }
            }
            this.f29616ww = new C7060au(jSONObjectOptJSONObject);
            this.f29618yz = jSONObjectOptJSONObject.optBoolean("endcard_transform_enabled", false);
            this.f29612s = jSONObjectOptJSONObject.optInt("video_no_play_start", 0);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject3 != null) {
            this.f29599i = jSONObjectOptJSONObject3.optInt("reward_amount", 0);
            this.f29593dt = jSONObjectOptJSONObject3.optString("reward_name", "");
            this.f29615w = jSONObjectOptJSONObject3.optBoolean("reward_info_show", false);
            this.f29601ju = jSONObjectOptJSONObject3.optInt("reward_back_type", 0);
            this.f29598h = jSONObjectOptJSONObject3.optInt("reward_backup_timing", 0);
            this.f29603lg = jSONObjectOptJSONObject3.optInt("reward_backup_duration", Integer.MAX_VALUE);
            this.f29604mg = jSONObjectOptJSONObject3.optInt("reward_is_callback", 0);
            this.f29597gn = jSONObjectOptJSONObject3.optBoolean("reward_need_click", false);
            this.f29606n = (float) jSONObjectOptJSONObject3.optDouble("reward_speed_time", 1.0d);
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("reward_advanced_config");
            if (jSONObjectOptJSONObject4 != null) {
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("easy_playable");
                if (jSONObjectOptJSONObject5 != null) {
                    this.f29605mj = jSONObjectOptJSONObject5.optBoolean("enable");
                    double dOptDouble = jSONObjectOptJSONObject5.optDouble("propose_reward", 0.0d);
                    this.f29617y = dOptDouble;
                    if (dOptDouble < 0.0d) {
                        this.f29617y = 0.0d;
                    }
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("play_complete");
                if (jSONObjectOptJSONObject6 != null) {
                    this.f29596g = jSONObjectOptJSONObject6.optBoolean("enable");
                    double dOptDouble2 = jSONObjectOptJSONObject6.optDouble("propose_reward", 0.0d);
                    this.f29595fo = dOptDouble2;
                    if (dOptDouble2 < 0.0d) {
                        this.f29595fo = 0.0d;
                    }
                    this.f29619z = jSONObjectOptJSONObject6.optString("tip_toast");
                    this.f29602l = jSONObjectOptJSONObject6.optInt("min_duration");
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("playable_interactive");
                if (jSONObjectOptJSONObject7 != null) {
                    this.f29610qa = jSONObjectOptJSONObject7.optBoolean("enable");
                    this.f29592cz = jSONObjectOptJSONObject7.optDouble("propose_reward", 0.0d);
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("click_landing");
                if (jSONObjectOptJSONObject8 != null) {
                    this.f29600jq = jSONObjectOptJSONObject8.optBoolean("enable");
                    this.f29614tn = jSONObjectOptJSONObject8.optDouble("propose_reward", 0.0d);
                    this.f29590c = jSONObjectOptJSONObject8.optInt("landing_view_time", 5);
                }
            }
        }
        this.f29607ot = jSONObject.optInt("reward_full_play_time", 30);
        this.f29591cp = jSONObject.optInt("reward_full_time_type", 0);
        this.f29613td = jSONObject.optBoolean("interstitial_bg_transparent", false);
        this.f29611r = jSONObject.optInt("template_sign", 0);
        this.f29608p = jSONObject.optBoolean("__is_use_local_time", false);
        this.f29594e = jSONObject.optBoolean("__is_click_landing_reward", false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m28900vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                f29589vf = jSONObjectOptJSONObject.optLong("reward_time_limited", 27000L);
                f29587a = jSONObjectOptJSONObject.optInt("reward_force_close_max_count", 0);
                f29588t = jSONObjectOptJSONObject.optInt("reward_local_countdown_close_style", 0);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m28899vf(InterfaceC10749i interfaceC10749i) {
        interfaceC10749i.put("reward_time_limited", f29589vf);
        interfaceC10749i.put("reward_force_close_max_count", f29587a);
        interfaceC10749i.put("reward_local_countdown_close_style", f29588t);
    }

    /* JADX INFO: renamed from: a */
    public static void m28870a(InterfaceC10749i interfaceC10749i) {
        f29589vf = interfaceC10749i.get("reward_time_limited", 27000L);
        f29587a = interfaceC10749i.get("reward_force_close_max_count", 0);
        f29588t = interfaceC10749i.get("reward_local_countdown_close_style", 0);
    }

    /* JADX INFO: renamed from: a */
    public void m28906a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            ArrayList<C7117vc> arrayList = this.f29609pw;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<C7117vc> it = this.f29609pw.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m28911vf());
                }
            }
            jSONObject2.put("retain_dialog_config", jSONArray);
            C7060au c7060au = this.f29616ww;
            if (c7060au != null) {
                c7060au.m27594vf(jSONObject2);
            }
            jSONObject2.put("endcard_transform_enabled", this.f29618yz);
            jSONObject2.put("video_no_play_start", this.f29612s);
            jSONObject.put("reward", jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("reward_name", this.f29593dt);
            jSONObject3.put("reward_amount", this.f29599i);
            jSONObject3.put("reward_info_show", this.f29615w);
            jSONObject3.put("reward_back_type", this.f29601ju);
            jSONObject3.put("reward_backup_timing", this.f29598h);
            jSONObject3.put("reward_backup_duration", this.f29603lg);
            jSONObject3.put("reward_is_callback", this.f29604mg);
            jSONObject3.put("reward_need_click", this.f29597gn);
            jSONObject3.put("reward_speed_time", this.f29606n);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("enable", this.f29605mj);
            jSONObject5.put("propose_reward", this.f29617y);
            jSONObject4.put("easy_playable", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("enable", this.f29596g);
            jSONObject6.put("propose_reward", this.f29595fo);
            jSONObject6.put("tip_toast", this.f29619z);
            jSONObject6.put("min_duration", this.f29602l);
            jSONObject4.put("play_complete", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("enable", this.f29610qa);
            jSONObject7.put("propose_reward", this.f29592cz);
            jSONObject4.put("playable_interactive", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("enable", this.f29600jq);
            jSONObject8.put("propose_reward", this.f29614tn);
            jSONObject8.put("landing_view_time", this.f29590c);
            jSONObject4.put("click_landing", jSONObject8);
            jSONObject3.put("reward_advanced_config", jSONObject4);
            jSONObject.put("reward_data", jSONObject3);
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            jSONObject.put("reward_full_play_time", this.f29607ot);
            jSONObject.put("reward_full_time_type", this.f29591cp);
            jSONObject.put("interstitial_bg_transparent", this.f29613td);
            jSONObject.put("template_sign", this.f29611r);
            jSONObject.put("__is_use_local_time", this.f29608p);
            jSONObject.put("__is_click_landing_reward", this.f29594e);
        } catch (JSONException e3) {
            C8826qa.m41139vf(e3);
        }
    }

    /* JADX INFO: renamed from: mg */
    private static C7116u m28884mg(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28333ox();
    }

    /* JADX INFO: renamed from: vf */
    public static String m28897vf(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return "";
        }
        return c7116uM28884mg.f29593dt;
    }

    /* JADX INFO: renamed from: a */
    public static int m28866a(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0;
        }
        return c7116uM28884mg.f29599i;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28891t(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29615w;
    }

    /* JADX INFO: renamed from: vf */
    public static long m28896vf() {
        return f29589vf;
    }

    /* JADX INFO: renamed from: a */
    public static long m28868a() {
        return f29587a;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28890t() {
        return f29588t == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m28874dt(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return c7116uM28884mg != null && c7116uM28884mg.f29601ju == 1;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m28879i(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29605mj;
    }

    /* JADX INFO: renamed from: w */
    public static double m28901w(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0.0d;
        }
        return c7116uM28884mg.f29617y;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m28885mj(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29596g;
    }

    /* JADX INFO: renamed from: y */
    public static double m28903y(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0.0d;
        }
        return c7116uM28884mg.f29595fo;
    }

    /* JADX INFO: renamed from: g */
    public static String m28877g(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return "";
        }
        return TextUtils.isEmpty(c7116uM28884mg.f29619z) ? "别急着跳过，继续观看完整视频，可获得更多额外奖励～" : c7116uM28884mg.f29619z;
    }

    /* JADX INFO: renamed from: fo */
    public static int m28876fo(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 30000;
        }
        int iMax = Math.max(c7116uM28884mg.f29602l, 30);
        return (iMax <= 60 ? iMax : 30) * 1000;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m28905z(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29610qa;
    }

    /* JADX INFO: renamed from: l */
    public static double m28882l(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0.0d;
        }
        return c7116uM28884mg.f29592cz;
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m28881ju(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29600jq;
    }

    /* JADX INFO: renamed from: h */
    public static int m28878h(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 5;
        }
        return Math.max(5, c7116uM28884mg.f29590c);
    }

    /* JADX INFO: renamed from: vf */
    public static float m28895vf(C7088k c7088k, int i) {
        double dM28901w;
        if (i == 0) {
            return 1.0f;
        }
        if (i == 1) {
            dM28901w = m28901w(c7088k);
        } else if (i == 2) {
            dM28901w = m28903y(c7088k);
        } else {
            if (i != 3) {
                return 0.0f;
            }
            dM28901w = m28882l(c7088k);
        }
        return (float) dM28901w;
    }

    /* JADX INFO: renamed from: lg */
    public static int m28883lg(C7088k c7088k) {
        int i;
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null && (i = c7116uM28884mg.f29607ot) >= 10 && i <= 60) {
            return i;
        }
        return 30;
    }

    /* JADX INFO: renamed from: qa */
    public static int m28889qa(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0;
        }
        return c7116uM28884mg.f29591cp;
    }

    /* JADX INFO: renamed from: cz */
    public static boolean m28873cz(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null && c7116uM28884mg.f29608p) {
            return C7115tn.m28849dt(c7088k) || m28889qa(c7088k) == 1 || m28889qa(c7088k) == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: jq */
    public static boolean m28880jq(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return c7116uM28884mg != null && c7116uM28884mg.f29608p && m28889qa(c7088k) == 1;
    }

    /* JADX INFO: renamed from: tn */
    public static boolean m28894tn(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null && c7116uM28884mg.f29594e) {
            return m28881ju(c7088k);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m28898vf(C7088k c7088k, boolean z) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null) {
            c7116uM28884mg.f29608p = z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28869a(C7088k c7088k, boolean z) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null) {
            c7116uM28884mg.f29594e = z;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList<C7117vc> m28871c(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null) {
            return c7116uM28884mg.f29609pw;
        }
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: ot */
    public static boolean m28886ot(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return c7116uM28884mg != null && c7116uM28884mg.f29598h == 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m28867a(C7088k c7088k, int i) {
        int i2;
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return (c7116uM28884mg != null && (i2 = c7116uM28884mg.f29603lg) > 0) ? Math.min(i, i2) : i;
    }

    /* JADX INFO: renamed from: cp */
    public static C7060au m28872cp(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null) {
            return c7116uM28884mg.f29616ww;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m28887p(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg != null) {
            return c7116uM28884mg.f29613td;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m28875e(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29618yz;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28892t(C7088k c7088k, boolean z) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return (c7116uM28884mg != null && z && c7116uM28884mg.f29612s == 1) ? false : true;
    }

    /* JADX INFO: renamed from: pw */
    public static boolean m28888pw(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        return c7116uM28884mg != null && c7116uM28884mg.f29604mg == 1;
    }

    /* JADX INFO: renamed from: ww */
    public static float m28902ww(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 1.0f;
        }
        return c7116uM28884mg.f29606n;
    }

    /* JADX INFO: renamed from: td */
    public static boolean m28893td(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return false;
        }
        return c7116uM28884mg.f29597gn;
    }

    /* JADX INFO: renamed from: yz */
    public static int m28904yz(C7088k c7088k) {
        C7116u c7116uM28884mg = m28884mg(c7088k);
        if (c7116uM28884mg == null) {
            return 0;
        }
        return c7116uM28884mg.f29611r;
    }
}
