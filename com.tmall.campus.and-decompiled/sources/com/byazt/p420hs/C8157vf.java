package com.byazt.p420hs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.evl.C7715vf;
import com.byazt.p284bn.C7255t;
import com.byazt.p478ke.C8601vf;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p551nt.C9240p;
import com.byazt.p551nt.C9245tn;
import com.byazt.p562oh.C9289dt;
import com.byazt.p567om.C9315i;
import com.byazt.p576oz.C9425i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10163h;
import com.byazt.p688tw.C10172w;
import com.byazt.p767xh.C10726dt;
import com.byazt.p824zu.InterfaceC11205vf;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 900, 16})
public class C8157vf {

    /* JADX INFO: renamed from: m */
    public static final C8157vf f35509m = new C8157vf();

    /* JADX INFO: renamed from: a */
    public String[] f35510a;

    /* JADX INFO: renamed from: ab */
    public long f35511ab;

    /* JADX INFO: renamed from: bp */
    public C10163h f35512bp;

    /* JADX INFO: renamed from: dt */
    public String f35516dt;

    /* JADX INFO: renamed from: e */
    public boolean f35517e;

    /* JADX INFO: renamed from: f */
    public final Map<String, Float> f35518f;

    /* JADX INFO: renamed from: fj */
    public C7255t f35519fj;

    /* JADX INFO: renamed from: fo */
    public String f35520fo;

    /* JADX INFO: renamed from: g */
    public boolean f35521g;

    /* JADX INFO: renamed from: gn */
    public String f35522gn;

    /* JADX INFO: renamed from: ju */
    public String f35526ju;

    /* JADX INFO: renamed from: k */
    public int[] f35527k;

    /* JADX INFO: renamed from: l */
    public String f35528l;

    /* JADX INFO: renamed from: mg */
    public boolean f35530mg;

    /* JADX INFO: renamed from: mp */
    public final Map<String, Integer> f35532mp;

    /* JADX INFO: renamed from: n */
    public InterfaceC11205vf f35533n;

    /* JADX INFO: renamed from: p */
    public List<String> f35535p;

    /* JADX INFO: renamed from: po */
    public Object f35536po;

    /* JADX INFO: renamed from: pw */
    public JSONObject f35537pw;

    /* JADX INFO: renamed from: r */
    public boolean f35539r;

    /* JADX INFO: renamed from: s */
    public PluginValueSet f35540s;

    /* JADX INFO: renamed from: t */
    public String f35541t;

    /* JADX INFO: renamed from: td */
    public String f35542td;

    /* JADX INFO: renamed from: tn */
    public C10172w f35543tn;

    /* JADX INFO: renamed from: ww */
    public boolean f35546ww;

    /* JADX INFO: renamed from: y */
    public String f35548y;

    /* JADX INFO: renamed from: yz */
    public boolean f35549yz;

    /* JADX INFO: renamed from: z */
    public Map<String, String> f35550z;

    /* JADX INFO: renamed from: vf */
    public int f35544vf = 0;

    /* JADX INFO: renamed from: i */
    public boolean f35524i = true;

    /* JADX INFO: renamed from: w */
    public boolean f35545w = false;

    /* JADX INFO: renamed from: mj */
    public boolean f35531mj = false;

    /* JADX INFO: renamed from: h */
    public Set<String> f35523h = new HashSet();

    /* JADX INFO: renamed from: lg */
    public Map<String, Map<String, String>> f35529lg = new HashMap();

    /* JADX INFO: renamed from: qa */
    public Map<String, Map<String, String>> f35538qa = new HashMap();

    /* JADX INFO: renamed from: cz */
    public boolean f35515cz = false;

    /* JADX INFO: renamed from: jq */
    public final Map<String, Object> f35525jq = new C9245tn();

    /* JADX INFO: renamed from: c */
    public long f35513c = -1;

