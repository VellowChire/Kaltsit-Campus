package com.byazt.zui;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.cxp.C7464vf;
import com.byazt.gfo.C7967vf;
import com.byazt.kow.C8665a;
import com.byazt.kow.C8668vf;
import com.byazt.mad.C8891dt;
import com.byazt.mrm.C8985t;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7093m;
import com.byazt.p290bv.C7284i;
import com.byazt.p290bv.C7285t;
import com.byazt.p337dw.C7578vf;
import com.byazt.p399gv.C8069ju;
import com.byazt.p399gv.C8075y;
import com.byazt.p412hj.C8135vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p763xd.C10663a;
import com.byazt.p763xd.C10664dt;
import com.byazt.p763xd.C10665fo;
import com.byazt.p763xd.C10674z;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11135p;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wft.C10438t;
import com.byazt.wuu.C10556t;
import com.byazt.xjb.C10735vf;
import com.byazt.zjs.C11074a;
import com.byazt.zui.AbstractC11212w;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zui.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 62, 120})
public class C11209mj extends AbstractC11212w {

    /* JADX INFO: renamed from: fo */
    public volatile Set<String> f51327fo;

    /* JADX INFO: renamed from: tn */
    public volatile C7284i<Boolean> f51336tn;

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f51337y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public volatile C8891dt f51334mj = null;

    /* JADX INFO: renamed from: g */
    public volatile int f51328g = -5;

    /* JADX INFO: renamed from: z */
    public volatile boolean f51338z = false;

    /* JADX INFO: renamed from: l */
    public final long f51332l = System.currentTimeMillis();

    /* JADX INFO: renamed from: ju */
    public volatile boolean f51331ju = false;

    /* JADX INFO: renamed from: h */
    public volatile boolean f51329h = false;

    /* JADX INFO: renamed from: lg */
    public long f51333lg = -1;

    /* JADX INFO: renamed from: qa */
    public long f51335qa = -1;

    /* JADX INFO: renamed from: cz */
    public long f51326cz = -1;

    /* JADX INFO: renamed from: jq */
    public boolean f51330jq = false;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f51325c = new AtomicInteger(0);

    public C11209mj() {
        if (C8075y.m36208vf()) {
            C8075y.m36201dt(new Runnable() { // from class: com.byazt.zui.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C11209mj.this.m54994g();
                }
            });
        } else {
            m54994g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m54994g() {
        m54995h();
        C9420y.m44864qa().m44950vf("com.byted.live.lite", m55003t(C8069ju.m36161a("com.byted.live.lite")), this.f51372i, null);
        if (!C9390c.m44357a().m52365rb()) {
            this.f51328g = -4;
            C8826qa.m41121a(C8985t.TAG, "forbiddom init live");
        } else {
            m54993fo();
            this.f51333lg = C9389a.m44356vf().get("live_last_init_time", 0L);
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m54993fo() {
        if (this.f51331ju) {
            C8826qa.m41136vf(C8985t.TAG, "tryLoad saas hasLoaded");
            return;
        }
        if (!m54999l()) {
            C8826qa.m41136vf(C8985t.TAG, "tryLoad saas failed mHasSaasMetaClicked = " + this.f51338z);
        } else {
            this.f51331ju = true;
            C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.zui.mj.2
                @Override // java.lang.Runnable
                public void run() {
                    C10182i.m49719a(new AbstractRunnableC10183mj("doInitLive") { // from class: com.byazt.zui.mj.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C11209mj.this.m54998ju();
                        }
                    });
                }
            }, m55015z());
        }
    }

    /* JADX INFO: renamed from: z */
    private long m55015z() {
        C10663a c10663aM52358qh = C9390c.m44357a().m52358qh();
        long jM52097a = C10664dt.f48620vf;
        if (c10663aM52358qh != null) {
            jM52097a = c10663aM52358qh.m52097a();
        }
        if (System.currentTimeMillis() - this.f51332l > jM52097a) {
            return 0L;
        }
        return jM52097a;
    }

