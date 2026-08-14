package com.byazt.p575oy;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.content.FileProvider;
import com.anythink.core.common.p117d.C4559i;
import com.baidu.mobads.sdk.api.AdSettings;
import com.byazt.aju.C6995a;
import com.byazt.ckr.C7386i;
import com.byazt.ckr.C7388vf;
import com.byazt.cxp.C7463t;
import com.byazt.cxp.C7464vf;
import com.byazt.erg.C7694vf;
import com.byazt.evl.C7715vf;
import com.byazt.eyk.C7723a;
import com.byazt.ezw.C7730t;
import com.byazt.kva.C8729t;
import com.byazt.mad.C8890a;
import com.byazt.ogx.C9285a;
import com.byazt.p256af.C6967i;
import com.byazt.p278bf.C7170a;
import com.byazt.p278bf.C7172g;
import com.byazt.p290bv.C7282a;
import com.byazt.p301ch.C7344a;
import com.byazt.p309cr.C7414a;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p346eh.C7632vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p353ep.C7670dt;
import com.byazt.p358ex.C7719dt;
import com.byazt.p364fe.C7763dt;
import com.byazt.p364fe.C7764t;
import com.byazt.p364fe.C7765vf;
import com.byazt.p377fu.C7884a;
import com.byazt.p399gv.C8076z;
import com.byazt.p406hd.C8111vf;
import com.byazt.p415hn.C8140vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8807cp;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p508lr.C8850a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9290i;
import com.byazt.p572os.C9366vf;
import com.byazt.p587pl.C9490i;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p644rz.C9860vf;
import com.byazt.p667sy.C10075vf;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10182i;
import com.byazt.p763xd.C10669mj;
import com.byazt.p763xd.C10673y;
import com.byazt.p763xd.C10674z;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p800yx.C11023vf;
import com.byazt.p809zf.C11066vf;
import com.byazt.p817zn.C11115cz;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11131mj;
import com.byazt.p817zn.C11133n;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11147xj;
import com.byazt.p817zn.C11150z;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.vev.C10324dt;
import com.byazt.wbk.C10407i;
import com.byazt.wft.C10438t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.yvs.C11009t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.kwad.sdk.api.KsAdSDK;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import kotlin.Result;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 15})
public final class C9413t implements Function<SparseArray<Object>, Object> {
    public static final int VALUE_SET_AD_CONFIG_BUILDER_TIME = 25;
    public static final int VALUE_SET_BOOST_INIT_START_TIME = 27;
    public static final int VALUE_SET_PANGLE_CALL_INIT_TIME = 24;
    public static final int VALUE_SET_PANGLE_INIT_START_TIME = 1;

    /* JADX INFO: renamed from: a */
    public static Boolean f41872a;

    /* JADX INFO: renamed from: vf */
    public static int f41873vf;

    /* JADX INFO: renamed from: w */
    public static AtomicBoolean f41874w;

    /* JADX INFO: renamed from: mj */
    public C7694vf f41877mj;

    /* JADX INFO: renamed from: t */
    public final C9421yz f41878t = new C9421yz();

    /* JADX INFO: renamed from: dt */
    public volatile boolean f41875dt = false;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f41876i = new AtomicBoolean(false);