    /* JADX INFO: renamed from: ot */
    public Map<String, Object> f35534ot = new ConcurrentHashMap();

    /* JADX INFO: renamed from: cp */
    public Map<String, Object> f35514cp = new ConcurrentHashMap();

    /* JADX INFO: renamed from: xj */
    public int f35547xj = -1;

    /* JADX INFO: renamed from: vf */
    public void m36923vf(boolean z) {
        this.f35515cz = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36926vf() {
        return this.f35515cz;
    }

    /* JADX INFO: renamed from: a */
    public C7255t m36869a() {
        if (this.f35519fj == null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            C9315i.m44013vf(c9289dtM43885vf);
            this.f35519fj = C7255t.m30021vf(c9289dtM43885vf.m43887a());
        }
        return this.f35519fj;
    }

    /* JADX INFO: renamed from: vf */
    public void m36919vf(String str, float f) {
        this.f35518f.put(str, Float.valueOf(f));
    }

    /* JADX INFO: renamed from: vf */
    public float m36912vf(String str) {
        return this.f35518f.get(str).floatValue();
    }

    /* JADX INFO: renamed from: vf */
    public void m36914vf(long j) {
        C8601vf.m39800vf().m39809vf(j);
    }

    /* JADX INFO: renamed from: t */
    public long m36906t() {
        long j = this.f35513c;
        if (j != -1) {
            return j;
        }
        long jM39801a = C8601vf.m39800vf().m39801a();
        this.f35513c = jM39801a;
        return jM39801a;
    }

    private C8157vf() {
        HashMap map = new HashMap();
        this.f35532mp = map;
        this.f35518f = new ConcurrentHashMap();
        if (C8155a.m36855a().m41542yq()) {
            map.put(MediationConstant.KEY_USE_POLICY_AD_GAP, 1);
            map.put(MediationConstant.KEY_USE_POLICY_AD_LOAD, 1);
            map.put(MediationConstant.KEY_USE_POLICY_SECTION_ID, 1);
            map.put("pageId", 1);
            map.put("custom", 1);
        }
    }

    /* JADX INFO: renamed from: dt */
    public Map<String, Integer> m36877dt() {
        return this.f35532mp;
    }

    /* JADX INFO: renamed from: i */
    public long m36888i() {
        return this.f35511ab;
    }

    /* JADX INFO: renamed from: a */
    public void m36870a(long j) {
        this.f35511ab = j;
    }

    /* JADX INFO: renamed from: w */
    public String m36927w() {
        return this.f35522gn;
    }

    /* JADX INFO: renamed from: a */
    public void m36871a(String str) {
        this.f35522gn = str;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m36897mj() {
        return this.f35521g;
    }

    /* JADX INFO: renamed from: a */
    public void m36873a(boolean z) {
        this.f35521g = z;
    }

    /* JADX INFO: renamed from: y */
    public String m36932y() {
        Context context = C8155a.getContext();
        if (context == null) {
            return null;
        }
        if ((!"com.union_test.toutiao".equals(context.getPackageName()) || !"5001121".equals(this.f35541t)) && (!"com.bytedance.mediation_demo".equals(context.getPackageName()) || !"5001121".equals(this.f35541t))) {
            return null;
        }
        try {
            return C10726dt.m52709vf(null, "gm_tt_mediation_ppe_info").getString("tt_ppe_content", "");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m36885g() {
        Context context = C8155a.getContext();
        return context != null && "com.bytedance.mediation_demo_csj".equals(context.getPackageName()) && m36936z();
    }

    /* JADX INFO: renamed from: fo */
    public boolean m36883fo() {
        try {
            if ("com.msdk.qa.monkey".equals(C8155a.getContext().getPackageName())) {
                return "5001121".equals(this.f35541t);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m36936z() {
        String path = C8821mj.m41056dt(C8155a.getContext(), false, null).getPath();
        if (this.f35547xj < 0) {
            if (new File(path + "/e2e.text").exists()) {
                this.f35547xj = 1;
            } else {
                this.f35547xj = 0;
            }
        }
        return this.f35547xj > 0;
    }

    /* JADX INFO: renamed from: l */
    public static C8157vf m36867l() {
        return f35509m;
    }

    /* JADX INFO: renamed from: ju */
    public String m36892ju() {
        return this.f35541t;
    }

    /* JADX INFO: renamed from: t */
    public void m36907t(String str) {
        m36866g(str);
        this.f35541t = str;
    }

    /* JADX INFO: renamed from: t */
    public void m36909t(boolean z) {
        this.f35539r = z;
    }

    /* JADX INFO: renamed from: h */
    public boolean m36887h() {
        return this.f35539r;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m36893lg() {
        return this.f35531mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m36879dt(boolean z) {
        this.f35531mj = z;
    }

    /* JADX INFO: renamed from: dt */
    public void m36878dt(String str) {
        this.f35548y = str;
    }

    /* JADX INFO: renamed from: qa */
    public String m36903qa() {
        return this.f35520fo;
    }

    /* JADX INFO: renamed from: i */
    public void m36889i(String str) {
        this.f35520fo = str;
    }

    /* JADX INFO: renamed from: cz */
    public Map<String, String> m36876cz() {
        return this.f35550z;
    }

    /* JADX INFO: renamed from: vf */
    public void m36921vf(Map<String, String> map) {
        this.f35550z = map;
    }

    /* JADX INFO: renamed from: jq */
    public String m36891jq() {
        return this.f35548y;
    }

    /* JADX INFO: renamed from: i */
    public void m36890i(boolean z) {
        this.f35524i = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m36924vf(int... iArr) {
        this.f35527k = iArr;
    }

    /* JADX INFO: renamed from: w */
    public void m36929w(boolean z) {
        this.f35545w = z;
    }

    /* JADX INFO: renamed from: tn */
    public String m36911tn() {
        return this.f35516dt;
    }

    /* JADX INFO: renamed from: vf */
    public static String m36868vf(Context context) {
        CharSequence applicationLabel;
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
            if (applicationInfo == null) {
                applicationLabel = "";
            } else {
                applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            }
            return (String) applicationLabel;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: w */
    public void m36928w(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m36868vf(C8155a.getContext());
        }
        this.f35516dt = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m36913vf(int i) {
        this.f35544vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m36925vf(String[] strArr) {
        this.f35510a = strArr;
    }

    /* JADX INFO: renamed from: g */
    private static void m36866g(String str) {
        C9240p.m43569vf(str, "appid不能为空");
    }

    /* JADX INFO: renamed from: c */
    public String m36874c() {
        if (!TextUtils.isEmpty(this.f35526ju)) {
            return this.f35526ju;
        }
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_tt_ad_mediation_sdk_sp");
        String string = interfaceC10751tM52709vf.getString("any_door_id", "");
        this.f35526ju = string;
        if (!TextUtils.isEmpty(string)) {
            return this.f35526ju;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        interfaceC10751tM52709vf.put("any_door_id", strValueOf);
        this.f35526ju = strValueOf;
        return strValueOf;
    }

    /* JADX INFO: renamed from: mj */
    public void m36895mj(String str) {
        this.f35528l = str;
    }

    /* JADX INFO: renamed from: ot */
    public C10172w m36899ot() {
        return this.f35543tn;
    }

    /* JADX INFO: renamed from: vf */
    public void m36915vf(C10172w c10172w, boolean z) {
        boolean zEquals;
        if (!z) {
            C10172w c10172w2 = this.f35543tn;
            if (c10172w2 == null && c10172w == null) {
                zEquals = true;
            } else {
                zEquals = (c10172w2 == null || c10172w == null) ? false : c10172w2.equals(c10172w);
            }
            this.f35543tn = c10172w;
            if (zEquals) {
                return;
            }
            C8894a.m41370vf(C8155a.m36855a()).m41392vf().m41394vf(3, (JSONObject) null);
            return;
        }
        this.f35543tn = c10172w;
    }

    /* JADX INFO: renamed from: cp */
    public C10163h m36875cp() {
        if (this.f35512bp == null) {
            this.f35512bp = C10163h.m49554vf(m36867l().m36869a());
        }
        return this.f35512bp;
    }

    /* JADX INFO: renamed from: p */
    public void m36900p() {
        this.f35512bp = C10163h.m49554vf(m36867l().m36869a());
    }

    /* JADX INFO: renamed from: e */
    public Map<String, Object> m36880e() {
        return this.f35534ot;
    }

    /* JADX INFO: renamed from: a */
    public void m36872a(Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.f35534ot.putAll(map);
    }

    /* JADX INFO: renamed from: pw */
    public Map<String, Object> m36902pw() {
        return this.f35514cp;
    }

    /* JADX INFO: renamed from: t */
    public void m36908t(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f35514cp.putAll(map);
    }

    /* JADX INFO: renamed from: ww */
    public List<String> m36930ww() {
        return this.f35535p;
    }

    /* JADX INFO: renamed from: vf */
    public void m36920vf(List<String> list) {
        this.f35535p = list;
    }

    /* JADX INFO: renamed from: td */
    public boolean m36910td() {
        return this.f35517e;
    }

    /* JADX INFO: renamed from: mj */
    public void m36896mj(boolean z) {
        this.f35517e = z;
    }

    /* JADX INFO: renamed from: yz */
    public JSONObject m36935yz() {
        return this.f35537pw;
    }

    /* JADX INFO: renamed from: vf */
    public void m36922vf(JSONObject jSONObject) {
        this.f35537pw = jSONObject;
    }

    /* JADX INFO: renamed from: mg */
    public boolean m36894mg() {
        return this.f35546ww;
    }

    /* JADX INFO: renamed from: y */
    public void m36934y(boolean z) {
        this.f35546ww = z;
    }

    /* JADX INFO: renamed from: gn */
    public String m36886gn() {
        return this.f35542td;
    }

    /* JADX INFO: renamed from: y */
    public void m36933y(String str) {
        this.f35542td = str;
    }

    /* JADX INFO: renamed from: n */
    public boolean m36898n() {
        return this.f35549yz;
    }

    /* JADX INFO: renamed from: g */
    public void m36884g(boolean z) {
        this.f35549yz = z;
    }

    /* JADX INFO: renamed from: r */
    public boolean m36904r() {
        return this.f35530mg;
    }

    /* JADX INFO: renamed from: fo */
    public void m36882fo(boolean z) {
        this.f35530mg = z;
    }

    /* JADX INFO: renamed from: s */
    public Map<String, Object> m36905s() {
        this.f35525jq.put(MediationConstant.KEY_GM_USB, C9425i.m45005i());
        return this.f35525jq;
    }

    /* JADX INFO: renamed from: xj */
    public PluginValueSet m36931xj() {
        PluginValueSet pluginValueSet = this.f35540s;
        return pluginValueSet != null ? pluginValueSet : C7715vf.m33669vf().m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public void m36917vf(PluginValueSet pluginValueSet) {
        this.f35540s = pluginValueSet;
    }

    /* JADX INFO: renamed from: fj */
    public InterfaceC11205vf m36881fj() {
        return this.f35533n;
    }

    /* JADX INFO: renamed from: vf */
    public void m36916vf(InterfaceC11205vf interfaceC11205vf) {
        this.f35533n = interfaceC11205vf;
    }

    /* JADX INFO: renamed from: po */
    public Object m36901po() {
        return this.f35536po;
    }

    /* JADX INFO: renamed from: vf */
    public void m36918vf(Object obj) {
        this.f35536po = obj;
    }
}