    /* JADX INFO: renamed from: l */
    private boolean m54999l() {
        if (C9420y.m44864qa().m44898g() && this.f51334mj == null) {
            return false;
        }
        C10663a c10663aM52358qh = C9390c.m44357a().m52358qh();
        if (c10663aM52358qh != null) {
            if (c10663aM52358qh.m52099i()) {
                return this.f51338z;
            }
            return true;
        }
        if (C10664dt.f48616a) {
            return this.f51338z;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ju */
    public void m54998ju() {
        Object objApply;
        C8826qa.m41136vf(C8985t.TAG, "doInitLive");
        this.f51326cz = SystemClock.elapsedRealtime();
        if (this.f51370vf == null) {
            this.f51370vf = C9420y.m44864qa().m44958w(2);
        }
        if (this.f51370vf != null) {
            this.f51370vf.apply(C9289dt.m43885vf().m43888vf(9).m43890vf(Void.class).m43889vf(0, new C8135vf(this)).m43887a());
        } else {
            C8826qa.m41121a(C8985t.TAG, "No bridge for live");
        }
        Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
        if (functionM44907jr != null && (objApply = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, "com.byted.live.lite").m43887a())) != null && ((Boolean) objApply).booleanValue() && this.f51328g != 2) {
            this.f51328g = 1;
        }
        C10438t.m50957t(21, mo54960a() > 0 ? "1" : "0");
        C10438t.m50957t(20, mo54960a() == 2 ? "1" : "0");
    }

    /* JADX INFO: renamed from: h */
    private void m54995h() {
        Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
        if (functionM44907jr == null) {
            return;
        }
        mo55023a_((String) m55006vf(functionM44907jr, 8, String.class));
    }

