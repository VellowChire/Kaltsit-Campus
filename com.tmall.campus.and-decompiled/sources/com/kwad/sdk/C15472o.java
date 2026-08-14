package com.kwad.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.kwad.components.core.C13570b;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1032q.C13933b;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.p972a.C13569a;
import com.kwad.components.core.p974c.C13574a;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p985i.C13629a;
import com.kwad.components.core.pfmonitor.C13900d;
import com.kwad.components.core.proxy.C13914d;
import com.kwad.components.core.proxy.C13915e;
import com.kwad.components.core.proxy.launchdialog.C13927e;
import com.kwad.components.core.request.C13945h;
import com.kwad.components.core.webview.tachikoma.C14175g;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.p888a.p889a.InterfaceC13016a;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.DynamicInstallReceiver;
import com.kwad.sdk.api.proxy.BaseProxyActivity;
import com.kwad.sdk.api.proxy.BaseProxyFragmentActivity;
import com.kwad.sdk.api.proxy.IComponentProxy;
import com.kwad.sdk.app.C14440b;
import com.kwad.sdk.collector.InterfaceC14457h;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.components.C14512c;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14497a;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.C14997a;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.imageloader.ImageLoaderPerfUtil;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1118h.C15045a;
import com.kwad.sdk.core.request.model.C15124a;
import com.kwad.sdk.core.request.model.C15125b;
import com.kwad.sdk.core.request.model.C15127d;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.threads.C15164c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.webview.p1134b.C15230a;
import com.kwad.sdk.crash.online.monitor.C15289a;
import com.kwad.sdk.kgeo.C15380a;
import com.kwad.sdk.mobileid.C15454a;
import com.kwad.sdk.monitor.C15463b;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.p1083b.C14442a;
import com.kwad.sdk.p1148f.p1149a.C15338a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.p1155ip.direct.C15368a;
import com.kwad.sdk.p1162m.C15451f;
import com.kwad.sdk.resourceCache.C15520b;
import com.kwad.sdk.service.C15533b;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15549ad;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15565at;
import com.kwad.sdk.utils.C15575ba;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15584bj;
import com.kwad.sdk.utils.C15596bv;
import com.kwad.sdk.utils.C15620h;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15629q;
import com.kwad.sdk.wrapper.C15661f;
import com.kwad.sdk.wrapper.C15667l;
import com.kwad.sdk.wrapper.C15668m;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15472o {
    private C15340g aGA;
    private C15340g aGB;
    private C15340g aGC;
    private C15340g aGD;
    private volatile boolean aGE;
    private boolean aGF;
    private boolean aGG;
    private String aGH;
    private volatile AtomicBoolean aGo;
    private volatile AtomicBoolean aGp;
    private volatile AtomicBoolean aGq;
    private volatile AtomicBoolean aGr;
    private AtomicBoolean aGs;
    private volatile Boolean aGt;
    private String aGu;
    private int aGv;
    private boolean aGw;

    @Nullable
    private C13570b aGx;
    private long aGy;
    private long aGz;
    private long alK;

    public /* synthetic */ C15472o(byte b) {
        this();
    }

    private C15472o() {
        this.aGo = new AtomicBoolean(false);
        this.aGp = new AtomicBoolean(false);
        this.aGq = new AtomicBoolean(false);
        this.aGr = new AtomicBoolean(false);
        this.aGs = new AtomicBoolean(false);
        this.aGt = null;
        this.aGu = "";
        this.aGE = true;
        this.aGF = true;
        this.aGG = false;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.o$a */
    public static class a {
        private static final C15472o aGL = new C15472o(0);
    }

    /* JADX INFO: renamed from: Gs */
    public static C15472o m70427Gs() {
        return a.aGL;
    }

    /* JADX INFO: renamed from: a */
    private static void m70432a(Context context, SdkConfig sdkConfig) {
        if (sdkConfig != null) {
            C15533b.holderSdkConfig(sdkConfig);
        }
        if (context != null) {
            ServiceProvider.m70653cJ(context);
        }
    }

    public final synchronized void init(Context context, SdkConfig sdkConfig) {
        if (context != null && sdkConfig != null) {
            try {
                if (!TextUtils.isEmpty(sdkConfig.appId)) {
                    Log.d("KSAdSDK", "init appId:" + sdkConfig.appId + "--mIsSdkInit:" + this.aGo.get());
                    if (this.aGo.get()) {
                        m70432a((Context) null, sdkConfig);
                        return;
                    }
                    m70432a(context, sdkConfig);
                    if (m70436bg(context)) {
                        Log.d("KSAdSDK", "intKSRemoteProcess appId=" + sdkConfig.appId);
                        ServiceProvider.m70650Uc();
                        C15373k.m70093Fo();
                        m70415GJ();
                        this.aGo.set(true);
                    } else {
                        try {
                            C15518q.m70604He();
                            m70429Gx();
                            C15518q.m70609bj(context);
                        } catch (Throwable th) {
                            Log.e("KSAdSDK", "initSDKModule error", th);
                            String stackTraceString = Log.getStackTraceString(th);
                            C15518q.m70605a(th, stackTraceString);
                            C15337f.m69909a(sdkConfig, new C15331e(10002, stackTraceString));
                            return;
                        }
                    }
                }
            } finally {
            }
            return;
        }
        Log.e("KSAdSDK", "KSAdSDK SDKInit:init error,please check appID and config item");
        C15337f.m69909a(sdkConfig, C15331e.aFO);
    }

    public final synchronized void start() {
        boolean z;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Log.d("KSAdSDK", "KSAdSDK start call");
            if (this.aGC == null) {
                this.aGC = C15340g.m69938al(this.aGy);
            }
            this.aGC.report();
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (m70453Gv()) {
                z = false;
            } else {
                m70437c(sDKConfig);
                z = true;
            }
            if (!this.aGo.get()) {
                C15337f.m69913b(sDKConfig, C15331e.aFP);
                z = true;
            }
            if (this.aGp.get()) {
                m70437c(sDKConfig);
            } else if (!z) {
                m70430Gy();
                m70443g(new InterfaceC15341a() { // from class: com.kwad.sdk.o.1
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final void accept(Object obj) {
                    }
                });
                C14391c.m66332Hl().m66353Hn();
                C13823a.m64115vL().m64144vM();
                C15340g c15340g = this.aGA;
                if (c15340g != null) {
                    c15340g.report();
                }
                C15340g c15340g2 = this.aGB;
                if (c15340g2 != null) {
                    c15340g2.report();
                }
                this.aGp.set(true);
                m70437c(sDKConfig);
            }
            C15621i.schedule(new Runnable() { // from class: com.kwad.sdk.o.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C14969e.m68197Kw()) {
                        C15520b.m70630cI(C15472o.getContext());
                    }
                }
            }, C14969e.m68198Kx(), TimeUnit.SECONDS);
            if (this.aGD == null) {
                this.aGD = C15340g.m69939am(SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
            this.aGC.report();
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m70454b(final Context context, final SdkConfig sdkConfig) {
        Log.w("jky", "KSAdSDK initAsync call mIsSdkInit:" + this.aGo);
        this.aGq.set(true);
        if (this.aGo.get()) {
            m70432a((Context) null, sdkConfig);
            return;
        }
        m70432a(context, sdkConfig);
        GlobalThreadPools.m69214NW().submit(new Runnable() { // from class: com.kwad.sdk.o.4
            @Override // java.lang.Runnable
            public final void run() {
                C15472o.this.init(context, sdkConfig);
            }
        });
        C15337f.m69907a(sdkConfig);
    }

    /* JADX INFO: renamed from: Gt */
    public final void m70451Gt() {
        this.aGr.set(true);
        boolean zM70449GV = m70427Gs().m70449GV();
        C14994c.m68247d("jky", "startAsync call: " + zM70449GV);
        if (zM70449GV) {
            return;
        }
        GlobalThreadPools.m69214NW().submit(new Runnable() { // from class: com.kwad.sdk.o.5
            @Override // java.lang.Runnable
            public final void run() {
                C15472o.this.start();
            }
        });
        C15337f.m69912b(ServiceProvider.getSDKConfig());
    }

    /* JADX INFO: renamed from: Gu */
    public final boolean m70452Gu() {
        return this.aGq.get() && this.aGr.get();
    }

    /* JADX INFO: renamed from: c */
    private static void m70437c(SdkConfig sdkConfig) {
        C15337f.m69914c(sdkConfig);
    }

    /* JADX INFO: renamed from: Gv */
    public final boolean m70453Gv() {
        try {
        } catch (Throwable th) {
            Log.e("KSAdSDK", th.getMessage());
            th.printStackTrace();
            this.aGs.set(false);
        }
        if (m70428Gw()) {
            Log.d("KSAdSDK", "enableInitStartMode return false hadLastTimeInitError");
            return false;
        }
        if (this.aGt == null) {
            this.aGt = Boolean.valueOf(C14969e.m68105Gv());
        }
        if (!this.aGt.booleanValue()) {
            Log.d("KSAdSDK", "enableInitStartMode return false mConfigEnableInitStart");
            return false;
        }
        if (this.aGs.get()) {
            Log.d("KSAdSDK", "enableInitStartMode return true mApiHadStartMethod");
            return true;
        }
        IKsAdSDK.class.getDeclaredMethod("start", new Class[0]);
        this.aGs.set(true);
        Log.d("KSAdSDK", "enableInitStartMode return mApiHadStartMethod: " + this.aGs);
        return this.aGs.get();
    }

    /* JADX INFO: renamed from: Gw */
    private boolean m70428Gw() {
        return C15518q.m70610bk(getContext());
    }

    /* JADX INFO: renamed from: bg */
    private static boolean m70436bg(Context context) {
        String processName = C15575ba.getProcessName(context);
        return !TextUtils.isEmpty(processName) && processName.endsWith("kssdk_remote");
    }

    /* JADX INFO: renamed from: Gx */
    private void m70429Gx() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.alK = jElapsedRealtime;
        C15534c.init();
        C15373k.m70093Fo();
        m70415GJ();
        m70416GK();
        boolean zM70453Gv = m70453Gv();
        Log.d("KSAdSDK", "initSDKModule enableInitStartMode: " + zM70453Gv);
        if (this.aGA == null) {
            this.aGA = C15340g.m69936aj(this.aGy);
        }
        if (!zM70453Gv) {
            this.aGA.report();
        }
        m70406GA();
        m70419GN();
        m70420GO();
        m70426GU();
        m70412GG();
        if (!zM70453Gv) {
            m70430Gy();
            m70443g(null);
        }
        m70408GC();
        m70410GE();
        m70411GF();
        m70417GL();
        m70424GS();
        m70422GQ();
        C15667l.m71576Ov();
        m70407GB();
        C15045a.m68518Ov();
        if (!zM70453Gv) {
            C14391c.m66332Hl().m66353Hn();
            C13823a.m64115vL().m64144vM();
        }
        if (C14250a.f59542pd.booleanValue()) {
            try {
                C14513d.m67002f(InterfaceC14497a.class);
            } catch (Exception unused) {
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        C14994c.m68247d("KSAdSDK", "KSAdSDK init time:" + jElapsedRealtime2);
        C14994c.m68254i("KSAdSDK", "SDK_VERSION_NAME: 5.4.10.2 TK_VERSION_CODE: 6.2.3 BRIDGE_VERSION: 1.3");
        if (this.aGB == null) {
            this.aGB = C15340g.m69937ak(jElapsedRealtime2);
        }
        if (!zM70453Gv) {
            this.aGB.report();
        }
        long j = m70427Gs().aGz;
        if (j > 0) {
            C15477p.m70462ar(SystemClock.elapsedRealtime() - j);
        }
        C15337f.m69908a(ServiceProvider.getSDKConfig(), j);
        this.aGo.set(true);
    }

    /* JADX INFO: renamed from: Gy */
    private void m70430Gy() {
        C15454a.init(getContext());
    }

    /* JADX INFO: renamed from: Gz */
    private void m70431Gz() {
        try {
            C14471c.m66776a(new C14471c.a() { // from class: com.kwad.sdk.o.6
                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: GX */
                public final boolean mo66834GX() {
                    return C14969e.m68213b(C14967c.aND);
                }

                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: GY */
                public final boolean mo66835GY() {
                    return C14969e.m68210a(C14967c.aNC);
                }

                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: GZ */
                public final JSONObject mo66836GZ() {
                    return C14969e.m68209a(C14967c.aNO);
                }

                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: Ha */
                public final JSONObject mo66837Ha() {
                    return C14969e.m68208a(C14967c.aNP);
                }

                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: j */
                public final void mo66839j(String str, String str2, boolean z) {
                    C13823a.m64115vL().m64132e(str, str2, false);
                }

                @Override // com.kwad.sdk.commercial.C14471c.a
                /* JADX INFO: renamed from: Hb */
                public final String mo66838Hb() {
                    return C14969e.m68207a(C14967c.aQf);
                }
            }, this.aGw);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: GA */
    private static void m70406GA() {
        try {
            C14512c.init(ServiceProvider.getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GB */
    private static void m70407GB() {
        try {
            C13927e.m64580vJ().init(ServiceProvider.getContext());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: GC */
    private static void m70408GC() {
        try {
            C13589a.initAsync(ServiceProvider.getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GD */
    private static void m70409GD() {
        try {
            C13589a.m63067am(ServiceProvider.getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GE */
    private void m70410GE() {
        try {
            C14513d.init(getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GF */
    private void m70411GF() {
        try {
            C13810b.init(getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GG */
    private void m70412GG() {
        C15554ai.m70911ap(ServiceProvider.getContext(), this.aGH);
        this.aGH = null;
    }

    /* JADX INFO: renamed from: g */
    private void m70443g(final InterfaceC15341a interfaceC15341a) {
        try {
            C13945h.m64626a(new C13945h.b() { // from class: com.kwad.sdk.o.7
                @Override // com.kwad.components.core.request.C13945h.b
                /* JADX INFO: renamed from: wa */
                public final void mo64642wa() {
                    try {
                        InterfaceC15341a interfaceC15341a2 = interfaceC15341a;
                        if (interfaceC15341a2 != null) {
                            interfaceC15341a2.accept(null);
                        }
                    } catch (Throwable th) {
                        C13589a.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.request.C13945h.a
                /* JADX INFO: renamed from: vZ */
                public final void mo64641vZ() {
                    C14994c.m68254i("KSAdSDK", "onCacheLoaded()");
                    C15472o.this.m70413GH();
                }

                @Override // com.kwad.components.core.request.C13945h.a
                /* JADX INFO: renamed from: d */
                public final void mo64640d(@NonNull SdkConfigData sdkConfigData) {
                    C14994c.m68254i("KSAdSDK", "onConfigRefresh()");
                    try {
                        C15472o.this.m70440e(sdkConfigData);
                        InterfaceC15341a interfaceC15341a2 = interfaceC15341a;
                        if (interfaceC15341a2 != null) {
                            interfaceC15341a2.accept(null);
                        }
                    } catch (Throwable th) {
                        C13589a.reportSdkCaughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: GH */
    public void m70413GH() {
        try {
            Map<String, String> jSON2MapString = C15549ad.parseJSON2MapString(C14967c.aPI.getValue());
            for (String str : jSON2MapString.keySet()) {
                GlobalThreadPools.m69236r(str, Integer.parseInt((String) requireNonNull(jSON2MapString.get(str))));
            }
            GlobalThreadPools.m69212NU();
            C14967c.aQC.getValue().booleanValue();
            GlobalThreadPools.m69210NS();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static <T> T requireNonNull(T t) {
        t.getClass();
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m70440e(SdkConfigData sdkConfigData) {
        try {
            C14969e.m68143Ju();
            m70409GD();
        } catch (Throwable th) {
            C14994c.m68249e("KSAdSDK", Log.getStackTraceString(th));
        }
        m70431Gz();
        m70418GM();
        C14969e.m68096Fs();
        if ((C14969e.m68210a(C14967c.aNB) && C15575ba.isInMainProcess(ServiceProvider.m70651Ud())) || C14250a.f59543pe.booleanValue()) {
            DynamicInstallReceiver.registerToApp(ServiceProvider.m70651Ud());
        }
        if (C14969e.m68186Kl()) {
            C14442a.init(C15668m.m71585Yb());
        }
        m70423GR();
        C15584bj.init(getContext());
        C13569a.m62965oE().m62966az();
        C15620h.m71356a(getContext(), 30000L, new InterfaceC14457h() { // from class: com.kwad.sdk.o.8
            @Override // com.kwad.sdk.collector.InterfaceC14457h
            /* JADX INFO: renamed from: c */
            public final void mo66703c(@NonNull JSONArray jSONArray) {
                C13823a.m64115vL().m64131c(jSONArray);
            }
        });
        C15090a.m68628Mo().m68646a(C14969e.m68187Km(), C14969e.m68188Kn());
        C15368a.m70073a(sdkConfigData.httpDnsInfo);
        C15596bv.m71270a(C14969e.m68189Ko(), C14969e.m68190Kp(), ServiceProvider.getContext());
        m70425GT();
        m70421GP();
        C13629a.m63422ra().m63423at(getContext());
        C15289a.m69723dC(C14969e.m68207a(C14967c.aPu));
        ImageLoaderPerfUtil.report();
        C15451f.m70308dC(C14969e.m68207a(C14967c.aPD));
        C15565at.m71011VN().m71026dC(C14969e.m68207a(C14967c.aPF));
        C15164c.m69251dC(C14969e.m68207a(C14967c.aPH));
        C15463b.m70388Sx();
        C15668m.m71583E(getContext(), ((Boolean) sdkConfigData.getAppConfigData(Boolean.FALSE, new AbstractC15342b<JSONObject, Boolean>() { // from class: com.kwad.sdk.o.9
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ Boolean apply(JSONObject jSONObject) {
                return m70455g(jSONObject);
            }

            /* JADX INFO: renamed from: g */
            private static Boolean m70455g(JSONObject jSONObject) {
                return Boolean.valueOf(jSONObject.optBoolean("useContextClassLoader"));
            }
        })).booleanValue());
        C15380a.m70190fc(C14969e.m68205a(C14967c.aPZ));
        try {
            C14175g.m65267yH().init();
        } catch (Throwable th2) {
            C13589a.reportSdkCaughtException(th2);
        }
        m70414GI();
        try {
            C15338a.m69920Ra().init(C14969e.m68205a(C14967c.aPE));
        } catch (Throwable th3) {
            C13589a.reportSdkCaughtException(th3);
        }
        C13900d.m64475aF(getContext());
    }

    /* JADX INFO: renamed from: GI */
    private void m70414GI() {
        GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.sdk.o.10
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C13574a.m62994oI().m63000oK();
                } catch (Exception e) {
                    C14994c.m68256w("KSAdSDK", Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: renamed from: GJ */
    private static void m70415GJ() {
        try {
            C14994c.init(ServiceProvider.getSDKConfig().enableDebug);
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GK */
    private static void m70416GK() {
        try {
            C15661f.m71548XT().init();
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GL */
    private static void m70417GL() {
        try {
            C14962b.m68046LW().init(ServiceProvider.getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GM */
    private void m70418GM() {
        try {
            C15230a.m69506PH().init(getContext());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: GN */
    private void m70419GN() {
        try {
            C15090a.m68628Mo().init(getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GO */
    private static void m70420GO() {
        try {
            C15003a.m68346bQ(ServiceProvider.getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GP */
    private void m70421GP() {
        try {
            C14997a.m68275bP(getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GQ */
    private static void m70422GQ() {
        try {
            C13977t.m64745wU().init();
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GR */
    private static void m70423GR() {
        C13933b.m64589wf();
        C13933b.m64588f(C14969e.m68106JA(), C14969e.m68107JB());
    }

    /* JADX INFO: renamed from: GS */
    private void m70424GS() {
        try {
            C15580bf.init(getContext());
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GT */
    private static void m70425GT() {
        try {
            C14440b.m66581HO().init();
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    /* JADX INFO: renamed from: GU */
    private void m70426GU() {
        try {
            C14377i.m66277a(new C14377i.a() { // from class: com.kwad.sdk.o.2
                @Override // com.kwad.library.solder.lib.C14377i.a
                public final int getMaxRetryCount() {
                    return C14969e.m68205a(C14967c.aOP);
                }

                @Override // com.kwad.library.solder.lib.C14377i.a
                public final int getCorePoolSize() {
                    return C14969e.m68109JD();
                }

                @Override // com.kwad.library.solder.lib.C14377i.a
                /* JADX INFO: renamed from: DT */
                public final boolean mo66284DT() {
                    return C14969e.m68210a(C14967c.aOO);
                }

                @Override // com.kwad.library.solder.lib.C14377i.a
                /* JADX INFO: renamed from: b */
                public final void mo66285b(String str, File file) {
                    C15003a.m68344a(str, file, true);
                }

                @Override // com.kwad.library.solder.lib.C14377i.a
                /* JADX INFO: renamed from: f */
                public final void mo66286f(String str, Throwable th) {
                    if (th instanceof Exception) {
                        C15090a.m68628Mo().m68652h(str, th);
                    }
                }
            });
        } catch (Throwable th) {
            C15518q.m70612s(th);
        }
    }

    public static boolean isDebugLogEnable() {
        return ServiceProvider.getSDKConfig().enableDebug;
    }

    public static String getAppId() {
        return ServiceProvider.getSDKConfig().appId;
    }

    public static String getAppName() {
        return ServiceProvider.getSDKConfig().appName;
    }

    public static Context getContext() {
        return ServiceProvider.getContext();
    }

    /* JADX INFO: renamed from: Fx */
    public final boolean m70448Fx() {
        return this.aGo.get();
    }

    /* JADX INFO: renamed from: GV */
    public final boolean m70449GV() {
        if (m70453Gv()) {
            return this.aGo.get() && this.aGp.get();
        }
        return this.aGo.get();
    }

    @NonNull
    public final KsLoadManager getAdManager() {
        if (this.aGx == null) {
            this.aGx = new C13570b();
        }
        return this.aGx;
    }

    public final void unInit() {
        C15007b.m68362Lz().m68377bS(getContext());
    }

    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public final String getApiVersion() {
        return this.aGu;
    }

    public final int getApiVersionCode() {
        return this.aGv;
    }

    public final void setApiVersion(String str) {
        this.aGu = str;
    }

    public final void setApiVersionCode(int i) {
        this.aGv = i;
    }

    public static void deleteCache() {
        C15000a.m68327Lx().delete();
    }

    public final <T extends IComponentProxy> T newComponentProxy(Class<?> cls, Object obj) {
        try {
            Class clsM70663g = C15534c.m70663g(cls);
            if (clsM70663g == null) {
                if (obj instanceof BaseProxyActivity) {
                    clsM70663g = C13914d.class;
                } else if (obj instanceof BaseProxyFragmentActivity) {
                    clsM70663g = C13915e.class;
                }
                C13589a.reportSdkCaughtException(new RuntimeException("--getIsExternal:" + m70445Fu() + "--mIsSdkInit:" + m70448Fx() + "--componentClass" + cls));
            }
            return (T) clsM70663g.newInstance();
        } catch (Exception e) {
            C13589a.reportSdkCaughtException(e);
            C14994c.printStackTrace(e);
            return null;
        }
    }

    public static <T> T newInstance(Class<T> cls) {
        try {
            return (T) C15534c.m70664h(cls).newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONObject getAppInfo() {
        return C15124a.m68750Np();
    }

    public static JSONObject getDeviceInfo() {
        return C15125b.m68755Nr().toJson();
    }

    public static JSONObject getNetworkInfo() {
        return C15127d.m68764Nu().toJson();
    }

    public final void setIsExternal(boolean z) {
        this.aGw = z;
    }

    public static String getDid() {
        return C15580bf.getDeviceId();
    }

    public static void resumeCurrentPlayer() {
        C14513d.m67002f(InterfaceC13016a.class);
    }

    public static void pauseCurrentPlayer() {
        C14513d.m67002f(InterfaceC13016a.class);
    }

    public final void setPersonalRecommend(boolean z) {
        this.aGE = z;
    }

    public final void setProgrammaticRecommend(boolean z) {
        this.aGF = z;
    }

    public final void setAdxEnable(boolean z) {
        this.aGG = z;
    }

    public final void setAppTag(String str) {
        if (this.aGo.get()) {
            C15554ai.m70911ap(ServiceProvider.getContext(), this.aGH);
        } else {
            this.aGH = str;
        }
    }

    public final void setLaunchTime(long j) {
        this.aGy = j;
        C15629q.setLaunchTime(j);
    }

    public final void setInitStartTime(long j) {
        this.aGz = j;
        C15629q.setInitStartTime(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: GW */
    public final long m70450GW() {
        return this.alK;
    }

    /* JADX INFO: renamed from: Fu */
    public final boolean m70445Fu() {
        return this.aGw;
    }

    public static void setThemeMode(int i) {
        C14513d.m67002f(InterfaceC13016a.class);
    }

    public static void setLoadingLottieAnimation(boolean z, @RawRes int i) {
        C14513d.m67002f(InterfaceC13016a.class);
    }

    public static void setLoadingLottieAnimationColor(boolean z, @ColorInt int i) {
        C14513d.m67002f(InterfaceC13016a.class);
    }

    /* JADX INFO: renamed from: Fv */
    public final boolean m70446Fv() {
        return this.aGE;
    }

    /* JADX INFO: renamed from: Fw */
    public final boolean m70447Fw() {
        return this.aGF;
    }

    /* JADX INFO: renamed from: r */
    public static void m70444r(Throwable th) {
        ServiceProvider.reportSdkCaughtException(th);
    }

    /* JADX INFO: renamed from: f */
    public static void m70442f(@NonNull Map<String, String> map) {
        C14538d.m67045h(map);
    }

    /* JADX INFO: renamed from: cT */
    public static String m70438cT(String str) {
        return C14538d.m67044ax(str);
    }

    /* JADX INFO: renamed from: cU */
    public static String m70439cU(String str) {
        return C14538d.getResponseData(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m70435b(String str, Map<String, String> map, String str2) {
        C14538d.m67043a(str, map, str2);
    }

    /* JADX INFO: renamed from: f */
    public static Object m70441f(String str, Object... objArr) {
        try {
            if ("autoRT".equals(str)) {
                return -1;
            }
            if ("getAutoRevertTime".equals(str)) {
                return 10000;
            }
            boolean z = false;
            if ("TRANSFORM_API_HOST".equals(str)) {
                return C15090a.m68628Mo().m68649ab(objArr[0].toString(), "api");
            }
            if ("reportDynamicUpdate".equals(str)) {
                C14471c.m66810h((JSONObject) objArr[0]);
                return Boolean.TRUE;
            }
            if ("enableDynamic".equals(str) && ServiceProvider.m70651Ud() != null) {
                if (C15575ba.isInMainProcess(ServiceProvider.m70651Ud()) && C14250a.ayM.booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if ("getThrowClassNotFoundSet".equals(str) && C14969e.enableInflaterOptimize()) {
                return C14969e.m68202Lb();
            }
            return null;
        } catch (Throwable th) {
            try {
                ServiceProvider.reportSdkCaughtException(th);
            } catch (Throwable unused) {
            }
            return null;
        }
    }

    public static SdkConfig getSdkConfig() {
        return ServiceProvider.getSDKConfig();
    }
}
