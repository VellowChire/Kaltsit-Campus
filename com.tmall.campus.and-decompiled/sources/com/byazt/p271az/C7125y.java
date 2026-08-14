package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.cxp.C7462i;
import com.byazt.p357ew.C7716a;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8066fo;
import com.byazt.p417hp.C8145t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p814zk.C11079i;
import com.byazt.xlh.InterfaceC10749i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7125y {

    /* JADX INFO: renamed from: a */
    public static t f29707a;

    /* JADX INFO: renamed from: dt */
    public static t f29708dt;

    /* JADX INFO: renamed from: i */
    public static t f29709i;

    /* JADX INFO: renamed from: mj */
    public static t f29710mj;

    /* JADX INFO: renamed from: t */
    public static t f29711t;

    /* JADX INFO: renamed from: vf */
    public static t f29712vf;

    /* JADX INFO: renamed from: w */
    public static t f29713w;

    /* JADX INFO: renamed from: y */
    public static final t f29714y = new t(null);

    /* JADX INFO: renamed from: vf */
    public static void m29029vf(InterfaceC10749i interfaceC10749i) {
        try {
            f29712vf = new t(new JSONObject(interfaceC10749i.get("cache_strategy_reward", "")));
        } catch (JSONException unused) {
        }
        try {
            f29707a = new t(new JSONObject(interfaceC10749i.get("cache_strategy_full", "")));
        } catch (JSONException unused2) {
        }
        try {
            f29708dt = new t(new JSONObject(interfaceC10749i.get("cache_strategy_banner", "")));
        } catch (JSONException unused3) {
        }
        try {
            f29709i = new t(new JSONObject(interfaceC10749i.get("cache_strategy_feed", "")));
        } catch (JSONException unused4) {
        }
        try {
            f29713w = new t(new JSONObject(interfaceC10749i.get("cache_strategy_draw", "")));
        } catch (JSONException unused5) {
        }
        try {
            f29710mj = new t(new JSONObject(interfaceC10749i.get("cache_strategy_stream", "")));
        } catch (JSONException unused6) {
        }
        try {
            C8145t.m36775vf();
        } catch (Exception unused7) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29030vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_reward");
                if (jSONObjectOptJSONObject2 != null) {
                    f29712vf = new t(jSONObjectOptJSONObject2);
                    C11079i.m54042a(7);
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_full");
                if (jSONObjectOptJSONObject3 != null) {
                    f29707a = new t(jSONObjectOptJSONObject3);
                    C11079i.m54042a(8);
                }
            } catch (Exception unused2) {
            }
            try {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_banner");
                if (jSONObjectOptJSONObject4 != null) {
                    f29708dt = new t(jSONObjectOptJSONObject4);
                    C11079i.m54042a(1);
                }
            } catch (Exception unused3) {
            }
            try {
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_feed");
                if (jSONObjectOptJSONObject5 != null) {
                    f29709i = new t(jSONObjectOptJSONObject5);
                    C11079i.m54042a(5);
                }
            } catch (Exception unused4) {
            }
            try {
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_draw");
                if (jSONObjectOptJSONObject6 != null) {
                    f29713w = new t(jSONObjectOptJSONObject6);
                    C11079i.m54042a(9);
                }
            } catch (Exception unused5) {
            }
            try {
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_splash");
                if (jSONObjectOptJSONObject7 != null) {
                    f29711t = new t(jSONObjectOptJSONObject7);
                    C11079i.m54042a(3);
                }
            } catch (Exception unused6) {
            }
            try {
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("cache_strategy_stream");
                if (jSONObjectOptJSONObject8 != null) {
                    f29710mj = new t(jSONObjectOptJSONObject8);
                    C11079i.m54042a(6);
                }
            } catch (Exception unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m29022a(InterfaceC10749i interfaceC10749i) {
        t tVar = f29712vf;
        if (tVar != null) {
            interfaceC10749i.put("cache_strategy_reward", tVar.m29091vf());
        }
        t tVar2 = f29707a;
        if (tVar2 != null) {
            interfaceC10749i.put("cache_strategy_full", tVar2.m29091vf());
        }
        t tVar3 = f29708dt;
        if (tVar3 != null) {
            interfaceC10749i.put("cache_strategy_banner", tVar3.m29091vf());
        }
        t tVar4 = f29709i;
        if (tVar4 != null) {
            interfaceC10749i.put("cache_strategy_feed", tVar4.m29091vf());
        }
        t tVar5 = f29713w;
        if (tVar5 != null) {
            interfaceC10749i.put("cache_strategy_draw", tVar5.m29091vf());
        }
        t tVar6 = f29710mj;
        if (tVar6 != null) {
            interfaceC10749i.put("cache_strategy_stream", tVar6.m29091vf());
        }
        if (f29711t != null) {
            C7462i.a aVar = new C7462i.a();
            aVar.m31783dt(f29711t.m29091vf());
            aVar.m31794vf();
        }
    }

    /* JADX INFO: renamed from: a */
    private static t m29021a() {
        t tVar = f29712vf;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: t */
    private static t m29026t() {
        t tVar = f29707a;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: dt */
    private static t m29023dt() {
        t tVar = f29708dt;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: i */
    private static t m29024i() {
        t tVar = f29709i;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: w */
    private static t m29031w() {
        t tVar = f29713w;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: mj */
    private static t m29025mj() {
        t tVar = f29710mj;
        return tVar == null ? new t(new JSONObject()) : tVar;
    }

    /* JADX INFO: renamed from: vf */
    public static t m29027vf() {
        if (f29711t == null) {
            String strM31768lg = C7462i.m31753vf().m31768lg();
            try {
                if (TextUtils.isEmpty(strM31768lg)) {
                    t tVar = new t(new JSONObject());
                    f29711t = tVar;
                    tVar.f29755dt = 0;
                } else {
                    f29711t = new t(new JSONObject(strM31768lg));
                }
            } catch (JSONException unused) {
            }
        }
        return f29711t;
    }

    /* JADX INFO: renamed from: vf */
    public static t m29028vf(int i2) {
        switch (i2) {
            case 1:
                return m29023dt();
            case 2:
            default:
                return f29714y;
            case 3:
            case 4:
                return m29027vf();
            case 5:
                return m29024i();
            case 6:
                return m29025mj();
            case 7:
                return m29021a();
            case 8:
                return m29026t();
            case 9:
                return m29031w();
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.y$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2111})
    public static class t {

        /* JADX INFO: renamed from: a */
        public int f29753a;

        /* JADX INFO: renamed from: cz */
        public i f29754cz;

        /* JADX INFO: renamed from: dt */
        public int f29755dt;

        /* JADX INFO: renamed from: fo */
        public vf f29756fo;

        /* JADX INFO: renamed from: g */
        public dt f29757g;

        /* JADX INFO: renamed from: h */
        public int f29758h;

        /* JADX INFO: renamed from: i */
        public int f29759i;

        /* JADX INFO: renamed from: ju */
        public int f29760ju;

        /* JADX INFO: renamed from: l */
        public int f29761l;

        /* JADX INFO: renamed from: lg */
        public boolean f29762lg;

        /* JADX INFO: renamed from: mj */
        public int f29763mj;

        /* JADX INFO: renamed from: qa */
        public double f29764qa;

        /* JADX INFO: renamed from: t */
        public int f29765t;

        /* JADX INFO: renamed from: vf */
        public int f29766vf;

        /* JADX INFO: renamed from: w */
        public boolean f29767w;

        /* JADX INFO: renamed from: y */
        public int f29768y;

        /* JADX INFO: renamed from: z */
        public int f29769z;

        public t(JSONObject jSONObject) {
            this.f29766vf = 1;
            this.f29753a = 1;
            this.f29765t = -1;
            this.f29755dt = 0;
            this.f29759i = 10000;
            this.f29767w = false;
            this.f29763mj = -1;
            this.f29768y = 0;
            this.f29769z = 1;
            this.f29761l = 0;
            this.f29760ju = 0;
            this.f29758h = 0;
            this.f29762lg = true;
            this.f29764qa = 0.0d;
            if (jSONObject != null) {
                this.f29766vf = jSONObject.optInt("get_type", 1);
                this.f29753a = jSONObject.optInt("max_count", 1);
                this.f29765t = jSONObject.optInt("strategy_type", -1);
                this.f29755dt = jSONObject.optInt("store_type", 0);
                this.f29759i = jSONObject.optInt("online_timeout", 10000);
                this.f29767w = jSONObject.optBoolean("enable", false);
                this.f29763mj = jSONObject.optInt("load_type", -1);
                this.f29768y = jSONObject.optInt("trans_cache", 0);
                this.f29769z = jSONObject.optInt("ad_count_max", 1);
                this.f29761l = jSONObject.optInt("libra_group", 0);
                this.f29760ju = jSONObject.optInt("record_interval_minute", 0);
                this.f29758h = jSONObject.optInt("record_cache_minute", 0);
                this.f29757g = new dt(jSONObject.optJSONObject("score_config"));
                this.f29756fo = new vf(jSONObject.optJSONObject("control_el"));
                this.f29762lg = jSONObject.optBoolean("is_filter_version", true);
                this.f29764qa = jSONObject.optDouble("cache_available_percent", 0.0d);
                this.f29754cz = new i(jSONObject.optJSONObject("tmax_config"));
                return;
            }
            this.f29754cz = new i(null);
        }

        /* JADX INFO: renamed from: vf */
        public String m29091vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("get_type", this.f29766vf);
                jSONObject.put("max_count", this.f29753a);
                jSONObject.put("strategy_type", this.f29765t);
                jSONObject.put("store_type", this.f29755dt);
                jSONObject.put("online_timeout", this.f29759i);
                jSONObject.put("enable", this.f29767w);
                jSONObject.put("is_filter_version", this.f29762lg);
                jSONObject.put("load_type", this.f29763mj);
                jSONObject.put("trans_cache", this.f29768y);
                jSONObject.put("score_config", this.f29757g.m29052vf());
                jSONObject.put("control_el", this.f29756fo.m29098vf());
                jSONObject.put("ad_count_max", this.f29769z);
                jSONObject.put("libra_group", this.f29761l);
                jSONObject.put("record_interval_minute", this.f29760ju);
                jSONObject.put("record_cache_minute", this.f29758h);
                jSONObject.put("cache_available_percent", this.f29764qa);
                i iVar = this.f29754cz;
                jSONObject.put("tmax_config", iVar == null ? null : iVar.m29073vf());
            } catch (Exception unused) {
            }
            return jSONObject.toString();
        }

        /* JADX INFO: renamed from: a */
        public int m29078a() {
            return this.f29766vf;
        }

        /* JADX INFO: renamed from: t */
        public int m29090t() {
            if (this.f29753a <= 0) {
                this.f29753a = 1;
            }
            return this.f29753a;
        }

        /* JADX INFO: renamed from: dt */
        public int m29080dt() {
            return this.f29765t;
        }

        /* JADX INFO: renamed from: i */
        public int m29084i() {
            return this.f29755dt;
        }

        /* JADX INFO: renamed from: w */
        public int m29093w() {
            return this.f29759i;
        }

        /* JADX INFO: renamed from: mj */
        public boolean m29088mj() {
            return this.f29767w;
        }

        /* JADX INFO: renamed from: y */
        public boolean m29094y() {
            return this.f29762lg;
        }

        /* JADX INFO: renamed from: g */
        public int m29082g() {
            return this.f29763mj;
        }

        /* JADX INFO: renamed from: fo */
        public int m29081fo() {
            return this.f29768y;
        }

        /* JADX INFO: renamed from: z */
        public dt m29095z() {
            return this.f29757g;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m29092vf(String str, a aVar) {
            if (this.f29756fo == null) {
                return false;
            }
            System.currentTimeMillis();
            boolean zM29099vf = this.f29756fo.m29099vf(str, aVar);
            System.currentTimeMillis();
            return zM29099vf;
        }

        /* JADX INFO: renamed from: l */
        public int m29086l() {
            return Math.max(this.f29769z, 1);
        }

        /* JADX INFO: renamed from: ju */
        public int m29085ju() {
            return this.f29761l;
        }

        /* JADX INFO: renamed from: h */
        public int m29083h() {
            return this.f29760ju;
        }

        /* JADX INFO: renamed from: lg */
        public int m29087lg() {
            return this.f29758h;
        }

        /* JADX INFO: renamed from: qa */
        public double m29089qa() {
            double d = this.f29764qa;
            if (d >= 0.0d && d <= 1.0d) {
                return d;
            }
            return 0.0d;
        }

        /* JADX INFO: renamed from: cz */
        public i m29079cz() {
            return this.f29754cz;
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.y$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2227})
    public static class i {

        /* JADX INFO: renamed from: a */
        public long f29731a;

        /* JADX INFO: renamed from: c */
        public float f29732c;

        /* JADX INFO: renamed from: cp */
        public float f29733cp;

        /* JADX INFO: renamed from: cz */
        public float f29734cz;

        /* JADX INFO: renamed from: dt */
        public int f29735dt;

        /* JADX INFO: renamed from: fo */
        public float f29736fo;

        /* JADX INFO: renamed from: g */
        public float f29737g;

        /* JADX INFO: renamed from: h */
        public float f29738h;

        /* JADX INFO: renamed from: i */
        public int f29739i;

        /* JADX INFO: renamed from: jq */
        public float f29740jq;

        /* JADX INFO: renamed from: ju */
        public float f29741ju;

        /* JADX INFO: renamed from: l */
        public float f29742l;

        /* JADX INFO: renamed from: lg */
        public float f29743lg;

        /* JADX INFO: renamed from: mj */
        public int f29744mj;

        /* JADX INFO: renamed from: ot */
        public float f29745ot;

        /* JADX INFO: renamed from: qa */
        public float f29746qa;

        /* JADX INFO: renamed from: t */
        public long f29747t;

        /* JADX INFO: renamed from: tn */
        public float f29748tn;

        /* JADX INFO: renamed from: vf */
        public boolean f29749vf;

        /* JADX INFO: renamed from: w */
        public int f29750w;

        /* JADX INFO: renamed from: y */
        public float f29751y;

        /* JADX INFO: renamed from: z */
        public float f29752z;

        public i(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f29749vf = jSONObject.optBoolean("tmax_enable", false);
                this.f29731a = jSONObject.optLong("tmax_max_limit", 0L);
                this.f29747t = jSONObject.optLong("tmax_min_limit", 0L);
                this.f29735dt = jSONObject.optInt("tmax_calc_type", 0);
                this.f29739i = jSONObject.optInt("tmax_calc_min_count_limit", 30);
                this.f29750w = jSONObject.optInt("tmax_calc_max_count_limit", 500);
                this.f29744mj = jSONObject.optInt("tmax_cache_expire", 600);
                this.f29751y = (float) jSONObject.optDouble("tmax_calc_percent_low", 0.5d);
                this.f29737g = (float) jSONObject.optDouble("tmax_calc_percent_medium", 0.8999999761581421d);
                this.f29736fo = (float) jSONObject.optDouble("tmax_calc_percent_high", 0.949999988079071d);
                this.f29752z = (float) jSONObject.optDouble("tmax_calc_boundary_pct", 0.9800000190734863d);
                this.f29742l = (float) jSONObject.optDouble("tmax_calc_shown_pct_low", 0.8999999761581421d);
                this.f29741ju = (float) jSONObject.optDouble("tmax_calc_shown_pct_medium", 0.949999988079071d);
                this.f29738h = (float) jSONObject.optDouble("tmax_calc_shown_pct_high", 0.9900000095367432d);
                this.f29743lg = (float) jSONObject.optDouble("tmax_calc_hard_cap_pct", 0.9950000047683716d);
                this.f29746qa = (float) jSONObject.optDouble("tmax_deviation_ratio", 0.30000001192092896d);
                this.f29734cz = (float) jSONObject.optDouble("tmax_marginal_load_rate", 0.05000000074505806d);
                this.f29740jq = (float) jSONObject.optDouble("tmax_utilization_rate", 0.30000001192092896d);
                this.f29748tn = (float) jSONObject.optDouble("tmax_too_small_load_success_rate_low", 0.8999999761581421d);
                this.f29732c = (float) jSONObject.optDouble("tmax_too_small_load_success_rate_high", 0.949999988079071d);
                this.f29745ot = (float) jSONObject.optDouble("tmax_too_small_marginal_load_rate", 0.15000000596046448d);
                this.f29733cp = (float) jSONObject.optDouble("tmax_too_small_deviation_ratio", -0.10000000149011612d);
            } else {
                this.f29749vf = false;
                this.f29731a = 0L;
                this.f29747t = 0L;
                this.f29735dt = 0;
                this.f29739i = 30;
                this.f29750w = 500;
                this.f29744mj = 600;
                this.f29751y = 0.5f;
                this.f29737g = 0.9f;
                this.f29736fo = 0.95f;
                this.f29752z = 0.98f;
                this.f29742l = 0.9f;
                this.f29741ju = 0.95f;
                this.f29738h = 0.99f;
                this.f29743lg = 0.995f;
                this.f29746qa = 0.3f;
                this.f29734cz = 0.05f;
                this.f29740jq = 0.3f;
                this.f29748tn = 0.9f;
                this.f29732c = 0.95f;
                this.f29745ot = 0.15f;
                this.f29733cp = -0.1f;
            }
            if (this.f29731a < 0) {
                this.f29731a = 0L;
            }
            if (this.f29747t < 0) {
                this.f29747t = 0L;
            }
            int i = this.f29735dt;
            if (i == 0 || i == 1) {
                return;
            }
            this.f29735dt = 0;
        }

        /* JADX INFO: renamed from: vf */
        public JSONObject m29073vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tmax_enable", this.f29749vf);
                jSONObject.put("tmax_max_limit", this.f29731a);
                jSONObject.put("tmax_min_limit", this.f29747t);
                jSONObject.put("tmax_calc_type", this.f29735dt);
                jSONObject.put("tmax_calc_min_count_limit", this.f29739i);
                jSONObject.put("tmax_calc_max_count_limit", this.f29750w);
                jSONObject.put("tmax_cache_expire", this.f29744mj);
                jSONObject.put("tmax_calc_percent_low", this.f29751y);
                jSONObject.put("tmax_calc_percent_medium", this.f29737g);
                jSONObject.put("tmax_calc_percent_high", this.f29736fo);
                jSONObject.put("tmax_calc_boundary_pct", this.f29752z);
                jSONObject.put("tmax_calc_shown_pct_low", this.f29742l);
                jSONObject.put("tmax_calc_shown_pct_medium", this.f29741ju);
                jSONObject.put("tmax_calc_shown_pct_high", this.f29738h);
                jSONObject.put("tmax_calc_hard_cap_pct", this.f29743lg);
                jSONObject.put("tmax_deviation_ratio", this.f29746qa);
                jSONObject.put("tmax_marginal_load_rate", this.f29734cz);
                jSONObject.put("tmax_utilization_rate", this.f29740jq);
                jSONObject.put("tmax_too_small_load_success_rate_low", this.f29748tn);
                jSONObject.put("tmax_too_small_load_success_rate_high", this.f29732c);
                jSONObject.put("tmax_too_small_marginal_load_rate", this.f29745ot);
                jSONObject.put("tmax_too_small_deviation_ratio", this.f29733cp);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public boolean m29054a() {
            return this.f29749vf;
        }

        /* JADX INFO: renamed from: t */
        public long m29071t() {
            return this.f29731a;
        }

        /* JADX INFO: renamed from: dt */
        public long m29058dt() {
            return this.f29747t;
        }

        /* JADX INFO: renamed from: i */
        public int m29062i() {
            return this.f29735dt;
        }

        /* JADX INFO: renamed from: w */
        public int m29074w() {
            return this.f29739i;
        }

        /* JADX INFO: renamed from: mj */
        public int m29067mj() {
            int i = this.f29750w;
            if (i <= 0) {
                return 500;
            }
            return i;
        }

        /* JADX INFO: renamed from: y */
        public int m29075y() {
            return this.f29744mj;
        }

        /* JADX INFO: renamed from: g */
        public float m29060g() {
            return this.f29751y;
        }

        /* JADX INFO: renamed from: fo */
        public float m29059fo() {
            return this.f29737g;
        }

        /* JADX INFO: renamed from: z */
        public float m29076z() {
            return this.f29736fo;
        }

        /* JADX INFO: renamed from: l */
        public float m29065l() {
            return this.f29752z;
        }

        /* JADX INFO: renamed from: ju */
        public float m29064ju() {
            return this.f29742l;
        }

        /* JADX INFO: renamed from: h */
        public float m29061h() {
            return this.f29741ju;
        }

        /* JADX INFO: renamed from: lg */
        public float m29066lg() {
            return this.f29738h;
        }

        /* JADX INFO: renamed from: qa */
        public float m29070qa() {
            return this.f29743lg;
        }

        /* JADX INFO: renamed from: cz */
        public float m29057cz() {
            return this.f29746qa;
        }

        /* JADX INFO: renamed from: jq */
        public float m29063jq() {
            return this.f29734cz;
        }

        /* JADX INFO: renamed from: tn */
        public float m29072tn() {
            return this.f29740jq;
        }

        /* JADX INFO: renamed from: c */
        public float m29055c() {
            return this.f29748tn;
        }

        /* JADX INFO: renamed from: ot */
        public float m29068ot() {
            return this.f29732c;
        }

        /* JADX INFO: renamed from: cp */
        public float m29056cp() {
            return this.f29745ot;
        }

        /* JADX INFO: renamed from: p */
        public float m29069p() {
            return this.f29733cp;
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.y$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 1070})
    public static class dt {

        /* JADX INFO: renamed from: a */
        public int f29725a;

        /* JADX INFO: renamed from: dt */
        public int f29726dt;

        /* JADX INFO: renamed from: i */
        public int f29727i;

        /* JADX INFO: renamed from: t */
        public int f29728t;

        /* JADX INFO: renamed from: vf */
        public int f29729vf;

        /* JADX INFO: renamed from: w */
        public LinkedHashMap<Integer, Integer> f29730w;

        public dt(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f29729vf = jSONObject.optInt("device_score_threshold", 0);
                this.f29725a = jSONObject.optInt("net_type_threshold", 0);
                this.f29728t = jSONObject.optInt("base_score", 60);
                this.f29726dt = jSONObject.optInt("score_threshold", 60);
                this.f29727i = jSONObject.optInt("backup_score_threshold", 0);
                LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<>();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("last_cache_score");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                        int iOptInt = jSONArrayOptJSONArray2.optInt(0);
                        int iOptInt2 = jSONArrayOptJSONArray2.optInt(1);
                        if (iOptInt > 0) {
                            linkedHashMap.put(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                        }
                    }
                }
                this.f29730w = linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: vf */
        public JSONObject m29052vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("device_score_threshold", this.f29729vf);
                jSONObject.put("net_type_threshold", this.f29725a);
                jSONObject.put("base_score", this.f29728t);
                jSONObject.put("score_threshold", this.f29726dt);
                jSONObject.put("backup_score_threshold", this.f29727i);
                JSONArray jSONArray = new JSONArray();
                LinkedHashMap<Integer, Integer> linkedHashMap = this.f29730w;
                if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                    for (Integer num : this.f29730w.keySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(num);
                        jSONArray2.put(this.f29730w.get(num));
                        jSONArray.put(jSONArray2);
                    }
                }
                jSONObject.put("last_cache_score", jSONArray);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public int m29047a() {
            return this.f29729vf;
        }

        /* JADX INFO: renamed from: t */
        public int m29051t() {
            return this.f29725a;
        }

        /* JADX INFO: renamed from: dt */
        public int m29048dt() {
            return this.f29726dt;
        }

        /* JADX INFO: renamed from: i */
        public int m29049i() {
            return this.f29727i;
        }

        /* JADX INFO: renamed from: w */
        public LinkedHashMap<Integer, Integer> m29053w() {
            return this.f29730w;
        }

        /* JADX INFO: renamed from: mj */
        public int m29050mj() {
            return this.f29728t;
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f29770a;

        /* JADX INFO: renamed from: dt */
        public String f29771dt;

        /* JADX INFO: renamed from: fo */
        public String f29772fo;

        /* JADX INFO: renamed from: g */
        public String f29773g;

        /* JADX INFO: renamed from: i */
        public String f29774i;

        /* JADX INFO: renamed from: mj */
        public String f29775mj;

        /* JADX INFO: renamed from: t */
        public String f29776t;

        /* JADX INFO: renamed from: vf */
        public JSONObject f29777vf;

        /* JADX INFO: renamed from: w */
        public String f29778w;

        /* JADX INFO: renamed from: y */
        public String f29779y;

        public vf(JSONObject jSONObject) {
            this.f29777vf = jSONObject;
            if (jSONObject != null) {
                this.f29770a = jSONObject.optString("mix_ad");
                this.f29776t = jSONObject.optString("disable_trans_cache");
                this.f29771dt = jSONObject.optString("delete_on_load");
                this.f29774i = jSONObject.optString("load_only_online");
                this.f29778w = jSONObject.optString("forbid_save_cache");
                this.f29773g = jSONObject.optString("forbid_read_cache");
                this.f29775mj = jSONObject.optString("forbid_realtime_use_cache");
                this.f29779y = jSONObject.optString("forbid_realtime");
                this.f29772fo = jSONObject.optString("forbid_preload");
            }
        }

        /* JADX INFO: renamed from: vf */
        public JSONObject m29098vf() {
            return this.f29777vf;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean m29096a(String str, a aVar) {
            String str2;
            str.hashCode();
            boolean z = true;
            byte b = -1;
            switch (str.hashCode()) {
                case -1085434702:
                    if (str.equals("delete_on_load")) {
                        b = 0;
                    }
                    break;
                case -1073750810:
                    if (str.equals("mix_ad")) {
                        b = 1;
                    }
                    break;
                case -883700652:
                    if (str.equals("disable_trans_cache")) {
                        b = 2;
                    }
                    break;
                case -707542069:
                    if (str.equals("forbid_save_cache")) {
                        b = 3;
                    }
                    break;
                case -91260031:
                    if (str.equals("forbid_realtime_use_cache")) {
                        b = 4;
                    }
                    break;
                case 899503542:
                    if (str.equals("forbid_realtime")) {
                        b = 5;
                    }
                    break;
                case 1290851437:
                    if (str.equals("load_only_online")) {
                        b = 6;
                    }
                    break;
                case 1816465502:
                    if (str.equals("forbid_preload")) {
                        b = 7;
                    }
                    break;
                case 2017273124:
                    if (str.equals("forbid_read_cache")) {
                        b = 8;
                    }
                    break;
            }
            String strM33684vf = null;
            switch (b) {
                case 0:
                    str2 = this.f29771dt;
                    break;
                case 1:
                    str2 = !TextUtils.isEmpty(this.f29770a) ? this.f29770a : "${(meta.group_info.group_id != null) || (meta.insert_ad_control == 1) || (meta.refresh_ad_control == 1) || (meta.force_refresh_ad_control == 1) || (meta.refresh_control == 1) || (meta.web_refresh_control == 1)}";
                    break;
                case 2:
                    str2 = this.f29776t;
                    break;
                case 3:
                    str2 = this.f29778w;
                    break;
                case 4:
                    str2 = this.f29775mj;
                    break;
                case 5:
                    str2 = this.f29779y;
                    break;
                case 6:
                    str2 = this.f29774i;
                    break;
                case 7:
                    str2 = this.f29772fo;
                    break;
                case 8:
                    str2 = this.f29773g;
                    break;
                default:
                    str2 = null;
                    break;
            }
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            if (str2 != null) {
                try {
                    if (!str2.contains("meta.")) {
                        z = false;
                    }
                    JSONObject jSONObjectM29097vf = m29097vf(aVar, z);
                    strM33684vf = C7716a.m33684vf(str2, jSONObjectM29097vf);
                    C8826qa.m41125dt("cache_tag", "EL数据源 " + str + " 表达式：" + str2 + " 结果：" + strM33684vf + " 数据源：" + jSONObjectM29097vf);
                } catch (Exception unused) {
                    C8826qa.m41125dt("cache_tag", "EL数据源 " + str + "执行异常");
                }
            }
            return TextUtils.equals(strM33684vf, "true");
        }

        /* JADX INFO: renamed from: vf */
        private JSONObject m29097vf(a aVar, boolean z) {
            Object obj;
            int iM29034t;
            int i;
            int i2;
            C7762a c7762a = null;
            if (aVar != null) {
                C7762a c7762aM29035vf = aVar.m29035vf();
                Object objM29032a = z ? aVar.m29032a() : null;
                iM29034t = aVar.m29034t();
                obj = objM29032a;
                c7762a = c7762aM29035vf;
            } else {
                obj = null;
                iM29034t = 0;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("os", "android");
                String str = C9414td.f41932i;
                String strM34116s = "";
                if (TextUtils.isEmpty(str)) {
                    i = 0;
                } else {
                    try {
                        i = Integer.parseInt(str.replaceAll("\\.", ""));
                    } catch (Throwable unused) {
                        i = 0;
                    }
                }
                if (TextUtils.isEmpty("7.6.1.1")) {
                    i2 = 0;
                } else {
                    try {
                        i2 = Integer.parseInt("7.6.1.1".replaceAll("\\.", ""));
                    } catch (Throwable unused2) {
                        i2 = 0;
                    }
                }
                jSONObject2.put(PluginConstants.KEY_SDK_VERSION, i);
                jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, i2);
                jSONObject.put("device", jSONObject2);
                if (c7762a != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("adType", c7762a.mo28807c());
                    jSONObject3.put("adCount", c7762a.mo28818l());
                    jSONObject3.put("userData", C8066fo.m36150vf(c7762a.mo28808cp()));
                    jSONObject.put("adSlot", jSONObject3);
                }
                if (obj != null) {
                    jSONObject.put(AtomString.ATOM_meta, obj);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("last_net_code", iM29034t);
                jSONObject4.put("has_cache", aVar != null && aVar.m29033dt());
                int iMo28807c = c7762a != null ? c7762a.mo28807c() : 0;
                if (c7762a != null) {
                    strM34116s = c7762a.m34116s();
                }
                JSONObject jSONObjectM36774vf = C8145t.m36774vf(iMo28807c, strM34116s);
                if (jSONObjectM36774vf != null) {
                    jSONObject4.put("ca_interval_info", jSONObjectM36774vf);
                }
                jSONObject.put("state", jSONObject4);
                return jSONObject;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        /* JADX INFO: renamed from: vf */
        public boolean m29099vf(String str, a aVar) {
            return m29096a(str, aVar);
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.y$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2109})
    public static class a {

        /* JADX INFO: renamed from: a */
        public JSONObject f29715a;

        /* JADX INFO: renamed from: dt */
        public int f29716dt;

        /* JADX INFO: renamed from: i */
        public boolean f29717i;

        /* JADX INFO: renamed from: t */
        public C7088k f29718t;

        /* JADX INFO: renamed from: vf */
        public C7762a f29719vf;

        private a(vf vfVar) {
            this.f29719vf = vfVar.f29724vf;
            this.f29718t = vfVar.f29723t;
            this.f29715a = vfVar.f29720a;
            this.f29716dt = vfVar.f29721dt;
            this.f29717i = vfVar.f29722i;
        }

        /* JADX INFO: renamed from: vf */
        public C7762a m29035vf() {
            return this.f29719vf;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m29032a() {
            JSONObject jSONObject = this.f29715a;
            if (jSONObject != null) {
                return jSONObject;
            }
            C7088k c7088k = this.f29718t;
            if (c7088k != null) {
                return c7088k.m28288ll();
            }
            return null;
        }

        /* JADX INFO: renamed from: t */
        public int m29034t() {
            return this.f29716dt;
        }

        /* JADX INFO: renamed from: dt */
        public boolean m29033dt() {
            return this.f29717i;
        }

        /* JADX INFO: renamed from: com.byazt.az.y$a$vf */
        @InterfaceC10114vf(m49241vf = {0, 1, 315, 2391})
        public static class vf {

            /* JADX INFO: renamed from: a */
            public JSONObject f29720a;

            /* JADX INFO: renamed from: dt */
            public int f29721dt;

            /* JADX INFO: renamed from: i */
            public boolean f29722i;

            /* JADX INFO: renamed from: t */
            public C7088k f29723t;

            /* JADX INFO: renamed from: vf */
            public C7762a f29724vf;

            /* JADX INFO: renamed from: vf */
            public vf m29043vf(C7762a c7762a) {
                this.f29724vf = c7762a;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public vf m29044vf(JSONObject jSONObject) {
                this.f29720a = jSONObject;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public vf m29042vf(C7088k c7088k) {
                this.f29723t = c7088k;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public vf m29041vf(int i) {
                this.f29721dt = i;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public vf m29045vf(boolean z) {
                this.f29722i = z;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public a m29046vf() {
                return new a(this);
            }
        }
    }
}
