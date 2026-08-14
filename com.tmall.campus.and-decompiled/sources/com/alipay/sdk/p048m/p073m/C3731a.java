package com.alipay.sdk.p048m.p073m;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p079p.C3750b;
import com.alipay.sdk.p048m.p081q.C3760b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p087u.C3773a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3782j;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.alipay.sdk.m.m.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3731a {

    /* JADX INFO: renamed from: A */
    public static final String f5258A = "DynCon";

    /* JADX INFO: renamed from: B */
    public static final int f5259B = 10000;

    /* JADX INFO: renamed from: C */
    public static final String f5260C = "https://h5.m.taobao.com/mlapp/olist.html";

    /* JADX INFO: renamed from: D */
    public static final int f5261D = 10;

    /* JADX INFO: renamed from: E */
    public static final boolean f5262E = true;

    /* JADX INFO: renamed from: F */
    public static final boolean f5263F = false;

    /* JADX INFO: renamed from: G */
    public static final boolean f5264G = true;

    /* JADX INFO: renamed from: H */
    public static final boolean f5265H = true;

    /* JADX INFO: renamed from: I */
    public static final boolean f5266I = false;

    /* JADX INFO: renamed from: J */
    public static final boolean f5267J = false;

    /* JADX INFO: renamed from: K */
    public static final boolean f5268K = false;

    /* JADX INFO: renamed from: L */
    public static final boolean f5269L = false;

    /* JADX INFO: renamed from: M */
    public static final boolean f5270M = true;

    /* JADX INFO: renamed from: N */
    public static final String f5271N = "";

    /* JADX INFO: renamed from: O */
    public static final boolean f5272O = false;

    /* JADX INFO: renamed from: P */
    public static final boolean f5273P = false;

    /* JADX INFO: renamed from: Q */
    public static final int f5274Q = 1000;

    /* JADX INFO: renamed from: R */
    public static final boolean f5275R = true;

    /* JADX INFO: renamed from: S */
    public static final String f5276S = "";

    /* JADX INFO: renamed from: T */
    public static final boolean f5277T = false;

    /* JADX INFO: renamed from: U */
    public static final boolean f5278U = false;

    /* JADX INFO: renamed from: V */
    public static final int f5279V = 1000;

    /* JADX INFO: renamed from: W */
    public static final int f5280W = 20000;

    /* JADX INFO: renamed from: X */
    public static final boolean f5281X = false;

    /* JADX INFO: renamed from: Y */
    public static final String f5282Y = "alipay_cashier_dynamic_config";

    /* JADX INFO: renamed from: Z */
    public static final String f5283Z = "timeout";

    /* JADX INFO: renamed from: a0 */
    public static final String f5284a0 = "h5_port_degrade";

    /* JADX INFO: renamed from: b0 */
    public static final String f5285b0 = "st_sdk_config";

    /* JADX INFO: renamed from: c0 */
    public static final String f5286c0 = "tbreturl";

    /* JADX INFO: renamed from: d0 */
    public static final String f5287d0 = "launchAppSwitch";

    /* JADX INFO: renamed from: e0 */
    public static final String f5288e0 = "configQueryInterval";

    /* JADX INFO: renamed from: f0 */
    public static final String f5289f0 = "deg_log_mcgw";

    /* JADX INFO: renamed from: g0 */
    public static final String f5290g0 = "deg_start_srv_first";

    /* JADX INFO: renamed from: h0 */
    public static final String f5291h0 = "prev_jump_dual";

    /* JADX INFO: renamed from: i0 */
    public static final String f5292i0 = "bind_use_imp";

    /* JADX INFO: renamed from: j0 */
    public static final String f5293j0 = "retry_bnd_once";

    /* JADX INFO: renamed from: k0 */
    public static final String f5294k0 = "skip_trans";

    /* JADX INFO: renamed from: l0 */
    public static final String f5295l0 = "start_trans";

    /* JADX INFO: renamed from: m0 */
    public static final String f5296m0 = "up_before_pay";

    /* JADX INFO: renamed from: n0 */
    public static final String f5297n0 = "lck_k";

    /* JADX INFO: renamed from: o0 */
    public static final String f5298o0 = "use_sc_lck_a";

    /* JADX INFO: renamed from: p0 */
    public static final String f5299p0 = "utdid_factor";

    /* JADX INFO: renamed from: q0 */
    public static final String f5300q0 = "cfg_max_time";

    /* JADX INFO: renamed from: r0 */
    public static final String f5301r0 = "get_oa_id";

    /* JADX INFO: renamed from: s0 */
    public static final String f5302s0 = "notifyFailApp";

    /* JADX INFO: renamed from: t0 */
    public static final String f5303t0 = "startactivity_in_ui_thread";

    /* JADX INFO: renamed from: u0 */
    public static final String f5304u0 = "intercept_batch";

    /* JADX INFO: renamed from: v0 */
    public static final String f5305v0 = "bind_with_startActivity";

    /* JADX INFO: renamed from: w0 */
    public static final String f5306w0 = "enableStartActivityFallback";

    /* JADX INFO: renamed from: x0 */
    public static final String f5307x0 = "enableBindExFallback";

    /* JADX INFO: renamed from: y0 */
    public static C3731a f5308y0;

    /* JADX INFO: renamed from: w */
    public JSONObject f5331w;

    /* JADX INFO: renamed from: a */
    public int f5309a = 10000;

    /* JADX INFO: renamed from: b */
    public boolean f5310b = false;

    /* JADX INFO: renamed from: c */
    public String f5311c = f5260C;

    /* JADX INFO: renamed from: d */
    public int f5312d = 10;

    /* JADX INFO: renamed from: e */
    public boolean f5313e = true;

    /* JADX INFO: renamed from: f */
    public boolean f5314f = false;

    /* JADX INFO: renamed from: g */
    public boolean f5315g = false;

    /* JADX INFO: renamed from: h */
    public boolean f5316h = false;

    /* JADX INFO: renamed from: i */
    public boolean f5317i = true;

    /* JADX INFO: renamed from: j */
    public boolean f5318j = true;

    /* JADX INFO: renamed from: k */
    public boolean f5319k = false;

    /* JADX INFO: renamed from: l */
    public boolean f5320l = false;

    /* JADX INFO: renamed from: m */
    public boolean f5321m = false;

    /* JADX INFO: renamed from: n */
    public boolean f5322n = false;

    /* JADX INFO: renamed from: o */
    public boolean f5323o = true;

    /* JADX INFO: renamed from: p */
    public String f5324p = "";

    /* JADX INFO: renamed from: q */
    public String f5325q = "";

    /* JADX INFO: renamed from: r */
    public boolean f5326r = false;

    /* JADX INFO: renamed from: s */
    public boolean f5327s = false;

    /* JADX INFO: renamed from: t */
    public boolean f5328t = false;

    /* JADX INFO: renamed from: u */
    public int f5329u = 1000;

    /* JADX INFO: renamed from: v */
    public boolean f5330v = false;

    /* JADX INFO: renamed from: x */
    public boolean f5332x = true;

    /* JADX INFO: renamed from: y */
    public List<b> f5333y = null;

    /* JADX INFO: renamed from: z */
    public int f5334z = -1;

    /* JADX INFO: renamed from: com.alipay.sdk.m.m.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3770a f5335a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f5336b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f5337c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f5338d;

        public a(C3770a c3770a, Context context, boolean z, int i) {
            this.f5335a = c3770a;
            this.f5336b = context;
            this.f5337c = z;
            this.f5338d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3750b c3750bM2813a = new C3760b().m2813a(this.f5335a, this.f5336b);
                if (c3750bM2813a != null) {
                    C3731a.this.m2679a(this.f5335a, c3750bM2813a.m2796a());
                    C3731a.this.m2678a(C3770a.m2886h());
                    C3718a.m2600a(this.f5335a, C3719b.f5131l, "offcfg|" + this.f5337c + "|" + this.f5338d);
                }
            } catch (Throwable th) {
                C3777e.m2955a(th);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    private JSONObject m2675A() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", m2695i());
        jSONObject.put(f5284a0, m2708v());
        jSONObject.put(f5286c0, m2701o());
        jSONObject.put(f5288e0, m2690d());
        jSONObject.put(f5287d0, b.m2713a(m2696j()));
        jSONObject.put(f5304u0, m2693g());
        jSONObject.put(f5289f0, m2691e());
        jSONObject.put(f5290g0, m2692f());
        jSONObject.put(f5291h0, m2697k());
        jSONObject.put(f5292i0, m2688b());
        jSONObject.put(f5293j0, m2698l());
        jSONObject.put(f5294k0, m2700n());
        jSONObject.put(f5295l0, m2710x());
        jSONObject.put(f5296m0, m2702p());
        jSONObject.put(f5298o0, m2699m());
        jSONObject.put(f5297n0, m2694h());
        jSONObject.put(f5305v0, m2689c());
        jSONObject.put(f5300q0, m2682y());
        jSONObject.put(f5301r0, m2707u());
        jSONObject.put(f5302s0, m2705s());
        jSONObject.put(f5306w0, m2706t());
        jSONObject.put(f5307x0, m2704r());
        jSONObject.put(f5303t0, m2709w());
        jSONObject.put(C3773a.f5558b, m2684a());
        return jSONObject;
    }

    /* JADX INFO: renamed from: y */
    private int m2682y() {
        return this.f5329u;
    }

    /* JADX INFO: renamed from: z */
    public static C3731a m2683z() {
        if (f5308y0 == null) {
            C3731a c3731a = new C3731a();
            f5308y0 = c3731a;
            c3731a.m2703q();
        }
        return f5308y0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m2688b() {
        return this.f5319k;
    }

    /* JADX INFO: renamed from: c */
    public String m2689c() {
        return this.f5325q;
    }

    /* JADX INFO: renamed from: d */
    public int m2690d() {
        return this.f5312d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m2691e() {
        return this.f5316h;
    }

    /* JADX INFO: renamed from: f */
    public boolean m2692f() {
        return this.f5317i;
    }

    /* JADX INFO: renamed from: g */
    public boolean m2693g() {
        return this.f5313e;
    }

    /* JADX INFO: renamed from: h */
    public String m2694h() {
        return this.f5324p;
    }

    /* JADX INFO: renamed from: i */
    public int m2695i() {
        int i = this.f5309a;
        if (i < 1000 || i > 20000) {
            C3777e.m2957b(f5258A, "time(def) = 10000");
            return 10000;
        }
        C3777e.m2957b(f5258A, "time = " + this.f5309a);
        return this.f5309a;
    }

    /* JADX INFO: renamed from: j */
    public List<b> m2696j() {
        return this.f5333y;
    }

    /* JADX INFO: renamed from: k */
    public boolean m2697k() {
        return this.f5318j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2698l() {
        return this.f5320l;
    }

    /* JADX INFO: renamed from: m */
    public boolean m2699m() {
        return this.f5328t;
    }

    /* JADX INFO: renamed from: n */
    public boolean m2700n() {
        return this.f5321m;
    }

    /* JADX INFO: renamed from: o */
    public String m2701o() {
        return this.f5311c;
    }

    /* JADX INFO: renamed from: p */
    public boolean m2702p() {
        return this.f5323o;
    }

    /* JADX INFO: renamed from: q */
    public void m2703q() {
        Context contextM2906b = C3771b.m2902d().m2906b();
        String strM2982a = C3782j.m2982a(C3770a.m2886h(), contextM2906b, f5282Y, null);
        try {
            this.f5334z = Integer.parseInt(C3782j.m2982a(C3770a.m2886h(), contextM2906b, f5299p0, BiddingConst.ADN_ID.OTHER));
        } catch (Exception unused) {
        }
        m2680a(strM2982a);
    }

    /* JADX INFO: renamed from: r */
    public boolean m2704r() {
        return this.f5327s;
    }

    /* JADX INFO: renamed from: s */
    public boolean m2705s() {
        return this.f5330v;
    }

    /* JADX INFO: renamed from: t */
    public boolean m2706t() {
        return this.f5326r;
    }

    /* JADX INFO: renamed from: u */
    public boolean m2707u() {
        return this.f5332x;
    }

    /* JADX INFO: renamed from: v */
    public boolean m2708v() {
        return this.f5310b;
    }

    /* JADX INFO: renamed from: w */
    public boolean m2709w() {
        return this.f5314f;
    }

    /* JADX INFO: renamed from: x */
    public boolean m2710x() {
        return this.f5322n;
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.m.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f5340a;

        /* JADX INFO: renamed from: b */
        public final int f5341b;

        /* JADX INFO: renamed from: c */
        public final String f5342c;

        public b(String str, int i, String str2) {
            this.f5340a = str;
            this.f5341b = i;
            this.f5342c = str2;
        }

        /* JADX INFO: renamed from: a */
        public static b m2711a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString(PushConstants.URI_PACKAGE_NAME));
        }

        public String toString() {
            return String.valueOf(m2714a(this));
        }

        /* JADX INFO: renamed from: a */
        public static List<b> m2712a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                b bVarM2711a = m2711a(jSONArray.optJSONObject(i));
                if (bVarM2711a != null) {
                    arrayList.add(bVarM2711a);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        public static JSONObject m2714a(b bVar) {
            if (bVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", bVar.f5340a).put("v", bVar.f5341b).put(PushConstants.URI_PACKAGE_NAME, bVar.f5342c);
            } catch (JSONException e) {
                C3777e.m2955a(e);
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public static JSONArray m2713a(List<b> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(m2714a(it.next()));
            }
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m2684a() {
        return this.f5331w;
    }

    /* JADX INFO: renamed from: a */
    public void m2686a(boolean z) {
        this.f5315g = z;
    }

    /* JADX INFO: renamed from: a */
    private void m2680a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m2681a(new JSONObject(str));
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2678a(C3770a c3770a) {
        try {
            JSONObject jSONObjectM2675A = m2675A();
            C3782j.m2985b(c3770a, C3771b.m2902d().m2906b(), f5282Y, jSONObjectM2675A.toString());
        } catch (Exception e) {
            C3777e.m2955a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2679a(C3770a c3770a, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(f5285b0);
            C3773a.m2940a(c3770a, jSONObjectOptJSONObject, C3773a.m2938a(c3770a, jSONObject));
            if (jSONObjectOptJSONObject != null) {
                m2681a(jSONObjectOptJSONObject);
            } else {
                C3777e.m2960e(f5258A, "empty config");
            }
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m2681a(JSONObject jSONObject) {
        this.f5309a = jSONObject.optInt("timeout", 10000);
        this.f5310b = jSONObject.optBoolean(f5284a0, false);
        this.f5311c = jSONObject.optString(f5286c0, f5260C).trim();
        this.f5312d = jSONObject.optInt(f5288e0, 10);
        this.f5333y = b.m2712a(jSONObject.optJSONArray(f5287d0));
        this.f5313e = jSONObject.optBoolean(f5304u0, true);
        this.f5316h = jSONObject.optBoolean(f5289f0, false);
        this.f5317i = jSONObject.optBoolean(f5290g0, true);
        this.f5318j = jSONObject.optBoolean(f5291h0, true);
        this.f5319k = jSONObject.optBoolean(f5292i0, false);
        this.f5320l = jSONObject.optBoolean(f5293j0, false);
        this.f5321m = jSONObject.optBoolean(f5294k0, false);
        this.f5322n = jSONObject.optBoolean(f5295l0, false);
        this.f5323o = jSONObject.optBoolean(f5296m0, true);
        this.f5324p = jSONObject.optString(f5297n0, "");
        this.f5328t = jSONObject.optBoolean(f5298o0, false);
        this.f5330v = jSONObject.optBoolean(f5302s0, false);
        this.f5325q = jSONObject.optString(f5305v0, "");
        this.f5329u = jSONObject.optInt(f5300q0, 1000);
        this.f5332x = jSONObject.optBoolean(f5301r0, true);
        this.f5326r = jSONObject.optBoolean(f5306w0, false);
        this.f5327s = jSONObject.optBoolean(f5307x0, false);
        this.f5314f = jSONObject.optBoolean(f5303t0, false);
        this.f5331w = jSONObject.optJSONObject(C3773a.f5558b);
    }

    /* JADX INFO: renamed from: a */
    public void m2685a(C3770a c3770a, Context context, boolean z, int i) {
        C3718a.m2600a(c3770a, C3719b.f5131l, "oncfg|" + z + "|" + i);
        a aVar = new a(c3770a, context, z, i);
        if (z && !C3786n.m3051h()) {
            int iM2682y = m2682y();
            if (C3786n.m3017a(iM2682y, aVar, "AlipayDCPBlok")) {
                return;
            }
            C3718a.m2606b(c3770a, C3719b.f5131l, C3719b.f5134m0, "" + iM2682y);
            return;
        }
        Thread thread = new Thread(aVar);
        thread.setName("AlipayDCP");
        thread.start();
    }

    /* JADX INFO: renamed from: a */
    public boolean m2687a(Context context, int i) {
        if (this.f5334z == -1) {
            this.f5334z = C3786n.m2996a();
            C3782j.m2985b(C3770a.m2886h(), context, f5299p0, String.valueOf(this.f5334z));
        }
        return this.f5334z < i;
    }
}