    public C9413t(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER)) {
            return;
        }
        Serializable serializable = bundle.getSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER);
        if (serializable instanceof Function) {
            C8729t.m40463vf().m40482vf((Function<SparseArray<Object>, Object>) serializable);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m44746vf(C7765vf c7765vf, boolean z) {
        if (isDebug(c7765vf)) {
            C10438t.m50957t(1, z ? "1" : "0");
            m44743vf(c7765vf.m34181z());
            C10438t.m50950a(2, c7765vf.m34178vf());
            try {
                Thread.currentThread().getContextClassLoader().loadClass("com.bytedance.sdk.openadsdk.core.GlobalInfo");
                C10438t.m50957t(2, "0");
            } catch (Exception unused) {
                C10438t.m50957t(2, "1");
            }
            C10438t.m50950a(0, C9414td.f41932i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m44743vf(C7763dt c7763dt) {
        String str;
        String strTrim;
        String strTrim2;
        if (c7763dt == null || c7763dt.isDefaultController()) {
            c7763dt = C9420y.f42017vf;
        }
        C10438t.m50957t(19, c7763dt.isDefaultController() ? "1" : "0");
        C10438t.m50957t(7, String.valueOf(c7763dt.isCanUseLocation() ? 1 : 0));
        C7764t tTLocation = c7763dt.getTTLocation();
        String strTrim3 = "";
        if (tTLocation == null) {
            str = "";
        } else {
            str = tTLocation.m34160vf() + SymbolExpUtil.SYMBOL_COMMA + tTLocation.m34159a();
        }
        C10438t.m50957t(8, str);
        C10438t.m50957t(9, String.valueOf(c7763dt.isCanUsePhoneState() ? 1 : 0));
        String devImei = c7763dt.getDevImei();
        if (devImei == null) {
            strTrim = "";
        } else {
            strTrim = devImei.trim();
        }
        C10438t.m50957t(10, strTrim);
        C10438t.m50957t(11, String.valueOf(c7763dt.isCanUseWifiState() ? 1 : 0));
        C10438t.m50957t(12, String.valueOf(c7763dt.isCanUseWriteExternal() ? 1 : 0));
        C10438t.m50957t(17, String.valueOf(c7763dt.alist() ? 1 : 0));
        C10438t.m50957t(22, String.valueOf(c7763dt.isCanUseAndroidId() ? 1 : 0));
        if (C9414td.f41929dt >= 7000) {
            C10438t.m50957t(24, String.valueOf(c7763dt.isCanUseMessage() ? 1 : 0));
        }
        String macAddress = c7763dt.getMacAddress();
        if (macAddress == null) {
            strTrim2 = "";
        } else {
            strTrim2 = macAddress.trim();
        }
        C10438t.m50957t(18, strTrim2);
        try {
            if (c7763dt.getDevOaid() != null) {
                strTrim3 = c7763dt.getDevOaid().trim();
            }
            C10438t.m50957t(13, strTrim3);
        } catch (Exception unused) {
            C8826qa.m41126t("Get oaid from controller failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static int m44736t() {
        if (f41873vf == 0) {
            try {
                try {
                    int i = FileProvider.$r8$clinit;
                    f41873vf = 1;
                } catch (Throwable unused) {
                    f41873vf = -1;
                }
            } catch (Throwable unused2) {
                int i2 = FileProvider.$r8$clinit;
                f41873vf = 2;
            }
        }
        return f41873vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static boolean m44734dt() {
        if (f41872a == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                f41872a = Boolean.TRUE;
            } catch (Throwable unused) {
                f41872a = Boolean.FALSE;
            }
        }
        return f41872a.booleanValue();
    }

    public static boolean isDebug(C7765vf c7765vf) {
        AtomicBoolean atomicBoolean = f41874w;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        boolean z = c7765vf.m34180y() && C11131mj.m54436vf();
        f41874w = new AtomicBoolean(z);
        return z;
    }

    public boolean isInitSuccess() {
        return this.f41875dt;
    }

    public C9421yz getManager() {
        return this.f41878t;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init(final Context context, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final C7730t c7730t) {
        C7730t c7730t2;
        C9413t c9413t;
        long jElapsedRealtime;
        long jLongValue;
        String name;
        int priority;
        try {
            try {
                try {
                    jElapsedRealtime = pluginValueSet.longValue(1, SystemClock.elapsedRealtime());
                    jLongValue = pluginValueSet.longValue(27, 0L);
                } catch (Exception unused) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    jLongValue = 0;
                }
                final long jElapsedRealtime2 = jElapsedRealtime == 0 ? SystemClock.elapsedRealtime() : jElapsedRealtime;
                final long j = jLongValue <= 0 ? jElapsedRealtime : jLongValue;
                final C9391cp c9391cpM44363vf = C9391cp.m44363vf("duration");
                final C7765vf c7765vf = new C7765vf(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>());
                C9390c.m44360vf(context);
                Thread threadCurrentThread = Thread.currentThread();
                try {
                    name = pluginValueSet.stringValue(2, threadCurrentThread.getName());
                } catch (Exception unused2) {
                    name = threadCurrentThread.getName();
                }
                final String str = name;
                try {
                    priority = pluginValueSet.intValue(3, threadCurrentThread.getPriority());
                } catch (Exception unused3) {
                    priority = threadCurrentThread.getPriority();
                }
                final int i = priority;
                m44733a(pluginValueSet);
                if (this.f41875dt) {
                    m44741vf(c7730t);
                    return;
                }
                C9420y.m44864qa().m44900h();
                m44745vf(c7765vf, pluginValueSet);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                m44749vf(pluginValueSet);
                c9391cpM44363vf.m44368vf("init_thread_cost", SystemClock.elapsedRealtime() - jElapsedRealtime3);
                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                this.f41877mj = new C7694vf(pluginValueSet);
                c9391cpM44363vf.m44368vf("init_autoservice_cost", SystemClock.elapsedRealtime() - jElapsedRealtime4);
                final long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                c9391cpM44363vf.m44365a("sync_cost");
                try {
                    ((InterfaceC9804fj) C9619dt.getService("thread_service")).getScheduledThreadPool().execute(new Runnable() { // from class: com.byazt.oy.t.1
                        @Override // java.lang.Runnable
                        public void run() {
                            c9391cpM44363vf.m44365a("async_wait_cost");
                            if (C9413t.this.m44752vf(context, c7765vf, c7730t, c9391cpM44363vf)) {
                                c9391cpM44363vf.m44365a("async_done_cost");
                                long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                c9391cpM44363vf.m44366vf();
                                long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                C9413t.this.m44738vf(context, jElapsedRealtime5, SystemClock.elapsedRealtime() - j, jElapsedRealtime6, jElapsedRealtime7, c9391cpM44363vf, true, c7765vf, str, i, pluginValueSet, C9390c.m44357a().m52391tk());
                            }
                        }
                    });
                    C7344a.m31014vf();
                    c9413t = this;
                    try {
                        C10182i.m49719a(new AbstractRunnableC10183mj("init Async") { // from class: com.byazt.oy.t.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (C9413t.this.f41876i.get()) {
                                        return;
                                    }
                                    C9413t.this.f41876i.set(true);
                                    C9417w.m44837vf();
                                    DeviceUtils.m54186t();
                                    C7632vf.m33063vf(false);
                                    C8890a.m41312vf(context);
                                    C8890a.m41311vf();
                                    C8111vf.m36471vf().registerReceiver(context);
                                    C11009t.m53743t().m53751dt();
                                } catch (Throwable th) {
                                    C8826qa.m41120a("Init sync exception: ".concat(String.valueOf(th)));
                                }
                            }
                        });
                        C9400jq.f41844vf = true;
                    } catch (Throwable th) {
                        th = th;
                        c7730t2 = c7730t;
                        c9413t.m44742vf(c7730t2, th);
                        m44746vf(new C7765vf(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>()), c9413t.f41875dt);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c9413t = this;
                }
            } catch (Throwable th3) {
                th = th3;
                c7730t2 = c7730t;
                c9413t = this;
                c9413t.m44742vf(c7730t2, th);
                m44746vf(new C7765vf(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>()), c9413t.f41875dt);
            }
        } catch (Throwable th4) {
            th = th4;
            c9413t = this;
            c7730t2 = c7730t;
            c9413t.m44742vf(c7730t2, th);
            m44746vf(new C7765vf(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>()), c9413t.f41875dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44742vf(@ForbidWrapParam C7730t c7730t, Throwable th) {
        if (c7730t != null) {
            message = th != null ? th.getMessage() : null;
            if (message == null) {
                message = "init error";
            }
            c7730t.m33759vf(1, C9290i.m43891vf().m43896vf(false).m43893vf(4000).m43895vf(message).m43892a());
            C8826qa.m41129t("TTAdSdk", " init fail, msg = ", message);
        }
        if (C9414td.f41929dt < 7300) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("message", message);
                Boolean bool = Boolean.TRUE;
                jSONObject.putOpt("is_plugin", bool);
                jSONObject.putOpt("api", bool);
                jSONObject.putOpt("install_version", 7611);
                jSONObject.putOpt("code", 4000);
                C10944h.m53426vf().m53489vf("init", jSONObject, th);
            } catch (Throwable unused) {
            }
        }
        this.f41875dt = false;
    }

    /* JADX INFO: renamed from: vf */
    private void m44749vf(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            C8140vf.m36745vf();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44741vf(C7730t c7730t) {
        C7464vf.m31830vf();
        if (c7730t != null) {
            ThreadPoolExecutor threadPoolExecutorM49690g = C10181g.f45999a.m49690g();
            C9290i c9290iM43896vf = C9290i.m43891vf().m43896vf(true);
            C9289dt c9289dtM43889vf = C9289dt.m43885vf().m43889vf(20, threadPoolExecutorM49690g);
            if (C9414td.f41929dt < 7500) {
                c9289dtM43889vf.m43889vf(23, getReuseServiceMap());
            }
            c7730t.m33759vf(8001, c9290iM43896vf.m43894vf(c9289dtM43889vf.m43887a()).m43892a());
        }
    }

    public Map<String, Object> getReuseServiceMap() {
        C7694vf c7694vf = this.f41877mj;
        if (c7694vf == null) {
            return null;
        }
        return c7694vf.m33338vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m44752vf(@ForbidWrapParam Context context, @ForbidWrapParam C7765vf c7765vf, @ForbidWrapParam C7730t c7730t, C9391cp c9391cp) {
        if (this.f41875dt) {
            m44741vf(c7730t);
            return false;
        }
        try {
        } catch (Throwable th) {
            m44742vf(c7730t, th);
        }
        if (C10096vf.m49114t()) {
            m44742vf(c7730t, new Exception("load maparmor fail"));
            return false;
        }
        m44740vf(context, c7765vf, c9391cp);
        this.f41875dt = true;
        m44744vf(c7765vf);
        m44739vf(context, c7765vf);
        c9391cp.m44365a("async_init_cost");
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (interfaceC9809iM54313a != null) {
            interfaceC9809iM54313a.initPglCryptUtils();
        }
        c9391cp.m44365a("armor_load_cost");
        C8826qa.m41125dt("TTAdSdk", "Init done finish: 7611");
        m44741vf(c7730t);
        m44746vf(c7765vf, this.f41875dt);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m44744vf(@ForbidWrapParam C7765vf c7765vf) {
        if (C9420y.m44864qa().m44931sh()) {
            C8850a.m41211vf(c7765vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44740vf(@ForbidWrapParam Context context, @ForbidWrapParam C7765vf c7765vf, C9391cp c9391cp) {
        try {
            if (isDebug(c7765vf)) {
                C11115cz.m54307vf();
                C7723a.m33728vf();
                C11066vf.m53989vf();
                C10438t.m50949a();
            }
        } catch (Throwable unused) {
        }
        c9391cp.m44365a("debug_set_cost");
        C7670dt.m33297vf(context);
        c9391cp.m44365a("web_dir_cost");
        C9860vf.m47401vf((ThreadPoolExecutor) C10182i.m49726vf());
        c9391cp.m44365a("thread_pool_cost");
        C6995a.m26882vf(c7765vf.m34167fo());
        if (c7765vf.m34167fo()) {
            C7669a.m33292vf(c7765vf.m34178vf());
            C9420y.m44864qa().m44921n();
        } else {
            C7669a.m33291a(c7765vf.m34178vf());
        }
        c9391cp.m44365a("multi_cost");
        C6995a.m26880vf(context, null);
        C11023vf.m53814vf(context);
        c9391cp.m44365a("video_config_cost");
        C9400jq.m44652i();
        c9391cp.m44365a("dyna_init_cost");
        C11117e.m54322t();
        c9391cp.m44365a("armor_init_cost");
    }

    /* JADX INFO: renamed from: vf */
    private void m44745vf(@ForbidWrapParam C7765vf c7765vf, @ForbidWrapParam PluginValueSet pluginValueSet) {
        m44731a(c7765vf, pluginValueSet);
        C9400jq.m44651dt();
        C10940a.m53406a();
        try {
            C9490i.m45389vf();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (c7765vf.m34167fo()) {
            C11133n.m54446vf();
        }
        C7463t.m31802vf().m31818vf(c7765vf.m34167fo());
    }

    /* JADX INFO: renamed from: a */
    private void m44733a(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                C9414td.f41934t = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44731a(@ForbidWrapParam C7765vf c7765vf, @ForbidWrapParam PluginValueSet pluginValueSet) {
        if (c7765vf == null) {
            return;
        }
        String strM34164a = c7765vf.m34164a();
        if (strM34164a == null || strM34164a.isEmpty()) {
            strM34164a = C7388vf.m31146fo();
        }
        C9420y.m44864qa().m44951vf((Function<SparseArray<Object>, Object>) pluginValueSet.objectValue(16, Function.class));
        C9420y.m44864qa().m44886dt(strM34164a);
        C9420y.m44864qa().m44933t(c7765vf.m34178vf());
        C9420y.m44864qa().m44934t(c7765vf.m34177t());
        C9420y.m44864qa().m44903i(c7765vf.m34166dt());
        C9420y.m44864qa().m44959w(c7765vf.m34170i());
        C9420y.m44864qa().m44869a(c7765vf.m34179w());
        C9420y.m44864qa().m44902i(c7765vf.m34169h());
        C9420y.m44864qa().m44887dt(c7765vf.m34175mj());
        C9420y.m44864qa().m44953vf(c7765vf.m34168g());
        C9420y.m44864qa().m44967y(c7765vf.m34176qa());
        C9420y.m44864qa().m44945vf(c7765vf.m34181z());
        C9420y.m44864qa().m44885dt(c7765vf.m34172ju());
        C9420y.m44864qa().m44941vf(c7765vf.m34173l());
        if (isDebug(c7765vf)) {
            C8826qa.m41119a();
            C10438t.m50949a();
            C8763vf.m40740vf(2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44739vf(@ForbidWrapParam final Context context, @ForbidWrapParam final C7765vf c7765vf) {
        C10182i.m49728vf(new AbstractRunnableC10183mj("init sync") { // from class: com.byazt.oy.t.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7172g.m29370dt();
                    C10674z c10674zM44357a = C9390c.m44357a();
                    if (!c10674zM44357a.m52377sm()) {
                        synchronized (c10674zM44357a) {
                            try {
                                if (!c10674zM44357a.m52377sm()) {
                                    c10674zM44357a.mo52116vf();
                                }
                            } finally {
                            }
                        }
                    }
                    C9413t.this.m44750vf(c7765vf.m34167fo(), context, true, 10000L);
                    C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.t.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C9420y.m44864qa().m44899gn()) {
                                return;
                            }
                            C8890a.m41315vf(c7765vf.m34178vf());
                        }
                    }, C4559i.l.f11441c);
                    C6995a.m26881vf(C9530i.m45672vf().m45673a().m53998w());
                    C10940a.m53412vf(context, c7765vf.m34167fo());
                    C7170a.m29362vf();
                    C9406n.m44686t();
                    C10407i.m50865vf();
                    C11023vf.m53815vf(C8076z.m36216vf(0));
                    if (c10674zM44357a.m52228c()) {
                        final InterfaceC9643vf interfaceC9643vfM36216vf = C8076z.m36216vf(1);
                        C10182i.m49719a(new AbstractRunnableC10183mj("preloadTTVideo") { // from class: com.byazt.oy.t.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                C7414a.m31205vf().preloadTTVideo(context, interfaceC9643vfM36216vf.getOtherCacheDir(), 52428800, C8076z.m36210a(), C8076z.m36215t(), C9413t.isDebug(c7765vf));
                            }
                        });
                    }
                    DeviceUtils.m54184mj();
                    C9400jq.m44656vf(context);
                    C7884a.m34859vf();
                    C7344a.m31013t(context);
                    C10324dt.m50440vf(context);
                    if (Build.VERSION.SDK_INT >= 29) {
                        try {
                            C8807cp.m40981vf();
                        } catch (Exception unused) {
                        }
                    }
                    C11150z.m54717vf();
                    C11131mj.m54435vf(c7765vf);
                    C11117e.m54326vf();
                    C10075vf.m49046vf().m49047vf(context);
                    C11147xj.m54691vf();
                    C7719dt.m33704vf(c7765vf.m34178vf());
                    C7386i.m31136vf().m31139a();
                    C9366vf.m44272vf(context, c7765vf.m34178vf(), c10674zM44357a);
                    C9420y.m44864qa().m44932t().m54668vf(C6967i.f28153dt);
                    C6967i.m26614vf(1);
                } catch (Throwable th) {
                    C8826qa.m41121a("TTAdSdk", "Unexpected asyn init error: ".concat(String.valueOf(th)));
                }
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44750vf(final boolean z, @ForbidWrapParam final Context context, final boolean z2, long j) {
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.t.4
            @Override // java.lang.Runnable
            public void run() {
                C9285a.m43852vf();
                if (z) {
                    if (C8806c.m40980vf(context)) {
                        C10673y.m52179vf(C9390c.m44357a()).m52188dt();
                        C8826qa.m41136vf("TTAdSdk", "Load setting in main process");
                    }
                } else {
                    C10673y.m52179vf(C9390c.m44357a()).m52188dt();
                }
                if (z2) {
                    C10940a.m53408dt();
                }
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44738vf(@ForbidWrapParam final Context context, final long j, final long j2, final long j3, final long j4, final C9391cp c9391cp, final boolean z, final C7765vf c7765vf, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final C10669mj c10669mj) {
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.t.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9413t.this.m44730a(context, j, j2, j3, j4, c9391cp, z, c7765vf, str, i, pluginValueSet, c10669mj);
                } catch (Throwable unused) {
                }
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44730a(@ForbidWrapParam final Context context, final long j, final long j2, final long j3, final long j4, final C9391cp c9391cp, final boolean z, final C7765vf c7765vf, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final C10669mj c10669mj) {
        C9400jq.m44654t();
        if (C9390c.m44357a().m52238da()) {
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.oy.t.6
                /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    int iIntValue;
                    boolean zM44878c = C9420y.m44864qa().m44878c();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", j);
                    jSONObject.put("is_async", z);
                    jSONObject.put("is_multi_process", c7765vf.m34167fo());
                    jSONObject.put("is_debug", C9413t.isDebug(c7765vf));
                    jSONObject.put("is_activate_init", zM44878c);
                    jSONObject.put("is_plugin", C9414td.m44760vf());
                    jSONObject.put("has_kotlin", C9413t.m44734dt());
                    jSONObject.put("use_mediation", c7765vf.m34176qa());
                    jSONObject.put("is_androidx", C9413t.m44736t());
                    jSONObject.put("host_abi", C7282a.m30267vf());
                    jSONObject.put("minSdkVersion", C11136po.m54537t(context));
                    jSONObject.put("targetSdkVersion", C11136po.m54468a(context));
                    jSONObject.put("ttvideo_plugin_config", true);
                    jSONObject.put("ttvideo_can_use", C9414td.m44756i());
                    jSONObject.put("is_keva_init_success", C11133n.m54441a());
                    jSONObject.put(CrashHianalyticsData.THREAD_NAME, str);
                    InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
                    if (interfaceC9818p != null) {
                        Object data = interfaceC9818p.getData(3);
                        iIntValue = data instanceof Integer ? ((Integer) data).intValue() : -1;
                    }
                    jSONObject.put("layer_init_type", iIntValue);
                    jSONObject.put("thread_priority", i);
                    jSONObject.put("is_boost", C10096vf.m49112i());
                    jSONObject.put("single_arch_sdk", pluginValueSet.booleanValue(26, false) ? 1 : 0);
                    jSONObject.put("opt_config", String.valueOf(c10669mj));
                    jSONObject.put("page_size", C11137pw.m54606tn());
                    jSONObject.put("j_fun", Function.class.getName());
                    C9420y.m44864qa().m44871a(false);
                    Object objObjectValue = pluginValueSet.objectValue(9, Object.class);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("main_cost", j);
                    jSONObject2.put("layer_real_cost_time", j2);
                    jSONObject2.put("callback_cost", j3);
                    jSONObject2.put("total_cost", j4);
                    if (objObjectValue != null) {
                        jSONObject2.put("plugin", objObjectValue);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    c9391cp.m44369vf(jSONObject3, 20L);
                    jSONObject2.put("init", jSONObject3);
                    jSONObject.put("cost", jSONObject2);
                    if (!c7765vf.m34176qa()) {
                        try {
                            Object objInvoke = AdSettings.class.getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke instanceof String) {
                                jSONObject.put("baidu_version", objInvoke);
                            }
                        } catch (Throwable unused) {
                        }
                        try {
                            Object objInvoke2 = SDKStatus.class.getMethod("getIntegrationSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke2 instanceof String) {
                                jSONObject.put("gdt_version", objInvoke2);
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            AtomicBoolean atomicBoolean = KsAdSDK.sHasInit;
                            Object objInvoke3 = KsAdSDK.class.getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke3 instanceof String) {
                                jSONObject.put("ks_version", objInvoke3);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    Object objM44735i = C9413t.this.m44735i();
                    if (objM44735i != null) {
                        jSONObject.put("develop_type", objM44735i);
                    }
                    C10935a c10935aM53378a = C10935a.m53374a().m53397vf("pangle_sdk_init").m53378a(jSONObject.toString());
                    StringBuilder sb = new StringBuilder();
                    sb.append(j3);
                    return c10935aM53378a.m53385i(sb.toString());
                }
            }, "pangle_sdk_init");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public String m44735i() {
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            try {
                Class.forName("com.bytedance.android.NativeAdManager");
                return MediationConstant.ADN_UNITY;
            } catch (Throwable unused) {
                return "unity_pure";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        switch (pluginValueSetM33673a.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(isInitSuccess());
            case -999001:
                init((Context) pluginValueSetM33673a.objectValue(-998000, Context.class), pluginValueSetM33673a, new C7730t((Function) pluginValueSetM33673a.objectValue(15, Function.class)));
                return null;
            case -999000:
                return this.f41878t;
            default:
                return null;
        }
    }
}
