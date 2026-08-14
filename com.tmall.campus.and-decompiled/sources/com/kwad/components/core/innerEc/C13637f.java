package com.kwad.components.core.innerEc;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.webkit.WebView;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.innerEc.live.C13659b;
import com.kwad.components.core.innerEc.local.C13752a;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.innerEc.p986a.InterfaceC13631a;
import com.kwad.components.core.innerEc.qcpx.C13755b;
import com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a;
import com.kwad.components.core.offline.p1016b.p1017a.C13788a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveBindOwner;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILivePluginProvider;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PBHelper;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15600bz;
import com.kwad.sdk.wrapper.C15668m;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13637f {

    /* JADX INFO: renamed from: SZ */
    private static IAdInnerEcExternalModule f58834SZ;

    /* JADX INFO: renamed from: Ta */
    private static PBHelper f58835Ta;

    public static void init() {
        m63459b(C14962b.m68046LW().getApplication());
    }

    /* JADX INFO: renamed from: aK */
    public static boolean m63455aK(AdTemplate adTemplate) {
        int iM69134ey = C15133b.m69134ey(adTemplate);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68926cZ(adInfoM69168eO)) {
            if (!C15132a.m68959dG(adInfoM69168eO) || !C13659b.m63496ru()) {
                return false;
            }
        } else if (!C15132a.m68959dG(adInfoM69168eO)) {
            return false;
        }
        return C13752a.m63898bo(iM69134ey);
    }

    /* JADX INFO: renamed from: a */
    public static WebView m63448a(Activity activity, YodaWebPageListener yodaWebPageListener, ExternalExitListener externalExitListener) {
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(activity.getApplication());
        if (iAdInnerEcExternalModuleM63459b != null) {
            return iAdInnerEcExternalModuleM63459b.createYodaWebViewAndInit(activity, yodaWebPageListener, externalExitListener);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static IHostLivePlayer m63449a(Application application, String str) {
        C14994c.m68247d("SdkInnerECWrapper", "createFullLivePlayer dataKey: " + str);
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(application);
        if (iAdInnerEcExternalModuleM63459b == null) {
            return null;
        }
        IHostLivePlayer iHostLivePlayerCreateLivePlayer = iAdInnerEcExternalModuleM63459b.createLivePlayer(str);
        C14994c.m68247d("SdkInnerECWrapper", "createFullLivePlayer player: " + iHostLivePlayerCreateLivePlayer);
        return iHostLivePlayerCreateLivePlayer;
    }

    /* JADX INFO: renamed from: a */
    public static ILiveBindOwner m63450a(Application application, String str, String str2, ILivePluginProvider iLivePluginProvider) {
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(application);
        if (iAdInnerEcExternalModuleM63459b != null) {
            return iAdInnerEcExternalModuleM63459b.createLiveBindOwner(str, str2, iLivePluginProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: ri */
    public static PBHelper m63462ri() {
        PBHelper pBHelper = f58835Ta;
        if (pBHelper != null) {
            return pBHelper;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(C14962b.m68046LW().getApplication());
        if (iAdInnerEcExternalModuleM63459b != null) {
            f58835Ta = iAdInnerEcExternalModuleM63459b.createPBPaser();
        }
        return f58835Ta;
    }

    /* JADX INFO: renamed from: b */
    public static void m63460b(Application application, String str) {
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(application);
        C14994c.m68247d("SdkInnerECWrapper", "initEmotionSdk module: " + iAdInnerEcExternalModuleM63459b);
        if (iAdInnerEcExternalModuleM63459b != null) {
            iAdInnerEcExternalModuleM63459b.initEmotionSdk(str);
            iAdInnerEcExternalModuleM63459b.loadData(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m63447a(Context context, final AdTemplate adTemplate, final C13606a.a aVar) {
        C14994c.m68247d("SdkInnerECWrapper", "handleUserAuthCheck call");
        int iM63457aw = m63457aw(context);
        if (iM63457aw != 0) {
            if (adTemplate != null) {
                adTemplate.setHasInnerEcFailed(true);
            }
            C13753a.m63918h(adTemplate, iM63457aw);
            return 3;
        }
        if (C13636e.m63439rf().m63445rg()) {
            C14994c.m68247d("SdkInnerECWrapper", "handleUserAuthCheck hasUserLogin");
            C13753a.m63906aQ(adTemplate);
            return 2;
        }
        int iM63456av = m63456av(context);
        if (iM63456av != 0) {
            C14994c.m68247d("SdkInnerECWrapper", "auth env check failed: " + iM63456av);
            if (adTemplate != null) {
                adTemplate.setHasInnerEcFailed(true);
            }
            C14552c.m67135a(adTemplate, iM63456av == 3001 ? "kwai_app_not_support" : "appid_empty", "app", 0);
            return 3;
        }
        C13753a.m63907aR(adTemplate);
        m63453a(context, adTemplate, aVar, new InterfaceC13631a() { // from class: com.kwad.components.core.innerEc.f.1
            @Override // com.kwad.components.core.innerEc.p986a.InterfaceC13631a
            /* JADX INFO: renamed from: rn */
            public final void mo63428rn() {
                AdTemplate adTemplate2 = adTemplate;
                if (adTemplate2 != null) {
                    adTemplate2.setHasInnerEcFailed(true);
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.f.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13637f.m63446G(aVar);
                    }
                });
            }

            @Override // com.kwad.components.core.innerEc.p986a.InterfaceC13631a
            /* JADX INFO: renamed from: oW */
            public final void mo63427oW() {
                C13606a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.m63205aC(true);
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.f.1.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13637f.m63446G(aVar);
                    }
                });
            }
        });
        return 1;
    }

    /* JADX INFO: renamed from: av */
    private static int m63456av(Context context) {
        String strM63465rl = m63465rl();
        boolean zM63458ax = m63458ax(context);
        boolean z = !TextUtils.isEmpty(strM63465rl);
        if (zM63458ax && z) {
            return 0;
        }
        return z ? 3001 : 3000;
    }

    /* JADX INFO: renamed from: a */
    private static void m63453a(final Context context, final AdTemplate adTemplate, final C13606a.a aVar, final InterfaceC13631a interfaceC13631a) {
        C14994c.m68247d("SdkInnerECWrapper", "startAuthPage call");
        final String strM63465rl = m63465rl();
        C14994c.m68247d("SdkInnerECWrapper", "startAuthPage startLoginWithKwaiClient");
        C13753a.m63920i(adTemplate, "app");
        C13636e.m63439rf().m63441a(C15668m.getActivityFromContext(context), new IAdInnerEcLoginBindListener() { // from class: com.kwad.components.core.innerEc.f.2
            @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
            public final void onSuccess(String str, final int i) {
                C14994c.m68247d("SdkInnerECWrapper", "startAuthPage startAuthPage onSuccess");
                C13753a.m63921j(adTemplate, "app");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C13636e.m63439rf();
                C13636e.m63438b(str, new InterfaceC13634c() { // from class: com.kwad.components.core.innerEc.f.2.1
                    @Override // com.kwad.components.core.innerEc.InterfaceC13634c
                    /* JADX INFO: renamed from: a */
                    public final void mo63431a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
                        C14994c.m68247d("SdkInnerECWrapper", "startAuthPage startCodebind onSuccess");
                        C13753a.m63922k(adTemplate, "app");
                        C14552c.m67135a(adTemplate, "success", "app", i);
                        C13752a.m63897aQ("app");
                        C13636e.m63439rf().m63443b(innerEcUserLoginBindInfo);
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        AdTemplate adTemplate2 = adTemplate;
                        adTemplate2.isDoAuth = true;
                        C13755b.m63930h(context, adTemplate2);
                        if (C15136e.m69192fm(adTemplate)) {
                            C13659b.m63495c(C14962b.m68046LW().getApplication());
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            C13659b.m63494b(context, adTemplate, aVar);
                        } else {
                            AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                            C13637f.m63461g(context, adTemplate);
                        }
                    }

                    @Override // com.kwad.components.core.innerEc.InterfaceC13634c
                    /* JADX INFO: renamed from: rc */
                    public final void mo63432rc() {
                        C14994c.m68247d("SdkInnerECWrapper", "startAuthPage startCode bind onFail");
                        C14552c.m67135a(adTemplate, "fail", "app", i);
                        interfaceC13631a.mo63428rn();
                        C13753a.m63917f(adTemplate, 2001, "fail");
                        C13752a.m63899f(adTemplate, "app");
                    }
                }, strM63465rl);
            }

            @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
            public final void onFailed(int i, String str, int i2) {
                if (i != 10002) {
                    C14552c.m67135a(adTemplate, "fail", "app", i2);
                    C13752a.m63899f(adTemplate, "app");
                    interfaceC13631a.mo63428rn();
                    C13753a.m63917f(adTemplate, 2000, "errorCode=" + i + ",errorMsg=" + str);
                    return;
                }
                onCancel(false, i2);
            }

            @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
            public final void onCancel(boolean z, int i) {
                C14552c.m67135a(adTemplate, AtomString.ATOM_reject, "app", i);
                C13752a.m63900g(adTemplate, "app");
                interfaceC13631a.mo63427oW();
                C13753a.m63919h(adTemplate, "app");
            }
        }, m63465rl());
    }

    /* JADX INFO: renamed from: g */
    public static void m63461g(Context context, AdTemplate adTemplate) {
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64182bv(2).m64184ua());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63454a(String str, final InterfaceC13634c interfaceC13634c) {
        Uri uri;
        if (TextUtils.isEmpty(C14969e.m68169KU()) || !str.contains(C14969e.m68169KU()) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("code");
        if (!TextUtils.isEmpty(queryParameter)) {
            C13636e.m63439rf();
            C13636e.m63438b(queryParameter, new InterfaceC13634c() { // from class: com.kwad.components.core.innerEc.f.3
                @Override // com.kwad.components.core.innerEc.InterfaceC13634c
                /* JADX INFO: renamed from: a */
                public final void mo63431a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
                    C13636e.m63439rf().m63443b(innerEcUserLoginBindInfo);
                    InterfaceC13634c interfaceC13634c2 = interfaceC13634c;
                    if (interfaceC13634c2 != null) {
                        interfaceC13634c2.mo63431a(innerEcUserLoginBindInfo);
                    }
                }

                @Override // com.kwad.components.core.innerEc.InterfaceC13634c
                /* JADX INFO: renamed from: rc */
                public final void mo63432rc() {
                    InterfaceC13634c interfaceC13634c2 = interfaceC13634c;
                    if (interfaceC13634c2 != null) {
                        interfaceC13634c2.mo63432rc();
                    }
                }
            }, C14969e.m68167KS());
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m63452a(Activity activity, String str, String str2, ResultReceiver resultReceiver) {
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(activity.getApplication());
        if (iAdInnerEcExternalModuleM63459b != null) {
            iAdInnerEcExternalModuleM63459b.startPay(activity, str, str2, resultReceiver);
        }
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m63451a(Application application, CharSequence charSequence, float f) {
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(application);
        C14994c.m68247d("SdkInnerECWrapper", "generateBasicEmoji module is:" + iAdInnerEcExternalModuleM63459b);
        if (iAdInnerEcExternalModuleM63459b != null) {
            return iAdInnerEcExternalModuleM63459b.generateBasicEmoji(charSequence, f);
        }
        return null;
    }

    /* JADX INFO: renamed from: rj */
    public static Map<String, String> m63463rj() {
        if (!C13636e.m63439rf().m63445rg()) {
            C14994c.m68256w("SdkInnerECWrapper", "obtainEcModule user not login");
            return null;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModuleM63459b = m63459b(C14962b.m68046LW().getApplication());
        if (iAdInnerEcExternalModuleM63459b == null) {
            C14994c.m68256w("SdkInnerECWrapper", "obtainEcModule is null");
            return null;
        }
        return iAdInnerEcExternalModuleM63459b.getCurrentCookieMap();
    }

    /* JADX INFO: renamed from: b */
    private static IAdInnerEcExternalModule m63459b(Application application) {
        IAdInnerEcExternalModule iAdInnerEcExternalModule = f58834SZ;
        if (iAdInnerEcExternalModule != null) {
            return iAdInnerEcExternalModule;
        }
        InterfaceC13778a interfaceC13778a = (InterfaceC13778a) C14513d.m67002f(InterfaceC13778a.class);
        C14994c.m68256w("SdkInnerECWrapper", "adInnerEcComponents is: " + interfaceC13778a);
        if (interfaceC13778a == null && C13568a.f58461pe.booleanValue()) {
            C15550ae.m70829c((Context) application, "电商闭环离线组件未安装成功", 0);
            return null;
        }
        if (interfaceC13778a != null) {
            C14994c.m68256w("SdkInnerECWrapper", "adInnerEcComponents hasInnerEcCompoReady: " + interfaceC13778a.mo63969tr());
        }
        if (interfaceC13778a == null) {
            C14994c.m68256w("SdkInnerECWrapper", " adInnerEcComponents is return null");
            return null;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModuleMo63970ts = interfaceC13778a.mo63970ts();
        if (iAdInnerEcExternalModuleMo63970ts == null) {
            C14994c.m68256w("SdkInnerECWrapper", " getExternalComponents is return null");
            return null;
        }
        C13788a c13788a = new C13788a();
        iAdInnerEcExternalModuleMo63970ts.setDebug(C13568a.f58461pe.booleanValue());
        try {
            C14994c.m68247d("SdkInnerECWrapper", "obtainEcModule setAdInnerEcHostProvider call " + c13788a.getApp());
            iAdInnerEcExternalModuleMo63970ts.setAdInnerEcHostProvider(c13788a);
            iAdInnerEcExternalModuleMo63970ts.initModule();
        } catch (Throwable th) {
            C14994c.m68256w("SdkInnerECWrapper", "initModule error: " + th.getMessage());
            C14994c.printStackTraceOnly(th);
        }
        f58834SZ = iAdInnerEcExternalModuleMo63970ts;
        m63464rk();
        return iAdInnerEcExternalModuleMo63970ts;
    }

    /* JADX INFO: renamed from: rk */
    private static void m63464rk() {
        C14962b.m68046LW();
        C14962b.m68049a(new C13630a() { // from class: com.kwad.components.core.innerEc.f.4
            @Override // com.kwad.components.core.innerEc.C13630a, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityPaused */
            public final void mo60122c(Activity activity) {
                super.mo60122c(activity);
                if (C13637f.f58834SZ != null) {
                    C13637f.f58834SZ.onActivityPaused(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.C13630a, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityResumed */
            public final void mo60123d(Activity activity) {
                super.mo60123d(activity);
                if (C13637f.f58834SZ != null) {
                    C13637f.f58834SZ.onActivityResumed(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.C13630a, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(Activity activity) {
                super.mo59445b(activity);
                if (C13637f.f58834SZ != null) {
                    C13637f.f58834SZ.onActivityDestroyed(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.C13630a, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityStopped */
            public final void mo63426f(Activity activity) {
                super.mo59445b(activity);
                if (C13637f.f58834SZ != null) {
                    C13637f.f58834SZ.onActivityStopped(activity);
                }
            }
        });
    }

    /* JADX INFO: renamed from: rl */
    private static String m63465rl() {
        return (String) C14969e.m68212b(C14967c.aQB);
    }

    /* JADX INFO: renamed from: aw */
    private static int m63457aw(Context context) {
        try {
            InterfaceC13778a interfaceC13778a = (InterfaceC13778a) C14513d.m67002f(InterfaceC13778a.class);
            if (interfaceC13778a != null && interfaceC13778a.mo63969tr()) {
                boolean z = true;
                boolean z2 = !TextUtils.isEmpty(m63465rl()) && (C15566au.m71039dG(context) || C15566au.m71040dH(context));
                if (TextUtils.isEmpty(C14969e.m68166KR()) || TextUtils.isEmpty(C14969e.m68167KS()) || TextUtils.isEmpty(C14969e.m68169KU())) {
                    z = false;
                }
                if (!z2 && !z) {
                    return 1001;
                }
                C13636e.m63439rf();
                return !C13636e.isReady() ? 1002 : 0;
            }
            return 1000;
        } catch (Throwable th) {
            C15262b.m69613u(th);
            return 1003;
        }
    }

    /* JADX INFO: renamed from: G */
    public static int m63446G(C13606a.a aVar) {
        if (aVar.getAdTemplate().hasInnerEcFailed() || aVar.m63259qk()) {
            return C13606a.m63178a(aVar);
        }
        return 14;
    }

    /* JADX INFO: renamed from: ax */
    private static boolean m63458ax(Context context) {
        int iM71041dI = C15566au.m71041dI(context);
        int iM71042dJ = C15566au.m71042dJ(context);
        boolean zM71285aE = C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "4.10.30");
        if (iM71041dI == 0 && iM71042dJ == 0) {
            return false;
        }
        if (iM71041dI == 1 && zM71285aE) {
            return false;
        }
        return (iM71041dI == 0 && iM71042dJ == 1 && zM71285aE) ? false : true;
    }
}