    /* JADX INFO: renamed from: vf */
    private <T> T m55006vf(Function<SparseArray<Object>, Object> function, int i, Class<T> cls) {
        T t = (T) function.apply(C9289dt.m43885vf().m43888vf(i).m43890vf((Class<?>) cls).m43889vf(0, "com.byted.live.lite").m43887a());
        if (t != null) {
            return t;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private String m55003t(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54973vf() {
        if (C10665fo.m52105dt() && this.f51337y.get()) {
            if (this.f51328g != -3) {
                return;
            }
        } else if (this.f51337y.get()) {
            C8826qa.m41121a(C8985t.TAG, "already init!");
            return;
        }
        if (C10665fo.m52105dt()) {
            if (!this.f51329h) {
                C8826qa.m41121a(C8985t.TAG, "plugin not Load! " + this.f51328g);
                return;
            }
        } else if (this.f51328g != 5) {
            C8826qa.m41121a(C8985t.TAG, "plugin not Load! " + this.f51328g);
            return;
        }
        if (this.f51328g == 2) {
            C8826qa.m41121a(C8985t.TAG, "init started or successed:" + this.f51328g);
            return;
        }
        if (!m55000lg()) {
            C8826qa.m41121a(C8985t.TAG, "init live failed！ not valid env！");
            return;
        }
        if (!C8665a.m40102t(this.f51372i)) {
            C8665a.m40101dt(this.f51372i);
            return;
        }
        this.f51330jq = C8069ju.m36174y("com.byted.live.lite");
        this.f51335qa = SystemClock.elapsedRealtime();
        this.f51337y.set(true);
        C8665a.m40104vf(this.f51372i);
        this.f51328g = 4;
        if (this.f51370vf != null) {
            C8826qa.m41136vf(C8985t.TAG, "liveSDkBridge init invoke 5500");
            this.f51370vf.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Void.class).m43889vf(0, m55001qa()).m43887a());
            this.f51325c.incrementAndGet();
            m54997jq();
        }
        C8665a.m40100a(this.f51372i);
    }

    /* JADX INFO: renamed from: lg */
    private boolean m55000lg() {
        try {
            if (C9414td.f41929dt >= 7000) {
                int iM36168t = Integer.parseInt(this.f51372i.replaceAll("\\.", ""));
                if (iM36168t == 0) {
                    iM36168t = C8069ju.m36168t("com.byted.live.lite");
                }
                if (iM36168t <= 211413) {
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        C10674z c10674zM44357a = C9390c.m44357a();
        C7093m c7093mM52276gm = c10674zM44357a.m52276gm();
        int iM41948a = C9420y.m44864qa().m44928pw().m41948a();
        return (c7093mM52276gm == null || !c7093mM52276gm.m28571i() || !c10674zM44357a.m52365rb() || iM41948a == 4 || iM41948a == 5) ? false : true;
    }

    /* JADX INFO: renamed from: qa */
    private Map m55001qa() {
        JSONObject jSONObjectM52100t;
        String strM54455a;
        Map map = new HashMap();
        map.put("app_name", C9390c.getContext().getPackageName());
        C7093m c7093mM52276gm = C9390c.m44357a().m52276gm();
        if (c7093mM52276gm != null) {
            map.put(C3719b.f5160z0, c7093mM52276gm.m28572t());
            map.put("p_secret", c7093mM52276gm.m28570dt());
            map.put("g_appid", String.valueOf(c7093mM52276gm.m28567a()));
        }
        map.put("channel", "csj_channel");
        map.put("debug", Boolean.valueOf(C8826qa.m41130t()));
        map.put("ec_host_appid", "1371");
        HashMap map2 = new HashMap();
        map2.put("device_score", C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt()));
        if (!C9420y.m44864qa().m44919mj()) {
            map2.put("enable_init_oaid", "false");
        }
        if (!C9420y.m44864qa().m44908ju()) {
            map2.put("can_use_ip", "false");
        }
        if (!C9420y.m44864qa().m44888dt()) {
            map2.put("can_use_sensor", "false");
        }
        if (C9420y.m44864qa().m44898g()) {
            String oaid = ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false);
            if (C10096vf.m49114t() && !TextUtils.isEmpty(oaid)) {
                map2.remove("enable_init_oaid");
                strM54455a = C11135p.m54456a(oaid);
            } else {
                strM54455a = C11135p.m54455a(this.f51334mj);
            }
            if (!TextUtils.isEmpty(strM54455a)) {
                map2.put("oaid_object", strM54455a);
            }
        }
        C10663a c10663aM52358qh = C9390c.m44357a().m52358qh();
        if (c10663aM52358qh != null) {
            boolean zM52102vf = c10663aM52358qh.m52102vf();
            C8826qa.m41138vf(C8985t.TAG, "INIT_SUB_PROCESS=", Boolean.valueOf(zM52102vf));
            map.put("sub_process", Boolean.valueOf(zM52102vf));
        }
        map.put("c_control", C9420y.m44864qa().m44880cz());
        C10663a c10663aM52358qh2 = C9390c.m44357a().m52358qh();
        if (c10663aM52358qh2 != null && (jSONObjectM52100t = c10663aM52358qh2.m52100t()) != null) {
            Iterator<String> itKeys = jSONObjectM52100t.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, String.valueOf(jSONObjectM52100t.opt(next)));
            }
            map.put("live_tob_init_extra", map2);
        } else {
            m55014vf(map, map2);
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    private void m55014vf(Map map, Map<String, Object> map2) {
        map2.put("allow_apm_init", C10664dt.f48619t);
        map2.put("allow_npth_init", C10664dt.f48617dt);
        map2.put("allow_vlog_init", C10664dt.f48618i);
        map2.put("sec_init_use_thread", C10664dt.f48621w);
        map.put("live_tob_init_extra", map2);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: a */
    public int mo54960a() {
        return this.f51328g;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: dt */
    public void mo54963dt() {
        if (this.f51370vf == null || !mo54979w()) {
            return;
        }
        m54986a("warmingUpBeforeEnter");
    }

    /* JADX INFO: renamed from: a */
    private Object m54986a(String str) {
        if (this.f51328g != 2) {
            C8826qa.m41121a(C8985t.TAG, "callSimpleExpandMethod " + str + " failed for plugin state = " + this.f51328g);
            return null;
        }
        HashMap map = new HashMap();
        map.put("expand_method_name", str);
        if (this.f51370vf != null) {
            return this.f51370vf.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Void.class).m43889vf(0, map).m43887a());
        }
        return null;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: i */
    public int mo54964i() {
        Object objM54986a;
        return (this.f51370vf != null && mo54979w() && (objM54986a = m54986a("hasAuthenticated")) != null && (objM54986a instanceof Boolean) && ((Boolean) objM54986a).booleanValue()) ? 2 : 1;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: w */
    public boolean mo54979w() {
        return this.f51328g == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m54989cz() {
        Object objM54986a = m54986a("getLiveSdkConfig");
        if (objM54986a == null || !(objM54986a instanceof JSONObject)) {
            return;
        }
        this.f51369t = (JSONObject) objM54986a;
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: y */
    public JSONObject mo54980y() {
        return this.f51369t;
    }

    /* JADX INFO: renamed from: vf */
    public void m55018vf(int i, String str, boolean z, boolean z2) {
        int i2 = this.f51328g;
        this.f51328g = i;
        if (i == -3) {
            if (!z && this.f51328g != i2) {
                m55013vf(str, z2, false);
            }
            m55004t(str);
            return;
        }
        if (i == 5) {
            this.f51329h = true;
            return;
        }
        if (i == 1) {
            C10438t.m50957t(21, "1");
            return;
        }
        if (i != 2) {
            return;
        }
        m55005tn();
        this.f51333lg = SystemClock.elapsedRealtime();
        if (!z && this.f51328g != i2) {
            m55013vf(str, z2, true);
        }
        C10438t.m50957t(21, "1");
        C10438t.m50957t(20, "1");
        m54995h();
        m54989cz();
        C9389a.m44356vf().put("live_last_init_time", this.f51333lg);
    }

    /* JADX INFO: renamed from: vf */
    private void m55013vf(String str, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msg", str);
            jSONObject.putOpt("has_install", Boolean.valueOf(this.f51330jq));
            jSONObject.putOpt("fake_init", Boolean.valueOf(z));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            jSONObject.putOpt("init_cost", Long.valueOf(jElapsedRealtime - this.f51335qa));
            jSONObject.putOpt("cost", Long.valueOf(jElapsedRealtime - this.f51326cz));
            jSONObject.putOpt("success", Boolean.valueOf(z2));
            jSONObject.putOpt("init_max_count", Integer.valueOf(C10665fo.m52103a()));
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C7464vf.m31827t());
            jSONObject.put(C4589n.b.f12144h, this.f51325c.get());
            jSONObject.putOpt("live_plugin_version", this.f51372i);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53448dt(jSONObject);
    }

    /* JADX INFO: renamed from: jq */
    private void m54997jq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("init_max_count", Integer.valueOf(C10665fo.m52103a()));
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C7464vf.m31827t());
            jSONObject.putOpt("has_install", Boolean.valueOf(this.f51330jq));
            jSONObject.put(C4589n.b.f12144h, this.f51325c.get());
            jSONObject.putOpt("live_plugin_version", this.f51372i);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53452i(jSONObject);
    }

    /* JADX INFO: renamed from: t */
    private void m55004t(String str) {
        if (C10665fo.m52105dt() && !TextUtils.isEmpty(str)) {
            if (str.contains("UnknownHostException") || str.contains("SocketException")) {
                if (((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRealNetworkType(0L) == 0) {
                    C7285t.m30305vf().m30308vf(new AnonymousClass3());
                } else if (this.f51336tn == null) {
                    this.f51336tn = new C7284i.vf(new Callable<Boolean>() { // from class: com.byazt.zui.mj.4
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public Boolean call() throws Exception {
                            C10182i.m49719a(new AbstractRunnableC10183mj("live pl retry") { // from class: com.byazt.zui.mj.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C11209mj.this.f51337y.set(false);
                                    C11209mj.this.mo54973vf();
                                }
                            });
                            return Boolean.FALSE;
                        }
                    }).m30297vf(10000L).m30296vf(C10665fo.m52103a()).m30298vf();
                    this.f51336tn.m30286a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.zui.mj$3, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 62, 763})
    public class AnonymousClass3 implements C7285t.a {
        public AnonymousClass3() {
        }

        @Override // com.byazt.p290bv.C7285t.a
        /* JADX INFO: renamed from: vf */
        public void mo30310vf() throws Exception {
            if (C11209mj.this.f51328g != -3) {
                return;
            }
            C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.zui.mj.3.1
                @Override // java.lang.Runnable
                public void run() {
                    C10182i.m49719a(new AbstractRunnableC10183mj("live pl retry") { // from class: com.byazt.zui.mj.3.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C11209mj.this.f51328g != -3) {
                                return;
                            }
                            C11209mj.this.f51337y.set(false);
                            C11209mj.this.mo54973vf();
                        }
                    });
                }
            }, 10000L);
        }
    }

    /* JADX INFO: renamed from: tn */
    private void m55005tn() {
        if (C10665fo.m52105dt() && this.f51336tn != null) {
            this.f51336tn.m30287t();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m55020vf(boolean z, String str) {
        String str2;
        C11074a c11074a;
        C8075y.m36204vf(new AbstractRunnableC10183mj("getLiveSdk") { // from class: com.byazt.zui.mj.5
            @Override // java.lang.Runnable
            public void run() {
                C11209mj.this.m54989cz();
            }
        });
        if (this.f51373w != null && this.f51373w.get() != null) {
            C8567dt.m39475vf(z ? 2 : 1, this.f51368a != null ? this.f51368a : "", this.f51373w.get());
        }
        if (!z || (str2 = this.f51371dt) == null || (c11074a = (C11074a) C9407ot.m44698vf(str2, C11074a.class)) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("open_uid", str);
        c11074a.m54026vf(1, map);
        m55007vf(10002, this.f51371dt);
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m55007vf(int i, String str) {
        JSONObject jSONObjectM54987a = m54987a(i, str);
        if (jSONObjectM54987a != null) {
            try {
                jSONObjectM54987a.putOpt("status", 1);
            } catch (JSONException unused) {
            }
            C7088k c7088k = this.f51373w.get();
            if (c7088k != null) {
                C7967vf.m35519vf(str, c7088k.mo28171dt() + "_" + i);
            }
        }
        return jSONObjectM54987a;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m54987a(int i, String str) {
        C7074f c7074fMo28533z;
        JSONArray jSONArrayM27836y;
        if (this.f51373w != null && this.f51373w.get() != null) {
            C7088k c7088k = this.f51373w.get();
            if (TextUtils.equals(c7088k.mo28330ot(), str) && (c7074fMo28533z = c7088k.mo28533z()) != null && (jSONArrayM27836y = c7074fMo28533z.m27836y()) != null && jSONArrayM27836y.length() != 0) {
                int length = jSONArrayM27836y.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayM27836y.optJSONObject(i2);
                    if (jSONObjectOptJSONObject.optInt("type") == i) {
                        return jSONObjectOptJSONObject;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m55019vf(Map<String, String> map) {
        String str = map.get("label");
        final String str2 = map.get("req_id");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!m54992dt(str)) {
            C8826qa.m41121a(C8985t.TAG, "not valid label " + str);
            return;
        }
        C7088k c7088k = this.f51373w != null ? this.f51373w.get() : null;
        final String str3 = map.get(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        InterfaceC10342vf interfaceC10342vf = new InterfaceC10342vf() { // from class: com.byazt.zui.mj.6
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(str3);
                jSONObject2.put("req_id", str2);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        };
        if (c7088k != null) {
            C8567dt.m39492vf(c7088k, this.f51368a, str, interfaceC10342vf);
            String strMo28151cp = c7088k.mo28151cp();
            if (TextUtils.equals(strMo28151cp, str2)) {
                return;
            }
            m55012vf(str2, str, "mate req is " + strMo28151cp);
            return;
        }
        new C8573vf.vf().m39625vf(this.f51368a).m39620a(str).m39627vf(interfaceC10342vf);
        m55012vf(str2, str, TTAdConstant.MATE_IS_NULL_MSG);
    }

    /* JADX INFO: renamed from: vf */
    private void m55012vf(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("req_id", str);
            jSONObject.putOpt("label", str2);
            jSONObject.putOpt("mesage", str3);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("reportPangleEvent", jSONObject, (Throwable) null);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m54992dt(String str) {
        if (str.startsWith("csj_saas")) {
            return true;
        }
        if (this.f51327fo == null) {
            this.f51327fo = new HashSet(11);
            this.f51327fo.add("saas_easyplayable");
            this.f51327fo.add("real_auth_status");
            this.f51327fo.add("live_panel");
            this.f51327fo.add("live_exit");
            this.f51327fo.add("mnpl_user_close");
            this.f51327fo.add("clickarea");
            this.f51327fo.add("enterSection");
            this.f51327fo.add("mini_playable_real_show");
            this.f51327fo.add("mnpl_user_close");
            this.f51327fo.add("mnpl_sdk_lifecycle_status");
        }
        return this.f51327fo.contains(str);
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: t */
    public void mo54967t(InterfaceC10279g interfaceC10279g) {
        if (interfaceC10279g == null || this.f51338z || !m54991dt(interfaceC10279g)) {
            return;
        }
        this.f51338z = true;
        m54994g();
    }

    /* JADX INFO: renamed from: dt */
    private boolean m54991dt(InterfaceC10279g interfaceC10279g) {
        JSONObject jSONObjectMo28351q_ = interfaceC10279g.mo28351q_();
        if (jSONObjectMo28351q_ == null) {
            return false;
        }
        if (jSONObjectMo28351q_.optInt("landing_type", 0) != 4 && TextUtils.isEmpty(interfaceC10279g.mo28200fo())) {
            return C8668vf.m40111vf(interfaceC10279g);
        }
        return true;
    }

    @Override // com.byazt.zui.AbstractC11212w, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public int mo54971vf(final InterfaceC10279g interfaceC10279g, final InterfaceC11210t interfaceC11210t, final String str, final Map<String, Object> map) {
        String str2;
        if (interfaceC10279g == null) {
            return 0;
        }
        final String strMo28396t_ = interfaceC10279g.mo28396t_();
        if (TextUtils.isEmpty(strMo28396t_)) {
            return 0;
        }
        if (this.f51328g != 2) {
            return -1;
        }
        this.f51368a = str;
        this.f51373w = new SoftReference<>(C10556t.m51574vf(interfaceC10279g, map));
        C7068dd c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
        if (2 == mo54964i() || c7068ddMo28114C_ == null) {
            str2 = strMo28396t_;
        } else {
            boolean z = c7068ddMo28114C_.m27746dt() == 1;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final boolean z2 = z;
            if (m55037vf(interfaceC10279g, new AbstractC11212w.vf() { // from class: com.byazt.zui.mj.7
                @Override // com.byazt.zui.AbstractC11212w.vf
                /* JADX INFO: renamed from: vf */
                public void mo55021vf(boolean z3) {
                    boolean z4;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        C11209mj.this.m55009vf(interfaceC10279g, interfaceC11210t, strMo28396t_, z3, z2, str, 1, map);
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    C10944h.m53426vf().m53471vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), System.currentTimeMillis() - jCurrentTimeMillis, z3, z4);
                }
            }, true, map)) {
                long jM27747i = c7068ddMo28114C_.m27747i();
                if (jM27747i > 0) {
                    final boolean z3 = z;
                    C8811fo.m40998a().postDelayed(new Runnable() { // from class: com.byazt.zui.mj.8
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                C11209mj.this.m55009vf(interfaceC10279g, interfaceC11210t, strMo28396t_, false, z3, str, 2, map);
                            }
                        }
                    }, jM27747i);
                }
                return 2;
            }
            str2 = strMo28396t_;
        }
        int iMo54972vf = mo54972vf(str2);
        m55008vf(iMo54972vf, interfaceC10279g, false, 0);
        return iMo54972vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m55009vf(InterfaceC10279g interfaceC10279g, InterfaceC11210t interfaceC11210t, String str, boolean z, boolean z2, String str2, int i, Map<String, Object> map) {
        int iMo54972vf = mo54972vf(str);
        C8826qa.m41136vf(C8985t.TAG, "auth result:" + z + ", schema handle:" + iMo54972vf);
        m55008vf(iMo54972vf, interfaceC10279g, z, i);
        if (iMo54972vf != 1) {
            if (interfaceC11210t != null) {
                interfaceC11210t.mo35731vf(iMo54972vf);
            }
        } else {
            if (z || !z2) {
                return;
            }
            new C7578vf().m32425vf(str2).m32426vf(C9390c.getContext(), map, interfaceC10279g);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55008vf(int i, InterfaceC10279g interfaceC10279g, boolean z, int i2) {
        if (interfaceC10279g == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("handle_result", Integer.valueOf(i));
            jSONObject.put("req_id", interfaceC10279g.mo28151cp());
            jSONObject.put("auth", z);
            C7068dd c7068ddMo28114C_ = interfaceC10279g.mo28114C_();
            if (c7068ddMo28114C_ != null) {
                jSONObject.put("saas_info", c7068ddMo28114C_.m27749vf());
            }
            jSONObject.put("status", i2);
            jSONObject.put("ext", interfaceC10279g.mo28488w_());
            jSONObject.put("ec_scheme", interfaceC10279g.mo28396t_());
        } catch (Exception unused) {
        }
        C10944h.m53426vf().m53444a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m55016a(Map<String, String> map) {
        C11074a c11074a;
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("type");
        String str2 = map.get("status");
        String str3 = map.get("open_uid");
        String str4 = map.get("task_key");
        if ("1".equals(str2) && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObjectOptJSONObject = m54987a(Integer.parseInt(str), str4).optJSONObject("extra");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject.optString("callback");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strOptString);
                if (TextUtils.isEmpty(jSONObject.optString("name")) || (c11074a = (C11074a) C9407ot.m44698vf(this.f51371dt, C11074a.class)) == null) {
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("open_uid", str3);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject.opt(next));
                }
                c11074a.m54026vf(3, map2);
                return;
            } catch (Exception e) {
                C8826qa.m41122a(C8985t.TAG, "onTaskFinish parse extra error", e);
                return;
            }
        }
        C8826qa.m41121a(C8985t.TAG, "onTaskFinish status is :" + str2);
    }

    /* JADX INFO: renamed from: t */
    public void m55017t(Map<String, String> map) {
        C11074a c11074a = (C11074a) C9407ot.m44698vf(this.f51371dt, C11074a.class);
        if (c11074a == null) {
            return;
        }
        c11074a.m54026vf(4, map);
    }

    @Override // com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: vf */
    public void mo54974vf(C8891dt c8891dt) {
        this.f51334mj = c8891dt;
        m54994g();
    }

    @Override // com.byazt.zui.AbstractC11211vf, com.byazt.zui.InterfaceC11207dt
    /* JADX INFO: renamed from: t */
    public long mo54966t() {
        return this.f51333lg;
    }
}
