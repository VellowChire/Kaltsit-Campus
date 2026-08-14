package com.byazt.p515mb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.p215e.C5273l;
import com.byazt.aka.C7005vf;
import com.byazt.aka.C7006w;
import com.byazt.hpr.C8149vf;
import com.byazt.p264aq.C7035a;
import com.byazt.p380fy.C7917dt;
import com.byazt.p380fy.C7918t;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p457je.C8509dt;
import com.byazt.p457je.C8510i;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p512lz.C8876vf;
import com.byazt.p517md.C8909vf;
import com.byazt.p538nc.C9108a;
import com.byazt.p538nc.C9112h;
import com.byazt.p538nc.C9117t;
import com.byazt.p548no.C9196vf;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9230h;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9246vf;
import com.byazt.p559ob.C9270a;
import com.byazt.p559ob.C9274vf;
import com.byazt.p567om.C9315i;
import com.byazt.p567om.C9318vf;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9710dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9715t;
import com.byazt.p622rc.C9716vf;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.InterfaceC10164i;
import com.byazt.p688tw.InterfaceC10169qa;
import com.byazt.p689tx.InterfaceC10175a;
import com.byazt.vog.C10348a;
import com.byazt.vog.C10349dt;
import com.byazt.vog.C10350t;
import com.byazt.vog.C10351vf;
import com.byazt.xlh.InterfaceC10749i;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 983, 15})
public class C8895t implements InterfaceC8896vf {

    /* JADX INFO: renamed from: b */
    public C7035a f39359b;

    /* JADX INFO: renamed from: bp */
    public int f39360bp;

    /* JADX INFO: renamed from: c */
    public long f39361c;

    /* JADX INFO: renamed from: d */
    public volatile JSONObject f39364d;

    /* JADX INFO: renamed from: dt */
    public long f39368dt;

    /* JADX INFO: renamed from: f */
    public int f39371f;

    /* JADX INFO: renamed from: fo */
    public int f39373fo;

    /* JADX INFO: renamed from: g */
    public String f39374g;

    /* JADX INFO: renamed from: gt */
    public InterfaceC10175a f39376gt;

    /* JADX INFO: renamed from: i */
    public long f39379i;

    /* JADX INFO: renamed from: jr */
    public int f39382jr;

    /* JADX INFO: renamed from: ju */
    public int f39383ju;

    /* JADX INFO: renamed from: k */
    public int f39384k;

    /* JADX INFO: renamed from: kn */
    public boolean f39385kn;

    /* JADX INFO: renamed from: l */
    public String f39386l;

    /* JADX INFO: renamed from: m */
    public String f39389m;

    /* JADX INFO: renamed from: mj */
    public String f39391mj;

    /* JADX INFO: renamed from: n */
    public int f39393n;

    /* JADX INFO: renamed from: oi */
    public C9270a f39395oi;

    /* JADX INFO: renamed from: t */
    public String f39405t;

    /* JADX INFO: renamed from: tn */
    public long f39408tn;

    /* JADX INFO: renamed from: w */
    public String f39411w;

    /* JADX INFO: renamed from: y */
    public String f39416y;

    /* JADX INFO: renamed from: z */
    public String f39420z;

    /* JADX INFO: renamed from: vf */
    public int f39410vf = 259200000;

    /* JADX INFO: renamed from: a */
    public final List<Object> f39356a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: h */
    public String f39377h = null;

    /* JADX INFO: renamed from: lg */
    public String f39387lg = null;

    /* JADX INFO: renamed from: qa */
    public boolean f39401qa = false;

    /* JADX INFO: renamed from: cz */
    public int f39363cz = 0;

    /* JADX INFO: renamed from: jq */
    public String f39381jq = "log-api.pangolin-sdk-toutiao.com/service/2/app_log/";

    /* JADX INFO: renamed from: ot */
    public int f39397ot = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: cp */
    public final List<InterfaceC10169qa> f39362cp = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    public Map<String, Boolean> f39398p = new HashMap();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f39369e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pw */
    public final AtomicBoolean f39400pw = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ww */
    public int f39412ww = 0;

    /* JADX INFO: renamed from: td */
    public Map<String, String> f39407td = new ConcurrentHashMap();

    /* JADX INFO: renamed from: yz */
    public Map<String, List<String>> f39419yz = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mg */
    public double f39390mg = 0.0d;

    /* JADX INFO: renamed from: gn */
    public boolean f39375gn = false;

    /* JADX INFO: renamed from: r */
    public Map<String, C9715t> f39402r = new ConcurrentHashMap();

    /* JADX INFO: renamed from: s */
    public int f39403s = 0;

    /* JADX INFO: renamed from: xj */
    public final Map<String, List<C9715t>> f39414xj = new ConcurrentHashMap();

    /* JADX INFO: renamed from: fj */
    public final Map<String, C9710dt> f39372fj = new ConcurrentHashMap();

    /* JADX INFO: renamed from: po */
    public final Map<String, Integer> f39399po = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ab */
    public final Map<String, Integer> f39357ab = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mp */
    public int f39392mp = 0;

    /* JADX INFO: renamed from: sh */
    public int f39404sh = 0;

    /* JADX INFO: renamed from: yq */
    public int f39418yq = 0;

    /* JADX INFO: renamed from: em */
    public int f39370em = 0;

    /* JADX INFO: renamed from: if */
    public int f39380if = 0;

    /* JADX INFO: renamed from: o */
    public int f39394o = 0;

    /* JADX INFO: renamed from: u */
    public int f39409u = 0;

    /* JADX INFO: renamed from: au */
    public int f39358au = 0;

    /* JADX INFO: renamed from: dd */
    public boolean f39365dd = false;

    /* JADX INFO: renamed from: xp */
    public boolean f39415xp = false;

    /* JADX INFO: renamed from: tc */
    public boolean f39406tc = false;

    /* JADX INFO: renamed from: dg */
    public boolean f39366dg = false;

    /* JADX INFO: renamed from: ls */
    public long f39388ls = Long.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    public long f39413x = Long.MIN_VALUE;

    /* JADX INFO: renamed from: yf */
    public long f39417yf = Long.MIN_VALUE;

    /* JADX INFO: renamed from: or */
    public int f39396or = 0;

    /* JADX INFO: renamed from: dh */
    public final AtomicInteger f39367dh = new AtomicInteger(0);

    /* JADX INFO: renamed from: hz */
    public int f39378hz = -1;

    /* JADX INFO: renamed from: a */
    public int m41456a() {
        return this.f39409u;
    }

