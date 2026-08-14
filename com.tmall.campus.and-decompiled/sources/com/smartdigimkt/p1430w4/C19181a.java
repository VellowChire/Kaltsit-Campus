package com.smartdigimkt.p1430w4;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5273l;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.smartdigimkt.p1344i4.C18084b;
import com.smartdigimkt.p1349j3.C18107a;
import com.smartdigimkt.p1349j3.C18108b;
import com.smartdigimkt.p1424v4.C19117j;
import com.smartdigimkt.p1424v4.C19118k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.w4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19181a extends AbstractC19182b {

    /* JADX INFO: renamed from: A */
    public String f70630A;

    /* JADX INFO: renamed from: B */
    public int f70631B;

    /* JADX INFO: renamed from: C */
    public String f70632C;

    /* JADX INFO: renamed from: D */
    public int f70633D;

    /* JADX INFO: renamed from: E */
    public String f70634E;

    /* JADX INFO: renamed from: F */
    public C18107a f70635F;

    /* JADX INFO: renamed from: G */
    public int f70636G;

    /* JADX INFO: renamed from: H */
    public int f70637H;

    /* JADX INFO: renamed from: I */
    public String f70638I;

    /* JADX INFO: renamed from: J */
    public String f70639J;

    /* JADX INFO: renamed from: K */
    public String f70640K;

    /* JADX INFO: renamed from: L */
    public int f70641L;

    /* JADX INFO: renamed from: M */
    public long f70642M;

    /* JADX INFO: renamed from: N */
    public JSONObject f70643N;

    /* JADX INFO: renamed from: P */
    public boolean f70645P;

    /* JADX INFO: renamed from: Q */
    public String f70646Q;

    /* JADX INFO: renamed from: S */
    public String f70648S;

    /* JADX INFO: renamed from: T */
    public String f70649T;

    /* JADX INFO: renamed from: U */
    public int f70650U;

    /* JADX INFO: renamed from: V */
    public String f70651V;

    /* JADX INFO: renamed from: W */
    public long f70652W;

    /* JADX INFO: renamed from: Z */
    public String f70655Z;

    /* JADX INFO: renamed from: a0 */
    public String f70656a0;

    /* JADX INFO: renamed from: b0 */
    public String f70657b0;

    /* JADX INFO: renamed from: c0 */
    public ArrayList f70658c0;

    /* JADX INFO: renamed from: d0 */
    public ArrayList f70659d0;

    /* JADX INFO: renamed from: e */
    public ArrayList f70660e;

    /* JADX INFO: renamed from: e0 */
    public ArrayList f70661e0;

    /* JADX INFO: renamed from: f */
    public boolean f70662f;

    /* JADX INFO: renamed from: f0 */
    public String f70663f0;

    /* JADX INFO: renamed from: g */
    public long f70664g;

    /* JADX INFO: renamed from: g0 */
    public int f70665g0;

    /* JADX INFO: renamed from: h */
    public long f70666h;

    /* JADX INFO: renamed from: i */
    public int f70668i;

    /* JADX INFO: renamed from: i0 */
    public C18084b f70669i0;

    /* JADX INFO: renamed from: j */
    public int f70670j;

    /* JADX INFO: renamed from: k */
    public int f70671k;

    /* JADX INFO: renamed from: l */
    public String f70672l;

    /* JADX INFO: renamed from: m */
    public int f70673m;

    /* JADX INFO: renamed from: n */
    public long f70674n;

    /* JADX INFO: renamed from: o */
    public String f70675o;

    /* JADX INFO: renamed from: p */
    public int f70676p;

    /* JADX INFO: renamed from: q */
    public long f70677q;

    /* JADX INFO: renamed from: r */
    public long f70678r;

    /* JADX INFO: renamed from: s */
    public long f70679s;

    /* JADX INFO: renamed from: t */
    public String f70680t;

    /* JADX INFO: renamed from: u */
    public Map f70681u;

    /* JADX INFO: renamed from: v */
    public Map f70682v;

    /* JADX INFO: renamed from: w */
    public Map f70683w;

    /* JADX INFO: renamed from: x */
    public Map f70684x;

    /* JADX INFO: renamed from: y */
    public Map f70685y;

    /* JADX INFO: renamed from: z */
    public int f70686z;

    /* JADX INFO: renamed from: O */
    public int f70644O = 2;

    /* JADX INFO: renamed from: R */
    public int f70647R = 2;

    /* JADX INFO: renamed from: X */
    public int f70653X = 1;

    /* JADX INFO: renamed from: Y */
    public String f70654Y = "";

    /* JADX INFO: renamed from: h0 */
    public int f70667h0 = 2;

    /* JADX INFO: renamed from: a */
    public final void m78117a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    this.f70660e = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.f70660e.add((Integer) jSONArray.get(i));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78119b(int i) {
        this.f70636G = i;
    }

    /* JADX INFO: renamed from: c */
    public final void m78122c(String str) {
        this.f70655Z = str;
        this.f70658c0 = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f70658c0.add(jSONArray.optString(i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78124d(String str) {
        this.f70657b0 = str;
        this.f70661e0 = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f70661e0.add(jSONArray.optString(i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m78127e(String str) {
        this.f70656a0 = str;
        this.f70659d0 = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f70659d0.add(jSONArray.optString(i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m78129f(String str) {
        this.f70680t = str;
    }

    /* JADX INFO: renamed from: g */
    public final void m78130g(int i) {
        this.f70644O = i;
    }

    /* JADX INFO: renamed from: h */
    public final void m78132h(int i) {
        this.f70633D = i;
    }

    /* JADX INFO: renamed from: i */
    public final void m78135i(String str) {
        this.f70640K = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m78136j(String str) {
        this.f70663f0 = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m78137k(String str) {
        this.f70632C = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m78138l(String str) {
        this.f70634E = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m78139m(String str) {
        this.f70646Q = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m78120b(String str) {
        this.f70651V = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m78128f(int i) {
        this.f70653X = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m78131g(String str) {
        this.f70648S = str;
    }

    /* JADX INFO: renamed from: h */
    public final void m78133h(String str) {
        this.f70649T = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m78134i(int i) {
        this.f70631B = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m78115a(C18084b c18084b) {
        this.f70669i0 = c18084b;
    }

    /* JADX INFO: renamed from: c */
    public final void m78121c(int i) {
        this.f70637H = i;
    }

    /* JADX INFO: renamed from: d */
    public final void m78123d(int i) {
        this.f70650U = i;
    }

    /* JADX INFO: renamed from: e */
    public final void m78126e(int i) {
        this.f70647R = i;
    }

    /* JADX INFO: renamed from: c */
    public static C19181a m78112c(JSONObject jSONObject) {
        String str;
        String str2;
        Map map;
        Map map2;
        String str3;
        Map map3;
        if (jSONObject == null) {
            return null;
        }
        C19181a c19181a = new C19181a();
        try {
            c19181a.f70687a = jSONObject;
            c19181a.m78143b(jSONObject);
            c19181a.m78142a(jSONObject);
            if (!jSONObject.isNull("req_ver")) {
                jSONObject.optString("req_ver");
            }
            if (jSONObject.isNull("scet")) {
                str = "tk_no_nt_t";
                str2 = "tk_no_t_ft";
                c19181a.f70664g = C4559i.l.f11439a;
            } else {
                str = "tk_no_nt_t";
                str2 = "tk_no_t_ft";
                c19181a.f70664g = jSONObject.optLong("scet");
            }
            if (jSONObject.isNull("gdpr_sdcs")) {
                c19181a.f70668i = 0;
            } else {
                c19181a.f70668i = jSONObject.optInt("gdpr_sdcs");
            }
            if (jSONObject.isNull("gdpr_so")) {
                c19181a.f70670j = 0;
            } else {
                c19181a.f70670j = jSONObject.optInt("gdpr_so");
            }
            if (!jSONObject.isNull("gdpr_nu")) {
                jSONObject.optString("gdpr_nu");
            }
            if (!jSONObject.isNull("gdpr_a")) {
                jSONObject.optString("gdpr_a");
            }
            if (jSONObject.isNull("gdpr_ia")) {
                c19181a.f70671k = 0;
            } else {
                c19181a.f70671k = jSONObject.optInt("gdpr_ia");
            }
            if (!jSONObject.isNull("pl_n")) {
                jSONObject.optLong("pl_n");
            }
            if (!jSONObject.isNull(C5743bv.f21345a)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C5743bv.f21345a);
                jSONObjectOptJSONObject.toString();
                c19181a.f70672l = jSONObjectOptJSONObject.optString("tk_address");
                c19181a.f70673m = jSONObjectOptJSONObject.optInt("tk_max_amount");
                c19181a.f70674n = jSONObjectOptJSONObject.optLong(C5263b.a.f18287W);
                c19181a.f70675o = jSONObjectOptJSONObject.optString("da_address");
                c19181a.f70676p = jSONObjectOptJSONObject.optInt("da_max_amount");
                c19181a.f70677q = jSONObjectOptJSONObject.optLong(C5263b.a.f18289Y);
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                try {
                    if (!jSONObjectOptJSONObject.isNull("tk_firm")) {
                        JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("tk_firm"));
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            C18108b c18108b = new C18108b();
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(next);
                            jSONObjectOptJSONObject2.optInt("tk_fi_re_sw");
                            jSONObjectOptJSONObject2.optInt("tk_im_sw");
                            jSONObjectOptJSONObject2.optInt("tk_sh_sw");
                            jSONObjectOptJSONObject2.optInt("tk_ck_sw");
                            jSONObjectOptJSONObject2.optString("pg_m_li");
                            concurrentHashMap.put(next, c18108b);
                        }
                    }
                } catch (Exception unused) {
                }
                if (jSONObjectOptJSONObject.isNull(C5263b.a.f18320ac)) {
                    c19181a.f70681u = null;
                } else {
                    try {
                        JSONObject jSONObject3 = new JSONObject(jSONObjectOptJSONObject.optString(C5263b.a.f18320ac));
                        Iterator<String> itKeys2 = jSONObject3.keys();
                        HashMap map4 = new HashMap();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            map4.put(next2, jSONObject3.optString(next2));
                        }
                        c19181a.f70681u = map4;
                    } catch (Throwable unused2) {
                        map = null;
                        c19181a.f70681u = null;
                    }
                }
                map = null;
                if (jSONObjectOptJSONObject.isNull("da_not_keys_ft")) {
                    c19181a.f70683w = map;
                } else {
                    try {
                        JSONObject jSONObject4 = new JSONObject(jSONObjectOptJSONObject.optString("da_not_keys_ft"));
                        Iterator<String> itKeys3 = jSONObject4.keys();
                        HashMap map5 = new HashMap();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            map5.put(next3, jSONObject4.optString(next3));
                        }
                        c19181a.f70683w = map5;
                    } catch (Throwable unused3) {
                        map2 = null;
                        c19181a.f70683w = null;
                        str3 = str2;
                    }
                }
                str3 = str2;
                map2 = null;
                if (jSONObjectOptJSONObject.isNull(str3)) {
                    c19181a.f70682v = map2;
                } else {
                    try {
                        JSONObject jSONObject5 = new JSONObject(jSONObjectOptJSONObject.optString(str3));
                        Iterator<String> itKeys4 = jSONObject5.keys();
                        HashMap map6 = new HashMap();
                        while (itKeys4.hasNext()) {
                            String next4 = itKeys4.next();
                            map6.put(next4, jSONObject5.optString(next4));
                        }
                        c19181a.f70682v = map6;
                    } catch (Throwable unused4) {
                        c19181a.f70682v = null;
                    }
                }
                c19181a.m78137k(jSONObjectOptJSONObject.optString("tcp_domain"));
                c19181a.m78132h(jSONObjectOptJSONObject.optInt("tcp_port"));
                c19181a.m78134i(jSONObjectOptJSONObject.optInt(C4902f.f15116S));
                c19181a.m78138l(jSONObjectOptJSONObject.optString(C4902f.f15118U));
                if (jSONObjectOptJSONObject.isNull(str)) {
                    c19181a.f70638I = null;
                } else {
                    c19181a.f70638I = jSONObjectOptJSONObject.optString(str);
                }
                if (jSONObjectOptJSONObject.isNull("da_no_nt_k")) {
                    c19181a.f70639J = null;
                } else {
                    c19181a.f70639J = jSONObjectOptJSONObject.optString("da_no_nt_k");
                }
                if (jSONObjectOptJSONObject.isNull("tk_rt_sp_ft")) {
                    c19181a.f70684x = null;
                } else {
                    try {
                        JSONObject jSONObject6 = new JSONObject(jSONObjectOptJSONObject.optString("tk_rt_sp_ft"));
                        Iterator<String> itKeys5 = jSONObject6.keys();
                        HashMap map7 = new HashMap();
                        while (itKeys5.hasNext()) {
                            String next5 = itKeys5.next();
                            HashMap map8 = new HashMap();
                            JSONObject jSONObject7 = new JSONObject(jSONObject6.optString(next5));
                            JSONArray jSONArrayOptJSONArray = jSONObject7.optJSONArray("ids");
                            String strOptString = jSONObject7.optString("formats");
                            if (jSONArrayOptJSONArray.length() > 0 && !TextUtils.isEmpty(strOptString)) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    map8.put(jSONArrayOptJSONArray.optString(i), strOptString);
                                }
                            }
                            map7.put(next5, map8);
                        }
                        c19181a.f70684x = map7;
                    } catch (Throwable unused5) {
                        map3 = null;
                        c19181a.f70684x = null;
                    }
                }
                map3 = null;
                if (jSONObjectOptJSONObject.isNull("da_rt_sp_ft")) {
                    c19181a.f70685y = map3;
                } else {
                    try {
                        JSONObject jSONObject8 = new JSONObject(jSONObjectOptJSONObject.optString("da_rt_sp_ft"));
                        Iterator<String> itKeys6 = jSONObject8.keys();
                        HashMap map9 = new HashMap();
                        while (itKeys6.hasNext()) {
                            String next6 = itKeys6.next();
                            HashMap map10 = new HashMap();
                            JSONObject jSONObject9 = new JSONObject(jSONObject8.optString(next6));
                            JSONArray jSONArrayOptJSONArray2 = jSONObject9.optJSONArray("ids");
                            String strOptString2 = jSONObject9.optString("formats");
                            if (jSONArrayOptJSONArray2.length() > 0 && !TextUtils.isEmpty(strOptString2)) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    map10.put(jSONArrayOptJSONArray2.optString(i2), strOptString2);
                                }
                            }
                            map9.put(next6, map10);
                        }
                        c19181a.f70685y = map9;
                    } catch (Throwable unused6) {
                        c19181a.f70685y = null;
                    }
                }
                if (!jSONObjectOptJSONObject.isNull("pl_st_addr")) {
                    c19181a.m78136j(jSONObjectOptJSONObject.optString("pl_st_addr"));
                }
                if (!jSONObjectOptJSONObject.isNull("app_sp_close")) {
                    c19181a.f70665g0 = jSONObjectOptJSONObject.optInt("app_sp_close");
                }
            }
            if (!jSONObject.isNull("app_sp_close")) {
                c19181a.f70665g0 = jSONObject.optInt("app_sp_close");
            }
            if (!jSONObject.isNull("n_psid_tm")) {
                c19181a.f70678r = jSONObject.optLong("n_psid_tm");
            }
            if (!jSONObject.isNull("c_a")) {
                c19181a.f70679s = jSONObject.optLong("c_a");
            }
            if (!jSONObject.isNull("data_level")) {
                c19181a.m78129f(jSONObject.optString("data_level"));
            }
            if (!jSONObject.isNull("psid_hl")) {
                jSONObject.optInt("psid_hl");
            }
            if (!jSONObject.isNull("la_sw")) {
                jSONObject.optInt("la_sw");
            }
            if (jSONObject.isNull("crash_sw")) {
                c19181a.f70686z = 1;
            } else {
                c19181a.f70686z = jSONObject.optInt("crash_sw");
            }
            if (jSONObject.isNull("crash_list")) {
                c19181a.f70630A = "";
            } else {
                c19181a.f70630A = jSONObject.optString("crash_list");
            }
            if (!jSONObject.isNull("sy_id")) {
                jSONObject.optString("sy_id");
            }
            if (jSONObject.isNull("adx")) {
                c19181a.f70635F = null;
            } else {
                C18107a c18107a = new C18107a();
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("adx");
                if (jSONObjectOptJSONObject3 != null) {
                    c18107a.m77196b(jSONObjectOptJSONObject3.optString("req_addr"));
                    c18107a.m77195a(jSONObjectOptJSONObject3.optString("bid_addr"));
                    c18107a.m77197c(jSONObjectOptJSONObject3.optString("tk_addr"));
                    jSONObjectOptJSONObject3.optString("ol_req_addr");
                }
                c19181a.f70635F = c18107a;
            }
            if (!jSONObject.isNull("custom")) {
                try {
                    JSONObject jSONObject10 = new JSONObject(jSONObject.optString("custom"));
                    HashMap map11 = new HashMap();
                    Iterator<String> itKeys7 = jSONObject10.keys();
                    while (itKeys7.hasNext()) {
                        String next7 = itKeys7.next();
                        map11.put(next7, jSONObject10.opt(next7));
                    }
                } catch (Throwable unused7) {
                }
            }
            c19181a.m78119b(jSONObject.optInt("ccpa_sw"));
            c19181a.m78121c(jSONObject.optInt("coppa_sw"));
            jSONObject.optString("s2s_addr");
            if (!jSONObject.isNull("show_delay_url")) {
                jSONObject.optString("show_delay_url");
            }
            if (!jSONObject.isNull("show_delay_text")) {
                jSONObject.optString("show_delay_text");
            }
            if (!jSONObject.isNull("store_wakup")) {
                jSONObject.optString("store_wakup");
            }
            if (!jSONObject.isNull("admob_m_sw")) {
                jSONObject.optInt("admob_m_sw");
            }
            if (!jSONObject.isNull("pil")) {
                c19181a.m78135i(jSONObject.optString("pil"));
            }
            if (!jSONObject.isNull("lrqf_interval_v2")) {
                jSONObject.optString("lrqf_interval_v2");
            }
            if (!jSONObject.isNull("a_c")) {
                c19181a.m78125d(jSONObject.optJSONObject("a_c"));
            }
            jSONObject.optInt("device_perf_sw", 0);
            c19181a.m78122c(jSONObject.optString("at_a_cg", ""));
            c19181a.m78127e(jSONObject.optString("at_a_re", ""));
            c19181a.m78124d(jSONObject.optString("at_a_rc", ""));
            jSONObject.optJSONObject("nw_ext");
            c19181a.m78130g(jSONObject.optInt("sens_sw", 2));
            c19181a.m78118a(jSONObject.optInt("adx_getimgwh_sw", 2) == 1);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("job");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.optString("c_t", "");
                jSONObjectOptJSONObject4.optString("url", "");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("pub_st");
            if (jSONObjectOptJSONObject5 != null) {
                c19181a.f70641L = jSONObjectOptJSONObject5.optInt("pil_fu", 2);
                c19181a.f70642M = jSONObjectOptJSONObject5.optInt("pil_int", 0);
            } else {
                c19181a.f70641L = 2;
                c19181a.f70642M = 0L;
            }
            c19181a.m78139m(jSONObject.optString("wx_app_openid"));
            jSONObject.optInt("admob_init", 1);
            jSONObject.optString("smart_wf_addr");
            jSONObject.optLong("api_hf_req_int", C4598c.f12292a);
            c19181a.m78117a(jSONObject.optJSONArray("bid_i_sw"));
            jSONObject.optInt("adx_lc_sw", 1);
            c19181a.m78113a(jSONObject.optInt("a_i_mode", 2));
            jSONObject.optInt("fd_s_sw", 2);
            c19181a.m78126e(jSONObject.optInt("om_a", 2));
            c19181a.m78133h(jSONObject.optString("om_c", ""));
            c19181a.m78131g(jSONObject.optString("om_js", ""));
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(C5273l.a.f18676aR);
            if (jSONObjectOptJSONObject6 != null) {
                jSONObjectOptJSONObject6.optString(C5263b.a.f18272H);
                jSONObjectOptJSONObject6.optInt("domain_p");
                jSONObjectOptJSONObject6.optString(C5263b.a.f18265A);
                c19181a.m78120b(jSONObjectOptJSONObject6.optString("adx_sdk_dl"));
                jSONObjectOptJSONObject6.optString("domain_http");
            }
            jSONObject.optInt(C5263b.a.f18266B);
            jSONObject.optInt(C5263b.a.f18267C);
            c19181a.m78123d(jSONObject.optInt("wv_c_sw", 2));
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("st");
            C18084b c18084bM77170a = C18084b.m77170a(jSONObjectOptJSONObject7);
            if (jSONObjectOptJSONObject7 != null) {
                c19181a.m78128f(jSONObjectOptJSONObject7.optInt("plugin_attr_sw", 1));
            }
            c19181a.m78115a(c18084bM77170a);
            jSONObject.optInt(C5263b.a.f18269E, 0);
            c19181a.m78114a(jSONObject.optLong(C5263b.a.f18270F, 0L));
            c19181a.m78116a(jSONObject.optString("h5_pre_tp", ""));
            try {
                C19118k c19118kM78069a = C19118k.m78069a(jSONObject);
                if (c19118kM78069a != null) {
                    C19117j.m78063b().m78064a(c19118kM78069a);
                    c19118kM78069a.toString();
                }
            } catch (Throwable unused8) {
            }
            jSONObject.optInt("c_dp_i", 2);
        } catch (Throwable unused9) {
        }
        return c19181a;
    }

    /* JADX INFO: renamed from: a */
    public final void m78116a(String str) {
        this.f70654Y = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m78125d(JSONObject jSONObject) {
        this.f70643N = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m78113a(int i) {
        this.f70667h0 = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m78118a(boolean z) {
        this.f70645P = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m78114a(long j) {
        this.f70652W = j;
    }
}