    /* JADX INFO: renamed from: t */
    public boolean m41511t() {
        InterfaceC10749i interfaceC10749iM39682vf;
        if (this.f39378hz == -1 && (interfaceC10749iM39682vf = C8581vf.m39682vf()) != null) {
            String string = interfaceC10749iM39682vf.getString("app_abtest", null);
            if (!TextUtils.isEmpty(string)) {
                this.f39377h = string;
                try {
                    m41452y(new JSONObject(this.f39377h));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return this.f39378hz == 1;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m41473dt() {
        return this.f39365dd;
    }

    /* JADX INFO: renamed from: i */
    public boolean m41484i() {
        return this.f39415xp;
    }

    /* JADX INFO: renamed from: w */
    public boolean m41535w() {
        return this.f39406tc;
    }

    /* JADX INFO: renamed from: vf */
    public void m41528vf(boolean z) {
        this.f39406tc = z;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m41496mj() {
        return this.f39366dg;
    }

    /* JADX INFO: renamed from: y */
    public boolean m41540y() {
        return this.f39396or == 1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m41479g() {
        return this.f39369e.get();
    }

    /* JADX INFO: renamed from: fo */
    public boolean m41478fo() {
        return this.f39358au == 1;
    }

    /* JADX INFO: renamed from: vf */
    public C9709a m41518vf(String str, int i, int i2) {
        return C10349dt.m50545vf().m50554vf(str, i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public long m41517vf(int i, String str) {
        C9709a c9709aM41518vf = m41518vf(str, i, 101);
        return c9709aM41518vf != null ? c9709aM41518vf.m46613k() : C3774b.f5560a;
    }

    /* JADX INFO: renamed from: vf */
    public C9716vf m41519vf(String str) {
        return C10350t.m50560vf().m50569vf(str);
    }

    /* JADX INFO: renamed from: a */
    public C9716vf m41457a(String str) {
        return C10350t.m50560vf().m50569vf(str);
    }

    /* JADX INFO: renamed from: t */
    public boolean m41512t(String str) {
        return C10350t.m50560vf().m50565a(str);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41533vf(String str, String str2, int i) {
        List<C9711fo> listM46663yq;
        C9709a c9709aM50554vf = C10349dt.m50545vf().m50554vf(str, i, 101);
        if (c9709aM50554vf == null || (listM46663yq = c9709aM50554vf.m46663yq()) == null) {
            return false;
        }
        for (C9711fo c9711fo : listM46663yq) {
            if (c9711fo != null && TextUtils.equals(c9711fo.m46698jq(), str2)) {
                return c9711fo.m46685f();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public int m41544z() {
        return C10351vf.m50571vf(this.f39367dh.get());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41532vf(String str, int i) {
        C9709a c9709aM50554vf;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return C10349dt.m50545vf().m50553t() || (c9709aM50554vf = C10349dt.m50545vf().m50554vf(str, i, 101)) == null || c9709aM50554vf.m46577ab() == i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:5|(4:111|7|8|(1:(4:11|(1:13)|14|15)(3:(1:17)|18|19))(1:20))(1:(1:24)(1:25))|26|(1:28)(1:29)|30|(1:33)|34|(1:37)|38|(1:41)|42|(1:44)(1:45)|46|(1:50)|51|(1:53)(1:54)|55|105|56|107|57|(1:59)(1:62)|63|64|65|66|109|67|(2:69|(4:71|72|14|15)(3:73|14|15))(4:74|(1:76)|77|78)) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x029b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x029c, code lost:
    
        r2 = r30;
        r1 = r26;
        r3 = null;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x030d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x030e, code lost:
    
        r3 = null;
        r4 = false;
        r1 = r26;
        r2 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0315, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0316, code lost:
    
        r4 = r10;
        r2 = r30;
        r1 = r26;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0323, code lost:
    
        if (com.byazt.p380fy.C7918t.m35100t() != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0326, code lost:
    
        if (r28 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0328, code lost:
    
        com.byazt.aka.C7005vf.m26935vf().m26940t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x032f, code lost:
    
        r1.m41530vf(r4, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0332, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0326  */
    @Override // com.byazt.p515mb.InterfaceC8896vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo41527vf(JSONObject jSONObject, final boolean z, boolean z2, JSONObject jSONObject2) {
        int i;
        boolean z3;
        InterfaceC10175a interfaceC10175a;
        JSONObject jSONObject3;
        C8895t c8895t;
        if (jSONObject == null) {
            return;
        }
        boolean z4 = false;
        if (z2) {
            try {
                i = 3;
            } catch (Throwable th) {
                th = th;
                z3 = false;
                interfaceC10175a = null;
                jSONObject3 = jSONObject2;
                c8895t = this;
                try {
                    C8826qa.m41139vf(th);
                    if (!z2) {
                    }
                } catch (Throwable th2) {
                    if (z2) {
                        if (C7918t.m35100t()) {
                            c8895t.m41530vf(z3, jSONObject3, interfaceC10175a);
                        }
                        C7005vf.m26935vf().m26938a();
                        throw th2;
                    }
                    if (!z) {
                        C7005vf.m26935vf().m26940t();
                    }
                    c8895t.m41530vf(z3, jSONObject3, interfaceC10175a);
                    throw th2;
                }
            }
            if (this.f39367dh.get() >= 3) {
                if (z2) {
                    if (C7918t.m35100t()) {
                        m41530vf(false, jSONObject2, (InterfaceC10175a) null);
                    }
                    C7005vf.m26935vf().m26938a();
                } else {
                    if (!z) {
                        C7005vf.m26935vf().m26940t();
                    }
                    m41530vf(false, jSONObject2, (InterfaceC10175a) null);
                    return;
                }
            }
            this.f39364d = jSONObject;
        } else {
            i = z ? 2 : 6;
        }
        m41522vf(i);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_abtest");
        if (jSONObjectOptJSONObject != null) {
            m41452y(jSONObjectOptJSONObject);
            this.f39377h = jSONObjectOptJSONObject.toString();
        } else {
            this.f39377h = "";
        }
        this.f39409u = jSONObject.optInt("is_trusteeship_monetize");
        this.f39396or = jSONObject.optInt("share_cache_enable");
        this.f39405t = jSONObject.optString(HttpHeaderConstant.ETAG);
        this.f39368dt = jSONObject.optLong("max_age");
        this.f39379i = System.currentTimeMillis() + this.f39368dt;
        this.f39411w = jSONObject.optString("ab_version");
        this.f39391mj = jSONObject.optString("ab_params");
        this.f39416y = jSONObject.optString(DistrictSearchQuery.KEYWORDS_COUNTRY);
        this.f39374g = jSONObject.optString("transparent_params");
        this.f39393n = jSONObject.optInt("if_test");
        this.f39373fo = jSONObject.optInt("if_get_detail_return");
        this.f39420z = jSONObject.optString("ecpm_precision_level");
        this.f39386l = jSONObject.optString("fetch_primerit_level");
        final String strOptString = jSONObject.optString("url");
        this.f39363cz = jSONObject.optInt("innerLog", 0);
        this.f39381jq = jSONObject.optString("app_log_url", "log-api.pangolin-sdk-toutiao.com/service/2/app_log/");
        this.f39408tn = jSONObject.optLong("break_request_times", 0L);
        this.f39361c = jSONObject.optLong("break_request_hold_time", 10000L);
        this.f39371f = jSONObject.optInt("ex_info", 0);
        this.f39389m = jSONObject.optString("ex_");
        this.f39403s = jSONObject.optInt("if_enable_label", 0);
        this.f39410vf = jSONObject.optInt("ecpm_ttl", 259200000);
        int iOptInt = jSONObject.optInt("support_tnc", Integer.MAX_VALUE);
        this.f39397ot = iOptInt;
        if (iOptInt != 0 && iOptInt != 1) {
            this.f39397ot = 1;
        }
        this.f39390mg = jSONObject.optDouble("custom_adn_sample_ratio", 0.0d);
        int iOptInt2 = jSONObject.optInt("enable_label_return", 0);
        this.f39384k = iOptInt2;
        if (iOptInt2 != 0 && iOptInt2 != 1) {
            this.f39384k = 0;
        }
        this.f39360bp = jSONObject.optInt("dynamic_policy_enable", 0);
        C8651a.m40000a("DynamicPolicy", "mDynamicPolicyEnable=" + this.f39360bp);
        int i2 = this.f39360bp;
        if (i2 != 0 && i2 != 1) {
            this.f39360bp = 0;
        }
        int i3 = this.f39404sh;
        int i4 = this.f39418yq;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C5273l.a.f18685aa);
        if (jSONObjectOptJSONObject2 != null) {
            this.f39404sh = jSONObjectOptJSONObject2.optInt("l_p_a", 0);
            this.f39418yq = jSONObjectOptJSONObject2.optInt("l_p_r", 0);
        } else {
            this.f39404sh = 0;
            this.f39418yq = 0;
        }
        if (i3 != this.f39404sh || i4 != this.f39418yq) {
            C9315i.m44012vf();
        }
        C8909vf.m41608vf().m41610vf(this.f39408tn, this.f39361c);
        this.f39370em = jSONObject.optInt("enable_bid_result_return", 0);
        this.f39380if = jSONObject.optInt("enable_bid_result_return_for_baidu", 0);
        this.f39394o = jSONObject.optInt("enable_bid_result_return_for_ks", 0);
        final JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("supervisor_feature");
        if (jSONObjectOptJSONObject3 != null) {
            C9230h.m43521vf(true);
            C9230h.m43520vf(jSONObjectOptJSONObject3);
        } else {
            C9230h.m43521vf(false);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
        C10348a.m50529vf().m50536vf(jSONObjectOptJSONObject4);
        C10350t.m50560vf().m50570vf(jSONObject.optJSONObject("adn_init_conf"));
        final String strM41398a = m41398a(jSONObject.optJSONArray("adn_control_conf"));
        final String strM41439t = m41439t(jSONObject.optJSONArray("rit_adn_control_conf"));
        final String strM41426mj = m41426mj(jSONObject.optJSONObject("poor_network_config"));
        C10349dt.m50545vf().m50556vf(jSONObject.optJSONArray("rit_conf"), z, z2);
        final String strM41455z = m41455z(jSONObject.optJSONObject("module_disable_control"));
        final JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("call_stack_conf");
        m41411g(jSONObjectOptJSONObject5);
        final JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("custom_adn_feature");
        m41409fo(jSONObjectOptJSONObject6);
        final JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("timeout_req");
        m41422l(jSONObjectOptJSONObject7);
        final JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("is_callback");
        m41420ju(jSONObjectOptJSONObject8);
        final String strM41448w = m41448w(jSONObject.optJSONObject("label_outputs"));
        final String strM41417i = m41417i(jSONObject.optJSONObject("label_group_infos"));
        final String strM41445vf = m41445vf(jSONObject.optJSONArray("dynamic_rules"));
        final String strM41440t = m41440t(jSONObject.optJSONObject("dynamic_policy"));
        this.f39382jr = jSONObject.optInt("behavior_policy_enable", 0);
        C8651a.m40000a("BehaviorPolicy", "mBehaviorPolicyConfigEnable=" + this.f39382jr);
        final String strM41405dt = m41405dt(jSONObject.optJSONObject("behavior_policy"));
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("inter_full_refresh_cfg");
        String string = jSONObjectOptJSONObject9 != null ? jSONObjectOptJSONObject9.toString() : null;
        C8876vf.m41279vf(string);
        C8509dt.m38991vf(jSONObject.optJSONObject("csj_code_mapping_conf"));
        final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gm_req_sr");
        C8510i.m38998vf(jSONArrayOptJSONArray);
        m41399a(jSONObjectOptJSONObject4);
        z4 = false;
        C9196vf.m43280vf(false);
        final String str = string;
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.mb.t.1
            @Override // java.lang.Runnable
            public void run() {
                String strM43609vf;
                String strM43609vf2;
                String strM43609vf3;
                String strM43609vf4;
                String strM43609vf5;
                String strM43609vf6;
                String strM43609vf7;
                String strM43609vf8;
                InterfaceC10749i interfaceC10749iM39682vf = C8581vf.m39682vf();
                interfaceC10749iM39682vf.put("is_trusteeship_monetize", C8895t.this.f39409u);
                interfaceC10749iM39682vf.put("share_cache_enable", C8895t.this.f39396or);
                interfaceC10749iM39682vf.put(HttpHeaderConstant.ETAG, C8895t.this.f39405t);
                interfaceC10749iM39682vf.put("max_age", C8895t.this.f39368dt);
                interfaceC10749iM39682vf.put("max_expire_time", C8895t.this.f39379i);
                interfaceC10749iM39682vf.put("ab_version", C8895t.this.f39411w);
                interfaceC10749iM39682vf.put("ab_params", C8895t.this.f39391mj);
                interfaceC10749iM39682vf.put(DistrictSearchQuery.KEYWORDS_COUNTRY, C8895t.this.f39416y);
                interfaceC10749iM39682vf.put("transparent_params", C8895t.this.f39374g);
                interfaceC10749iM39682vf.put("if_test", C8895t.this.f39393n);
                interfaceC10749iM39682vf.put("network_permission", C8895t.this.f39373fo);
                interfaceC10749iM39682vf.put("ecpm_precision_level", C8895t.this.f39420z);
                interfaceC10749iM39682vf.put("fetch_primerit_level", C8895t.this.f39386l);
                interfaceC10749iM39682vf.put("cache_refresh_interval", C8895t.this.f39388ls);
                interfaceC10749iM39682vf.put("splash_ad_timeout", C8895t.this.f39413x);
                interfaceC10749iM39682vf.put("non_splash_ad_timeout", C8895t.this.f39417yf);
                interfaceC10749iM39682vf.put("app_abtest", C8895t.this.f39377h);
                interfaceC10749iM39682vf.put("module_control", strM41455z);
                interfaceC10749iM39682vf.put("tt_app_log_url", C8895t.this.f39381jq);
                interfaceC10749iM39682vf.put("break_request_times", C8895t.this.f39408tn);
                interfaceC10749iM39682vf.put("break_request_hold_time", C8895t.this.f39361c);
                interfaceC10749iM39682vf.put("ex_info", C8895t.this.f39371f);
                interfaceC10749iM39682vf.put("if_enable_label", C8895t.this.f39403s);
                interfaceC10749iM39682vf.put("cpm_expire_time", C8895t.this.f39410vf);
                JSONObject jSONObject4 = jSONObjectOptJSONObject3;
                interfaceC10749iM39682vf.put("key_supervisor_feature", jSONObject4 != null ? jSONObject4.toString() : "");
                interfaceC10749iM39682vf.put("custom_adn_sample_ratio", (float) C8895t.this.f39390mg);
                interfaceC10749iM39682vf.put("enable_label_return", C8895t.this.f39384k);
                interfaceC10749iM39682vf.put("dynamic_policy_enable", C8895t.this.f39360bp);
                interfaceC10749iM39682vf.put("behavior_policy_enable", C8895t.this.f39382jr);
                interfaceC10749iM39682vf.put("limit_p_a", C8895t.this.f39404sh);
                interfaceC10749iM39682vf.put("limit_p_r", C8895t.this.f39418yq);
                interfaceC10749iM39682vf.put("enable_bid_result_return", C8895t.this.f39370em);
                interfaceC10749iM39682vf.put("enable_bid_result_return_for_baidu", C8895t.this.f39380if);
                interfaceC10749iM39682vf.put("enable_bid_result_return_for_ks", C8895t.this.f39394o);
                JSONObject jSONObject5 = jSONObjectOptJSONObject5;
                if (jSONObject5 != null) {
                    interfaceC10749iM39682vf.put("call_stack", jSONObject5.toString());
                } else {
                    interfaceC10749iM39682vf.put("call_stack", "");
                }
                JSONObject jSONObject6 = jSONObjectOptJSONObject6;
                if (jSONObject6 != null) {
                    interfaceC10749iM39682vf.put("custom_adn_feature", jSONObject6.toString());
                } else {
                    interfaceC10749iM39682vf.put("custom_adn_feature", "");
                }
                JSONObject jSONObject7 = jSONObjectOptJSONObject7;
                if (jSONObject7 != null) {
                    interfaceC10749iM39682vf.put("timeout_req", jSONObject7.toString());
                } else {
                    interfaceC10749iM39682vf.put("timeout_req", "");
                }
                JSONObject jSONObject8 = jSONObjectOptJSONObject8;
                if (jSONObject8 != null) {
                    interfaceC10749iM39682vf.put("is_callback", jSONObject8.toString());
                } else {
                    interfaceC10749iM39682vf.put("is_callback", "");
                }
                String str2 = strOptString;
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    String strM43609vf9 = C9246vf.m43609vf(strOptString, C9221a.m43480vf());
                    if (strM43609vf9 != null) {
                        interfaceC10749iM39682vf.put("server_dist_host", strM43609vf9);
                    }
                } else {
                    interfaceC10749iM39682vf.remove("server_dist_host");
                }
                String str3 = strM41398a;
                if (str3 != null && (strM43609vf8 = C9246vf.m43609vf(str3, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("adn_control_conf", strM43609vf8);
                }
                if (!TextUtils.isEmpty(strM41439t)) {
                    interfaceC10749iM39682vf.put("rit_adn_control_conf", strM41439t);
                } else {
                    interfaceC10749iM39682vf.remove("rit_adn_control_conf");
                }
                String str4 = strM41426mj;
                if (str4 != null) {
                    interfaceC10749iM39682vf.put("network_conf", str4);
                }
                if (!TextUtils.isEmpty(strM41448w) && (strM43609vf7 = C9246vf.m43609vf(strM41448w, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("label_outputs", strM43609vf7);
                }
                if (!TextUtils.isEmpty(strM41417i) && (strM43609vf6 = C9246vf.m43609vf(strM41417i, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("label_group_infos", strM43609vf6);
                }
                if (!TextUtils.isEmpty(strM41445vf) && (strM43609vf5 = C9246vf.m43609vf(strM41445vf, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("dynamic_rules", strM43609vf5);
                }
                if (!TextUtils.isEmpty(C8895t.this.f39389m) && (strM43609vf4 = C9246vf.m43609vf(C8895t.this.f39389m, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("ex_", strM43609vf4);
                }
                if (!TextUtils.isEmpty(strM41440t) && (strM43609vf3 = C9246vf.m43609vf(strM41440t, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("dynamic_policy", strM43609vf3);
                }
                if (!TextUtils.isEmpty(strM41405dt) && (strM43609vf2 = C9246vf.m43609vf(strM41405dt, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("behavior_policy", strM43609vf2);
                }
                if (!TextUtils.isEmpty(str) && (strM43609vf = C9246vf.m43609vf(str, C9221a.m43480vf())) != null) {
                    interfaceC10749iM39682vf.put("inter_full_refresh_cfg", strM43609vf);
                }
                JSONArray jSONArray = jSONArrayOptJSONArray;
                if (jSONArray != null && jSONArray.length() > 0) {
                    String strM43609vf10 = C9246vf.m43609vf(jSONArrayOptJSONArray.toString(), C9221a.m43480vf());
                    if (strM43609vf10 != null) {
                        interfaceC10749iM39682vf.put("gm_req_sr", strM43609vf10);
                    }
                } else {
                    interfaceC10749iM39682vf.remove("gm_req_sr");
                }
                interfaceC10749iM39682vf.put("is_config_from_assert", z);
                interfaceC10749iM39682vf.put("has_config_in_sp", true);
            }
        });
        if (!z2) {
            if (!z) {
                C7005vf.m26935vf().m26940t();
            }
            m41530vf(false, jSONObject2, (InterfaceC10175a) null);
        } else {
            if (!C7918t.m35100t()) {
                C7005vf.m26935vf().m26938a();
            }
            interfaceC10175a = null;
            z3 = false;
            c8895t = this;
            jSONObject3 = jSONObject2;
            c8895t.m41530vf(z3, jSONObject3, interfaceC10175a);
            C7005vf.m26935vf().m26938a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41399a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f39388ls = jSONObject.optLong("cache_refresh_interval", 12L);
        this.f39413x = jSONObject.optLong("splash_ad_timeout", 0L);
        this.f39417yf = jSONObject.optLong("non_splash_ad_timeout", 0L);
    }

    @Override // com.byazt.p515mb.InterfaceC8896vf
    /* JADX INFO: renamed from: vf */
    public void mo41526vf(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_abtest");
            if (jSONObjectOptJSONObject != null) {
                this.f39387lg = jSONObjectOptJSONObject.toString();
            } else {
                this.f39387lg = "";
            }
        } catch (Throwable unused) {
            if (!z) {
                return;
            } else {
                if (C7918t.m35100t()) {
                }
            }
        }
        if (!z) {
            C8653i.m40019dt(new Runnable() { // from class: com.byazt.mb.t$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m41443vc();
                }
            });
            if (z) {
                if (C7918t.m35100t()) {
                    m41530vf(false, jSONObject2, (InterfaceC10175a) null);
                }
                C7005vf.m26935vf().m26938a();
                return;
            }
            return;
        }
        if (this.f39367dh.get() >= 3) {
            if (z) {
                if (C7918t.m35100t()) {
                    m41530vf(false, jSONObject2, (InterfaceC10175a) null);
                }
                C7005vf.m26935vf().m26938a();
                return;
            }
            return;
        }
        this.f39364d = jSONObject;
        m41522vf(3);
        C10350t.m50560vf().m50570vf(jSONObject.optJSONObject("adn_init_conf"));
        C10349dt.m50545vf().m50556vf(jSONObject.optJSONArray("rit_conf"), false, true);
        m41399a(jSONObject.optJSONObject("app_common_config"));
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.mb.t$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m41428mq();
            }
        });
        if (z) {
            if (C7918t.m35100t()) {
                m41530vf(false, jSONObject2, (InterfaceC10175a) null);
            }
            C7005vf.m26935vf().m26938a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public /* synthetic */ void m41443vc() {
        C8581vf.m39682vf().put("app_simple_abtest", this.f39387lg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mq */
    public /* synthetic */ void m41428mq() {
        InterfaceC10749i interfaceC10749iM39682vf = C8581vf.m39682vf();
        interfaceC10749iM39682vf.put("cache_refresh_interval", this.f39388ls);
        interfaceC10749iM39682vf.put("splash_ad_timeout", this.f39413x);
        interfaceC10749iM39682vf.put("non_splash_ad_timeout", this.f39417yf);
        interfaceC10749iM39682vf.put("app_simple_abtest", this.f39387lg);
    }

    /* JADX INFO: renamed from: t */
    private String m41440t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.f39395oi = new C9270a(jSONObject);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: dt */
    private String m41405dt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.f39359b = new C7035a(jSONObject);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m41445vf(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                C9710dt.m46667vf(jSONArray.optJSONObject(i), this.f39372fj);
            } catch (Exception e) {
                C8651a.m40005t(MediationConstant.TAG, "maybe some rit parse dynamic rules fail .....");
                C8826qa.m41139vf(e);
            }
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: i */
    private String m41417i(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return "";
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(C9715t.m46769vf(next, jSONArray.optJSONObject(i)));
                    }
                    this.f39414xj.put(next, arrayList);
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: w */
    private String m41448w(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f39402r.put(next, C9715t.m46769vf(next, jSONObject.optJSONObject(next)));
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public void m41524vf(InterfaceC10175a interfaceC10175a) {
        this.f39376gt = interfaceC10175a;
    }

    /* JADX INFO: renamed from: vf */
    public void m41530vf(final boolean z, final JSONObject jSONObject, InterfaceC10175a interfaceC10175a) {
        if (interfaceC10175a != null) {
            this.f39376gt = interfaceC10175a;
        }
        final boolean zM41460ab = m41460ab();
        if (zM41460ab) {
            C7006w.m26945vf(jSONObject, "s-config_done");
        }
        final int iM41544z = m41544z();
        C9318vf.m44018a().m44034vf(C8155a.getContext(), z, zM41460ab, jSONObject, new InterfaceC10175a() { // from class: com.byazt.mb.t.2
            @Override // com.byazt.p689tx.InterfaceC10175a
            /* JADX INFO: renamed from: vf */
            public void mo35115vf() {
                C8651a.m40003dt("TTMediationSDK_SDK_Init", "MSDK init finish.........hasConfig:" + zM41460ab);
                if (zM41460ab) {
                    C8895t.this.f39369e.set(true);
                    C8895t.this.m41429my();
                    C7006w.m26945vf(jSONObject, "s-end");
                    if (C8895t.this.f39376gt != null) {
                        C8895t.this.f39376gt.mo35115vf();
                    }
                    C8653i.m40019dt(new Runnable() { // from class: com.byazt.mb.t.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!C8895t.this.f39400pw.get()) {
                                C8895t.this.f39400pw.set(true);
                                int iM44025vf = C9318vf.m44025vf();
                                long jElapsedRealtime = SystemClock.elapsedRealtime() - C7918t.m35102vf();
                                C7006w.m26945vf(jSONObject, "s-event_end");
                                C7006w.m26944vf();
                                HashMap map = new HashMap();
                                map.put("config_use_type", Integer.valueOf(iM41544z));
                                if (C8895t.this.f39385kn) {
                                    map.put("is_import_cfg", Boolean.valueOf(C8895t.this.f39385kn));
                                }
                                if (!C7917dt.m35074vf()) {
                                    C8651a.m40009vf("TMe", "-----==---- 延时上报sdk_init_end");
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    C7917dt.m35071vf(jElapsedRealtime, iM44025vf, z ? 1 : 0, jSONObject, map);
                                } else {
                                    C8651a.m40009vf("TMe", "-----==---- 正常上报sdk_init_end");
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    C7917dt.m35070vf(jElapsedRealtime, iM44025vf, z ? 1 : 0, -1L, jSONObject, map);
                                }
                                C9274vf.m43828vf();
                                C8651a.m40009vf(MediationConstant.TAG, "sdk init end, duration: " + jElapsedRealtime + ", initAdnCount: " + iM44025vf + ", isFromLocalConfig: " + z);
                            }
                            C8894a.m41370vf(C8155a.m36855a()).m41395vf(new InterfaceC10164i() { // from class: com.byazt.mb.t.2.1.1
                                @Override // com.byazt.p688tw.InterfaceC10164i
                                /* JADX INFO: renamed from: vf */
                                public void mo41545vf(List<String> list) {
                                    C8651a.m40009vf("TMe", "初始化更新pangle配置成功");
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    @Override // com.byazt.p515mb.InterfaceC8896vf
    /* JADX INFO: renamed from: vf */
    public void mo41525vf(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("state_code") != 30004) {
            return;
        }
        InterfaceC10749i interfaceC10749iM39682vf = C8581vf.m39682vf();
        this.f39368dt = jSONObject.optLong("max_age");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f39368dt;
        this.f39379i = jCurrentTimeMillis + j;
        interfaceC10749iM39682vf.put("max_age", j);
        interfaceC10749iM39682vf.put("max_expire_time", this.f39379i);
    }

    /* JADX INFO: renamed from: vf */
    public void m41522vf(int i) {
        if (i == 3) {
            if (this.f39367dh.get() == 1) {
                i = 5;
            } else if (this.f39367dh.get() == 2) {
                i = 4;
            }
        }
        if (i < this.f39367dh.get()) {
            return;
        }
        this.f39367dh.set(i);
    }

    /* JADX INFO: renamed from: a */
    public boolean m41459a(String str, int i) {
        return (C10350t.m50560vf().m50566dt() || C10349dt.m50545vf().m50553t() || C10349dt.m50545vf().m50554vf(str, i, 101) == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public String m41491l() {
        return this.f39416y;
    }

    /* JADX INFO: renamed from: ju */
    public String m41488ju() {
        return this.f39374g;
    }

    @Override // com.byazt.p515mb.InterfaceC8896vf
    /* JADX INFO: renamed from: vf */
    public void mo41529vf(boolean z, JSONObject jSONObject) {
        JSONObject jSONObjectM36935yz;
        try {
            InterfaceC10749i interfaceC10749iM39682vf = C8581vf.m39682vf();
            boolean z2 = interfaceC10749iM39682vf.getBoolean("has_config_in_sp", false);
            if (!z2 && (jSONObjectM36935yz = C8157vf.m36867l().m36935yz()) != null) {
                this.f39385kn = true;
                if (jSONObjectM36935yz.optInt("cypher", -1) == 4) {
                    String strOptString = jSONObjectM36935yz.optString("message");
                    InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
                    String strDecryptWithCBC = interfaceC9809iM43561w != null ? interfaceC9809iM43561w.decryptWithCBC(strOptString) : null;
                    if (!TextUtils.isEmpty(strDecryptWithCBC)) {
                        try {
                            jSONObjectM36935yz = new JSONObject(strDecryptWithCBC);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                            C8651a.m40009vf(MediationConstant.TAG, ">>>>> setting data error: " + th.toString());
                        }
                    }
                }
                int iOptInt = jSONObjectM36935yz.optInt("state_code");
                String strOptString2 = jSONObjectM36935yz.optString("message");
                if (iOptInt == 20000 && !TextUtils.isEmpty(jSONObjectM36935yz.toString())) {
                    if (jSONObjectM36935yz.optString("app_id").equals(C8157vf.m36867l().m36892ju())) {
                        C8651a.m40000a(MediationConstant.TAG, "本地配置解析成功");
                        mo41527vf(jSONObjectM36935yz, true, false, jSONObject);
                        if (this.f39364d != null) {
                            mo41526vf(this.f39364d, jSONObject, true);
                        }
                        C8149vf.m36815vf().m36821i();
                        C8157vf.m36867l().m36922vf((JSONObject) null);
                        this.f39364d = null;
                        if (!C10350t.m50560vf().m50566dt()) {
                            m41522vf(1);
                        }
                        if (!z) {
                            m41530vf(true, (JSONObject) null, (InterfaceC10175a) null);
                        }
                        if (!C10349dt.m50545vf().m50553t() || C9223cp.m43491vf(C8155a.getContext())) {
                            return;
                        }
                        C8149vf.m36815vf().m36825vf(-2, "本地没有配置/当前网络不可用");
                        return;
                    }
                    C8651a.m40000a(MediationConstant.TAG, "本地配置appid或appkey非法");
                } else {
                    C8651a.m40000a(MediationConstant.TAG, " 解密错误或者解析错误：stateCode=" + iOptInt + "，msg=" + strOptString2);
                }
            }
            C8157vf.m36867l().m36922vf((JSONObject) null);
            this.f39364d = null;
            if (z2) {
                m41446vf(interfaceC10749iM39682vf);
            } else {
                m41414gt();
            }
            if (z) {
                C9196vf.m43280vf(true);
            }
            if (!C10350t.m50560vf().m50566dt()) {
                m41522vf(1);
            }
            if (!z) {
                m41530vf(true, (JSONObject) null, (InterfaceC10175a) null);
            }
            if (!C10349dt.m50545vf().m50553t() || C9223cp.m43491vf(C8155a.getContext())) {
                return;
            }
            C8149vf.m36815vf().m36825vf(-2, "本地没有配置/当前网络不可用");
        } catch (Throwable unused) {
            if (!C10350t.m50560vf().m50566dt()) {
                m41522vf(1);
            }
            if (!z) {
                m41530vf(true, (JSONObject) null, (InterfaceC10175a) null);
            }
            if (!C10349dt.m50545vf().m50553t() || C9223cp.m43491vf(C8155a.getContext())) {
                return;
            }
            C8149vf.m36815vf().m36825vf(-2, "本地没有配置/当前网络不可用");
        }
    }

    /* JADX INFO: renamed from: gt */
    private void m41414gt() {
        this.f39411w = "";
        this.f39391mj = "";
        this.f39416y = "";
        this.f39374g = "";
        this.f39420z = "0";
        this.f39386l = "0";
        this.f39361c = 10000L;
        C8909vf.m41608vf().m41610vf(this.f39408tn, this.f39361c);
    }

    /* JADX INFO: renamed from: vf */
    private void m41446vf(InterfaceC10749i interfaceC10749i) throws JSONException {
        this.f39409u = interfaceC10749i.getInt("is_trusteeship_monetize", 0);
        this.f39396or = interfaceC10749i.getInt("share_cache_enable", 0);
        this.f39405t = interfaceC10749i.getString(HttpHeaderConstant.ETAG, null);
        this.f39368dt = interfaceC10749i.getLong("max_age", 0L);
        this.f39379i = interfaceC10749i.getLong("max_expire_time", 0L);
        this.f39411w = interfaceC10749i.getString("ab_version", "");
        this.f39391mj = interfaceC10749i.getString("ab_params", "");
        this.f39416y = interfaceC10749i.getString(DistrictSearchQuery.KEYWORDS_COUNTRY, "");
        this.f39374g = interfaceC10749i.getString("transparent_params", "");
        this.f39393n = interfaceC10749i.getInt("if_test", 0);
        this.f39373fo = interfaceC10749i.getInt("network_permission", 0);
        this.f39420z = interfaceC10749i.getString("ecpm_precision_level", "0");
        this.f39386l = interfaceC10749i.getString("fetch_primerit_level", "0");
        this.f39381jq = interfaceC10749i.getString("tt_app_log_url", "log-api.pangolin-sdk-toutiao.com/service/2/app_log/");
        this.f39408tn = interfaceC10749i.getLong("break_request_times", 0L);
        this.f39361c = interfaceC10749i.getLong("break_request_hold_time", 10000L);
        this.f39371f = interfaceC10749i.getInt("ex_info", 0);
        this.f39403s = interfaceC10749i.getInt("if_enable_label", 0);
        this.f39410vf = interfaceC10749i.getInt("cpm_expire_time", 259200000);
        this.f39390mg = interfaceC10749i.getFloat("custom_adn_sample_ratio", 0.0f);
        this.f39384k = interfaceC10749i.getInt("enable_label_return", 0);
        this.f39360bp = interfaceC10749i.getInt("dynamic_policy_enable", 0);
        this.f39382jr = interfaceC10749i.getInt("behavior_policy_enable", 0);
        this.f39404sh = interfaceC10749i.getInt("limit_p_a", 0);
        this.f39418yq = interfaceC10749i.getInt("limit_p_r", 0);
        this.f39370em = interfaceC10749i.getInt("enable_bid_result_return", 0);
        this.f39380if = interfaceC10749i.getInt("enable_bid_result_return_for_baidu", 0);
        this.f39394o = interfaceC10749i.getInt("enable_bid_result_return_for_ks", 0);
        C8909vf.m41608vf().m41610vf(this.f39408tn, this.f39361c);
        String string = interfaceC10749i.getString("network_conf", null);
        if (!TextUtils.isEmpty(string)) {
            m41426mj(new JSONObject(string));
        }
        String string2 = interfaceC10749i.getString("adn_control_conf", null);
        if (!TextUtils.isEmpty(string2)) {
            if (!string2.startsWith("[") && !string2.startsWith("{")) {
                string2 = C9246vf.m43606a(string2, C9221a.m43480vf());
            }
            m41398a(new JSONArray(string2));
        }
        String string3 = interfaceC10749i.getString("rit_adn_control_conf", null);
        if (!TextUtils.isEmpty(string3)) {
            m41439t(new JSONArray(string3));
        }
        String string4 = interfaceC10749i.getString("module_control", null);
        if (!TextUtils.isEmpty(string4)) {
            m41455z(new JSONObject(string4));
        }
        boolean z = interfaceC10749i.getBoolean("all_active_control", false);
        if (z) {
            this.f39398p.put("active_control", Boolean.valueOf(z));
        }
        String string5 = interfaceC10749i.getString("call_stack", null);
        if (!TextUtils.isEmpty(string5)) {
            m41411g(new JSONObject(string5));
        }
        String string6 = interfaceC10749i.getString("custom_adn_feature", null);
        if (!TextUtils.isEmpty(string6)) {
            m41409fo(new JSONObject(string6));
        }
        String string7 = interfaceC10749i.getString("timeout_req", null);
        if (!TextUtils.isEmpty(string7)) {
            m41422l(new JSONObject(string7));
        }
        String string8 = interfaceC10749i.getString("is_callback", null);
        if (!TextUtils.isEmpty(string8)) {
            m41420ju(new JSONObject(string8));
        }
        String string9 = interfaceC10749i.getString("key_supervisor_feature", null);
        if (!TextUtils.isEmpty(string9)) {
            C9230h.m43521vf(true);
            C9230h.m43520vf(new JSONObject(string9));
        } else {
            C9230h.m43521vf(false);
        }
        String string10 = interfaceC10749i.getString("label_outputs", null);
        if (!TextUtils.isEmpty(string10)) {
            if (!string10.startsWith("[") && !string10.startsWith("{")) {
                string10 = C9246vf.m43606a(string10, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string10)) {
                m41448w(new JSONObject(string10));
            }
        }
        String string11 = interfaceC10749i.getString("label_group_infos", null);
        if (!TextUtils.isEmpty(string11)) {
            if (!string11.startsWith("[") && !string11.startsWith("{")) {
                string11 = C9246vf.m43606a(string11, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string11)) {
                m41417i(new JSONObject(string11));
            }
        }
        String string12 = interfaceC10749i.getString("dynamic_rules", null);
        if (!TextUtils.isEmpty(string12)) {
            if (!string12.startsWith("[") && !string12.startsWith("{")) {
                string12 = C9246vf.m43606a(string12, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string12)) {
                m41445vf(new JSONArray(string12));
            }
        }
        String string13 = interfaceC10749i.getString("dynamic_policy", null);
        if (!TextUtils.isEmpty(string13)) {
            if (!string13.startsWith("[") && !string13.startsWith("{")) {
                string13 = C9246vf.m43606a(string13, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string13)) {
                m41440t(new JSONObject(string13));
            }
        }
        String string14 = interfaceC10749i.getString("behavior_policy", null);
        if (!TextUtils.isEmpty(string14)) {
            if (!string14.startsWith("[") && !string14.startsWith("{")) {
                string14 = C9246vf.m43606a(string14, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string14)) {
                m41405dt(new JSONObject(string14));
            }
        }
        String string15 = interfaceC10749i.getString("inter_full_refresh_cfg", null);
        if (!TextUtils.isEmpty(string15)) {
            String strM43606a = C9246vf.m43606a(string15, C9221a.m43480vf());
            if (!TextUtils.isEmpty(strM43606a)) {
                C8876vf.m41279vf(strM43606a);
            }
        }
        String string16 = interfaceC10749i.getString("gm_req_sr", null);
        if (!TextUtils.isEmpty(string16)) {
            String strM43606a2 = C9246vf.m43606a(string16, C9221a.m43480vf());
            if (!TextUtils.isEmpty(strM43606a2)) {
                try {
                    C8510i.m38998vf(new JSONArray(strM43606a2));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        String string17 = interfaceC10749i.getString("ex_", null);
        if (!TextUtils.isEmpty(string17) && !string17.startsWith("[") && !string17.startsWith("{")) {
            this.f39389m = C9246vf.m43606a(string17, C9221a.m43480vf());
        }
        String string18 = interfaceC10749i.getString("app_simple_abtest", null);
        if (!TextUtils.isEmpty(string18)) {
            this.f39387lg = string18;
        }
        if (TextUtils.isEmpty(this.f39377h)) {
            String string19 = interfaceC10749i.getString("app_abtest", null);
            if (TextUtils.isEmpty(string19)) {
                return;
            }
            this.f39377h = string19;
            try {
                m41452y(new JSONObject(this.f39377h));
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private String m41426mj(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.f39383ju = jSONObject.optInt("fetch_ad_type", 0);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m41398a(JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONArray != null) {
            ConcurrentHashMap<String, C9108a> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("break_request_error_code")) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i2));
                    }
                    C9108a c9108a = new C9108a();
                    c9108a.m42739vf(jSONObjectOptJSONObject.optLong("break_request_duration"));
                    c9108a.m42740vf(arrayList);
                    concurrentHashMap.put(jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADN_NAME), c9108a);
                }
            }
            C9117t.m42817vf().m42820vf(concurrentHashMap);
            return jSONArray.toString();
        }
        C9117t.m42817vf().m42820vf(null);
        return null;
    }

    /* JADX INFO: renamed from: t */
    private String m41439t(JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        if (jSONArray != null) {
            ConcurrentHashMap<String, List<C9108a>> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADN_NAME);
                    if (!TextUtils.isEmpty(strOptString) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("break_request_error_code")) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("rit_list")) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i2));
                        }
                        C9108a c9108a = new C9108a();
                        c9108a.m42739vf(jSONObjectOptJSONObject.optLong("break_request_duration"));
                        c9108a.m42740vf(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            arrayList2.add(jSONArrayOptJSONArray2.optString(i3));
                        }
                        c9108a.m42736a(arrayList2);
                        List<C9108a> arrayList3 = concurrentHashMap.get(strOptString);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                        }
                        arrayList3.add(c9108a);
                        concurrentHashMap.put(strOptString, arrayList3);
                    }
                }
            }
            C9112h.m42763vf().m42766vf(concurrentHashMap);
            return jSONArray.toString();
        }
        C9112h.m42763vf().m42766vf(null);
        return null;
    }

    /* JADX INFO: renamed from: y */
    private void m41452y(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("app_ab_version");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString.trim()) || TextUtils.equals(strOptString.trim(), "null")) {
                jSONObject.remove("app_ab_version");
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("app_ab_params"));
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("mediation_settings");
            if (jSONObjectOptJSONObject != null) {
                this.f39392mp = jSONObjectOptJSONObject.optInt("ad_request_optmize");
                boolean z = true;
                this.f39365dd = jSONObjectOptJSONObject.optInt("applog_cypher") == 2;
                this.f39415xp = jSONObjectOptJSONObject.optInt("reward_cypher") == 2;
                this.f39406tc = jSONObjectOptJSONObject.optInt("config_cypher") == 2;
                if (jSONObjectOptJSONObject.optInt("exchange_cypher") != 2) {
                    z = false;
                }
                this.f39366dg = z;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("init_opt");
            if (jSONObjectOptJSONObject2 != null) {
                this.f39378hz = jSONObjectOptJSONObject2.optInt("init_7600");
            } else {
                this.f39378hz = 0;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("event_upload_settings");
            if (jSONObjectOptJSONObject3 != null) {
                this.f39358au = jSONObjectOptJSONObject3.optInt("show_upload");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private void m41411g(JSONObject jSONObject) {
        this.f39407td.clear();
        this.f39412ww = 0;
        if (jSONObject == null) {
            return;
        }
        this.f39412ww = jSONObject.optInt("if_sample", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("call_stack_path");
        if (jSONObjectOptJSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                            this.f39407td.put(next, strOptString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m41409fo(JSONObject jSONObject) {
        this.f39419yz.clear();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                if (jSONArrayOptJSONArray.get(i) != null) {
                                    arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(next) && !arrayList.isEmpty()) {
                            this.f39419yz.put(next, arrayList);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private String m41455z(JSONObject jSONObject) {
        this.f39398p.clear();
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("ad_event_control")) {
                this.f39398p.put("ad_event_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_banner_control")) {
                this.f39398p.put("type_banner_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interaction_control")) {
                this.f39398p.put("type_interaction_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interactionfull_control")) {
                this.f39398p.put("type_interactionfull_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_splash_control")) {
                this.f39398p.put("type_splash_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_feed_control")) {
                this.f39398p.put("type_feed_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_reward_control")) {
                this.f39398p.put("type_reward_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_full_control")) {
                this.f39398p.put("type_full_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_native_control")) {
                this.f39398p.put("type_native_control", Boolean.TRUE);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m41422l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f39399po.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f39399po.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    /* JADX INFO: renamed from: ju */
    private void m41420ju(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f39357ab.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f39357ab.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    /* JADX INFO: renamed from: h */
    public String m41481h() {
        if (this.f39405t == null) {
            this.f39405t = C8581vf.m39682vf().getString(HttpHeaderConstant.ETAG, null);
        }
        return this.f39405t;
    }

    /* JADX INFO: renamed from: lg */
    public String m41492lg() {
        return this.f39381jq;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m41506qa() {
        return this.f39383ju == 1;
    }

    /* JADX INFO: renamed from: cz */
    public String m41466cz() {
        return this.f39377h;
    }

    /* JADX INFO: renamed from: jq */
    public String m41486jq() {
        return this.f39387lg;
    }

    /* JADX INFO: renamed from: tn */
    public boolean m41515tn() {
        return this.f39401qa;
    }

    @Override // com.byazt.p515mb.InterfaceC8896vf
    /* JADX INFO: renamed from: vf */
    public void mo41521vf() {
        this.f39401qa = m41460ab();
    }

    /* JADX INFO: renamed from: c */
    public long m41464c() {
        if (this.f39388ls == Long.MIN_VALUE) {
            this.f39388ls = C8581vf.m39682vf().getLong("cache_refresh_interval", 12L);
        }
        return this.f39388ls * C12930bg.f54279s;
    }

    /* JADX INFO: renamed from: ot */
    public long m41502ot() {
        if (this.f39413x == Long.MIN_VALUE) {
            this.f39413x = C8581vf.m39682vf().getLong("splash_ad_timeout", 0L);
        }
        return this.f39413x;
    }

    /* JADX INFO: renamed from: cp */
    public long m41465cp() {
        if (this.f39417yf == Long.MIN_VALUE) {
            this.f39417yf = C8581vf.m39682vf().getLong("non_splash_ad_timeout", 0L);
        }
        return this.f39417yf;
    }

    /* JADX INFO: renamed from: dt */
    public void m41472dt(String str) {
        try {
            InterfaceC10749i interfaceC10749iM39682vf = C8581vf.m39682vf();
            if ("2".equals(str)) {
                this.f39398p.put("active_control", Boolean.TRUE);
                interfaceC10749iM39682vf.put("all_active_control", true);
            } else {
                this.f39398p.put("active_control", Boolean.FALSE);
                interfaceC10749iM39682vf.put("all_active_control", false);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: gq */
    private boolean m41413gq() {
        Boolean bool = this.f39398p.get("active_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: p */
    public boolean m41503p() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("ad_event_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean m41458a(int i) {
        if (!m41413gq()) {
            return false;
        }
        if (i == 1) {
            return m41474e();
        }
        if (i == 2) {
            return m41505pw();
        }
        if (i == 3) {
            return m41514td();
        }
        if (i == 5) {
            return m41543yz() && m41498n();
        }
        if (i == 10) {
            return m41536ww();
        }
        if (i == 7) {
            return m41495mg();
        }
        if (i != 8) {
            return true;
        }
        return m41480gn();
    }

    /* JADX INFO: renamed from: e */
    public boolean m41474e() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_banner_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: pw */
    public boolean m41505pw() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_interaction_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: ww */
    public boolean m41536ww() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_interactionfull_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: td */
    public boolean m41514td() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_splash_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: yz */
    public boolean m41543yz() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_feed_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: mg */
    public boolean m41495mg() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_reward_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: gn */
    public boolean m41480gn() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_full_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: n */
    public boolean m41498n() {
        if (!m41413gq()) {
            return false;
        }
        Boolean bool = this.f39398p.get("type_native_control");
        return bool == null || !bool.booleanValue();
    }

    /* JADX INFO: renamed from: r */
    public boolean m41507r() {
        return this.f39373fo > 0;
    }

    /* JADX INFO: renamed from: s */
    public boolean m41508s() {
        try {
            return Integer.valueOf(this.f39420z).intValue() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: xj */
    public boolean m41538xj() {
        return Integer.valueOf(this.f39420z).intValue() > 1;
    }

    /* JADX INFO: renamed from: fj */
    public int m41477fj() {
        return C10348a.m50529vf().m50531a();
    }

    /* JADX INFO: renamed from: po */
    public long m41504po() {
        return C10348a.m50529vf().m50535t();
    }

    /* JADX INFO: renamed from: ab */
    public boolean m41460ab() {
        return (C10349dt.m50545vf().m50553t() || C10350t.m50560vf().m50566dt()) ? false : true;
    }

    /* JADX INFO: renamed from: mp */
    public boolean m41497mp() {
        if (TextUtils.isEmpty(C8157vf.m36867l().m36892ju())) {
            return false;
        }
        C8651a.m40000a("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit: " + m41479g());
        if (!C10349dt.m50545vf().m50553t() && m41479g()) {
            C8651a.m40000a("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 1");
            return true;
        }
        C8651a.m40000a("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 2");
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public List<String> m41520vf(List<String> list) {
        if (list != null && list.size() > 0) {
            if (C10349dt.m50545vf().m50553t()) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (C10349dt.m50545vf().m50554vf(str, 0, 101) == null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m41523vf(InterfaceC10169qa interfaceC10169qa) {
        if (interfaceC10169qa == null) {
            return;
        }
        if (m41497mp()) {
            interfaceC10169qa.mo31493vf();
            return;
        }
        synchronized (this.f39362cp) {
            try {
                if (!this.f39362cp.contains(interfaceC10169qa)) {
                    this.f39362cp.add(interfaceC10169qa);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: my */
    public void m41429my() {
        C8149vf.m36815vf().m36820dt();
        if (m41497mp()) {
            Iterator<InterfaceC10169qa> it = this.f39362cp.iterator();
            while (it.hasNext()) {
                it.next().mo31493vf();
            }
            this.f39362cp.clear();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m41510t(int i) {
        this.f39397ot = i;
    }

    /* JADX INFO: renamed from: f */
    public boolean m41476f() {
        if (this.f39397ot == Integer.MAX_VALUE) {
            this.f39397ot = 1;
        }
        return this.f39397ot == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m41494m() {
        return this.f39412ww == 1;
    }

    /* JADX INFO: renamed from: k */
    public Map<String, String> m41489k() {
        return this.f39407td;
    }

    /* JADX INFO: renamed from: bp */
    public Map<String, List<String>> m41463bp() {
        return this.f39419yz;
    }

    /* JADX INFO: renamed from: oi */
    public double m41500oi() {
        return this.f39390mg;
    }

    /* JADX INFO: renamed from: sh */
    public boolean m41509sh() {
        return this.f39384k == 1;
    }

    /* JADX INFO: renamed from: yq */
    public boolean m41542yq() {
        return this.f39360bp == 1;
    }

    /* JADX INFO: renamed from: em */
    public boolean m41475em() {
        return this.f39382jr == 1;
    }

    /* JADX INFO: renamed from: if */
    public C9270a m41485if() {
        return this.f39395oi;
    }

    /* JADX INFO: renamed from: jr */
    public C7035a m41487jr() {
        if (m41475em()) {
            return this.f39359b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m41462b() {
        return this.f39393n == 1;
    }

    /* JADX INFO: renamed from: o */
    public int m41499o() {
        return this.f39393n;
    }

    /* JADX INFO: renamed from: dt */
    public void m41471dt(int i) {
        this.f39393n = i;
    }

    /* JADX INFO: renamed from: u */
    public Map<String, C9715t> m41516u() {
        return this.f39402r;
    }

    /* JADX INFO: renamed from: au */
    public boolean m41461au() {
        return this.f39371f == 1;
    }

    /* JADX INFO: renamed from: dd */
    public String m41468dd() {
        return this.f39389m;
    }

    /* JADX INFO: renamed from: xp */
    public boolean m41539xp() {
        return this.f39403s == 1;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41531vf(long j) {
        return j < ((long) this.f39410vf);
    }

    /* JADX INFO: renamed from: tc */
    public int m41513tc() {
        return this.f39410vf;
    }

    /* JADX INFO: renamed from: i */
    public C9710dt m41483i(String str) {
        return this.f39372fj.get(str);
    }

    /* JADX INFO: renamed from: w */
    public List<C9715t> m41534w(String str) {
        return this.f39414xj.get(str);
    }

    /* JADX INFO: renamed from: dg */
    public int m41469dg() {
        C9270a c9270a = this.f39395oi;
        if (c9270a != null) {
            return c9270a.m43804vf();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ls */
    public Map<String, Integer> m41493ls() {
        return this.f39399po;
    }

    /* JADX INFO: renamed from: x */
    public Map<String, Integer> m41537x() {
        return this.f39357ab;
    }

    /* JADX INFO: renamed from: yf */
    public int m41541yf() {
        return this.f39404sh;
    }

    /* JADX INFO: renamed from: d */
    public int m41467d() {
        return this.f39418yq;
    }

    /* JADX INFO: renamed from: or */
    public boolean m41501or() {
        C8651a.m40000a("TMe", "enable_bid_result_return = " + this.f39370em);
        C8651a.m40000a("TMe", "enable_bid_result_return_for_baidu = " + this.f39380if);
        return m41470dh() || m41490kn();
    }

    /* JADX INFO: renamed from: dh */
    public boolean m41470dh() {
        return this.f39370em == 1 && this.f39380if == 1;
    }

    /* JADX INFO: renamed from: kn */
    public boolean m41490kn() {
        return this.f39370em == 1 && this.f39380if == 2;
    }

    /* JADX INFO: renamed from: hz */
    public boolean m41482hz() {
        C8651a.m40000a("TMe", "enable_bid_result_return = " + this.f39370em);
        C8651a.m40000a("TMe", "enable_bid_result_return_for_ks = " + this.f39394o);
        return this.f39370em == 1 && this.f39394o == 1;
    }
}
