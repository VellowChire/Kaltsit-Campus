package com.kwad.components.p890ad.splashscreen;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13487b {

    /* JADX INFO: renamed from: jk */
    private static final Handler f57824jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.b$b */
    public static class b {

        /* JADX INFO: renamed from: Gy */
        private volatile boolean f57850Gy;

        private b() {
            this.f57850Gy = false;
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m62269a(b bVar, boolean z) {
            bVar.f57850Gy = true;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.b$a */
    public static class a {

        /* JADX INFO: renamed from: Gx */
        private volatile boolean f57849Gx;

        private a() {
            this.f57849Gx = false;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static void loadSplashScreenAd(@NonNull KsScene ksScene, @NonNull final KsLoadManager.SplashScreenAdListener splashScreenAdListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        C13505b.m62406mv();
        C13505b.m62407x(sceneImplCovert.getPosId());
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadSplashScreenAd");
        sceneImplCovert.setAdStyle(4);
        sceneImplCovert.setAdNum(1);
        C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashScreenAd ");
        byte b2 = 0;
        final a aVar = new a(b2);
        aVar.f57849Gx = false;
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        final ImpInfo impInfo = new ImpInfo(sceneImplCovert);
        final b bVar = new b(b2);
        C13823a.m64115vL().m64145vN();
        Handler handler = f57824jk;
        handler.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13487b.m62256a(impInfo);
            }
        }, 15000L);
        final AbstractRunnableC15583bi abstractRunnableC15583bi = new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                b.m62269a(bVar, true);
                C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd mTimeOutRunnable timeOut");
                KsLoadManager.SplashScreenAdListener splashScreenAdListener2 = splashScreenAdListener;
                C15085e c15085e = C15085e.aTg;
                splashScreenAdListener2.onError(c15085e.errorCode, c15085e.msg);
                C13505b.m62406mv();
                C15085e c15085e2 = C15085e.aTg;
                C13505b.m62397c(false, c15085e2.errorCode, c15085e2.msg, sceneImplCovert.getPosId());
                C13823a.m64115vL().m64125bQ(4);
            }
        };
        int iM68205a = C14969e.m68205a(C13488a.f57851Hj);
        if (iM68205a < 0) {
            iM68205a = 5000;
        }
        handler.postDelayed(abstractRunnableC15583bi, iM68205a);
        final long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        C13505b.m62406mv();
        C13505b.m62401f(sceneImplCovert.getPosId(), jElapsedRealtime3);
        SplashPreloadManager.m62243lZ().m62249a(sceneImplCovert.getPosId(), 2);
        List<String> listM62252ma = SplashPreloadManager.m62243lZ().m62252ma();
        List<Integer> listM62251i = SplashPreloadManager.m62243lZ().m62251i(listM62252ma);
        C13505b.m62406mv();
        C13505b.m62369a(sceneImplCovert.getPosId(), listM62252ma, listM62251i);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(impInfo).m64650aY(true).m64651aZ(zM64747b).m64648a(new C13941d() { // from class: com.kwad.components.ad.splashscreen.b.3
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo62265a(final int i, final String str, boolean z) {
                if (bVar.f57850Gy) {
                    return;
                }
                C13487b.f57824jk.removeCallbacks(abstractRunnableC15583bi);
                if (!aVar.f57849Gx && i != C15085e.aTe.errorCode) {
                    C13505b.m62406mv();
                    C13505b.m62394b(z, i, str, sceneImplCovert.getPosId());
                    C13505b.m62406mv();
                    C13505b.m62397c(z, i, str, sceneImplCovert.getPosId());
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.b.3.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        splashScreenAdListener.onError(i, str);
                        if (i == C15085e.aTh.errorCode) {
                            C13823a.m64115vL().m64125bQ(0);
                        } else {
                            C13823a.m64115vL().m64125bQ(3);
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00ed A[Catch: all -> 0x00ae, TryCatch #2 {all -> 0x00ae, blocks: (B:9:0x0061, B:11:0x006a, B:14:0x0080, B:16:0x0094, B:20:0x00b3, B:22:0x00bf, B:24:0x00d5, B:26:0x00e1, B:28:0x00ed, B:31:0x00f7, B:34:0x0106, B:35:0x012b, B:37:0x0146, B:40:0x0155, B:41:0x0178, B:43:0x0181, B:47:0x01a0, B:48:0x01c1), top: B:67:0x0061 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0146 A[Catch: all -> 0x00ae, TryCatch #2 {all -> 0x00ae, blocks: (B:9:0x0061, B:11:0x006a, B:14:0x0080, B:16:0x0094, B:20:0x00b3, B:22:0x00bf, B:24:0x00d5, B:26:0x00e1, B:28:0x00ed, B:31:0x00f7, B:34:0x0106, B:35:0x012b, B:37:0x0146, B:40:0x0155, B:41:0x0178, B:43:0x0181, B:47:0x01a0, B:48:0x01c1), top: B:67:0x0061 }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0178 A[Catch: all -> 0x00ae, TryCatch #2 {all -> 0x00ae, blocks: (B:9:0x0061, B:11:0x006a, B:14:0x0080, B:16:0x0094, B:20:0x00b3, B:22:0x00bf, B:24:0x00d5, B:26:0x00e1, B:28:0x00ed, B:31:0x00f7, B:34:0x0106, B:35:0x012b, B:37:0x0146, B:40:0x0155, B:41:0x0178, B:43:0x0181, B:47:0x01a0, B:48:0x01c1), top: B:67:0x0061 }] */
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo59160a(@NonNull final AdResultData adResultData, boolean z) {
                boolean z2;
                boolean zM62250h;
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.b.3.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        try {
                            splashScreenAdListener.onRequestResult(adResultData.getAdTemplateList().size());
                            C13504a.m62360mt().m62366w(sceneImplCovert.getPosId());
                        } catch (Throwable th) {
                            C14994c.printStackTraceOnly(th);
                        }
                    }
                });
                try {
                    if (C13487b.m62259a(adResultData, aVar, this, z, sceneImplCovert.posId)) {
                        return;
                    }
                    AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
                    adTemplate.loadDataTime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    adTemplate.requestStartTime = jElapsedRealtime;
                    adTemplate.notNetworkRequest = z;
                    C13505b.m62406mv();
                    C13505b.m62400e(adTemplate, jElapsedRealtime3);
                    C14479e.m66881b(sceneImplCovert, 1);
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    KsSplashScreenAdControl ksSplashScreenAdControl = new KsSplashScreenAdControl(sceneImplCovert, adResultData);
                    if (C14969e.m68210a(C13488a.f57855Hn)) {
                        try {
                            SplashPreloadManager.m62243lZ();
                            if (SplashPreloadManager.m62241i(adResultData)) {
                                if (C13487b.m62258a(bVar, adTemplate, jElapsedRealtime4, jElapsedRealtime3, abstractRunnableC15583bi)) {
                                    return;
                                }
                                C13487b.m62257a(splashScreenAdListener, ksSplashScreenAdControl, adTemplate, jElapsedRealtime, 1);
                                if (SplashPreloadManager.m62243lZ().m62250h(adResultData)) {
                                    C13505b.m62406mv();
                                    C13505b.m62372a(adTemplate, 2, jElapsedRealtime4, jElapsedRealtime3);
                                    C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd cache returned");
                                    C13823a.m64115vL().m64125bQ(1);
                                    adTemplate.splashAdLoadType = 2;
                                    return;
                                }
                                if (SplashPreloadManager.m62243lZ().m62248a(adResultData, true, 1) > 0) {
                                    C13505b.m62406mv();
                                    C13505b.m62372a(adTemplate, 3, jElapsedRealtime4, jElapsedRealtime3);
                                    C13823a.m64115vL().m64125bQ(2);
                                    adTemplate.splashAdLoadType = 1;
                                    return;
                                }
                                C13505b.m62406mv();
                                C13505b.m62391b(adTemplate, 4, jElapsedRealtime4, jElapsedRealtime3);
                                return;
                            }
                            SplashPreloadManager.m62243lZ();
                            if (!SplashPreloadManager.m62241i(adResultData)) {
                                SplashPreloadManager.m62243lZ();
                                if (!SplashPreloadManager.m62242j(adResultData)) {
                                    if (C13487b.m62258a(bVar, adTemplate, jElapsedRealtime4, jElapsedRealtime3, abstractRunnableC15583bi)) {
                                        return;
                                    }
                                    C13487b.m62257a(splashScreenAdListener, ksSplashScreenAdControl, adTemplate, jElapsedRealtime, 2);
                                    C13505b.m62406mv();
                                    C13505b.m62372a(adTemplate, 8, jElapsedRealtime4, jElapsedRealtime3);
                                    C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd live no cache returned");
                                    C13823a.m64115vL().m64125bQ(5);
                                    return;
                                }
                            }
                            zM62250h = SplashPreloadManager.m62243lZ().m62250h(adResultData);
                            C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd onSuccess " + zM62250h);
                            if (!zM62250h) {
                                if (C13487b.m62258a(bVar, adTemplate, jElapsedRealtime4, jElapsedRealtime3, abstractRunnableC15583bi)) {
                                    return;
                                }
                                C13487b.m62257a(splashScreenAdListener, ksSplashScreenAdControl, adTemplate, jElapsedRealtime, 2);
                                C13505b.m62406mv();
                                C13505b.m62372a(adTemplate, 2, jElapsedRealtime4, jElapsedRealtime3);
                                C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd cache returned");
                                C13823a.m64115vL().m64125bQ(1);
                                adTemplate.splashAdLoadType = 2;
                                return;
                            }
                            SplashPreloadManager.m62243lZ();
                            try {
                                if (!SplashPreloadManager.m62241i(adResultData)) {
                                    if (!bVar.f57850Gy) {
                                        C13487b.f57824jk.removeCallbacks(abstractRunnableC15583bi);
                                        C13505b.m62406mv();
                                        C13505b.m62391b(adTemplate, 5, jElapsedRealtime4, jElapsedRealtime3);
                                        aVar.f57849Gx = true;
                                        mo62265a(C15085e.aTf.errorCode, "请求成功，但缓存未命中", z);
                                        C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd no cache returned");
                                        C13823a.m64115vL().m64125bQ(3);
                                        return;
                                    }
                                    C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
                                    return;
                                }
                                C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd image returned");
                                int iM62248a = SplashPreloadManager.m62243lZ().m62248a(adResultData, true, 1);
                                if (C13487b.m62258a(bVar, adTemplate, jElapsedRealtime4, jElapsedRealtime3, abstractRunnableC15583bi)) {
                                    return;
                                }
                                if (iM62248a > 0) {
                                    C13487b.m62257a(splashScreenAdListener, ksSplashScreenAdControl, adTemplate, jElapsedRealtime, 2);
                                    C13505b.m62406mv();
                                    C13505b.m62372a(adTemplate, 3, jElapsedRealtime4, jElapsedRealtime3);
                                    C13823a.m64115vL().m64125bQ(2);
                                    adTemplate.splashAdLoadType = 1;
                                    return;
                                }
                                C13505b.m62406mv();
                                C13505b.m62391b(adTemplate, 4, jElapsedRealtime4, jElapsedRealtime3);
                                aVar.f57849Gx = true;
                                C15085e c15085e = C15085e.aTh;
                                mo62265a(c15085e.errorCode, c15085e.msg, z);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                z2 = ksSplashScreenAdControl;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = z;
                        }
                    } else {
                        SplashPreloadManager.m62243lZ();
                        if (!SplashPreloadManager.m62241i(adResultData)) {
                        }
                        zM62250h = SplashPreloadManager.m62243lZ().m62250h(adResultData);
                        C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd onSuccess " + zM62250h);
                        if (!zM62250h) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z2 = z;
                }
                ServiceProvider.reportSdkCaughtException(th);
                C15085e c15085e2 = C15085e.aTj;
                mo62265a(c15085e2.errorCode, c15085e2.msg, z2);
            }
        }).m64653wd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m62258a(b bVar, AdTemplate adTemplate, long j, long j2, Runnable runnable) {
        if (bVar.f57850Gy) {
            C13505b.m62406mv();
            C13505b.m62391b(adTemplate, 7, j, j2);
            C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
            return true;
        }
        f57824jk.removeCallbacks(runnable);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m62257a(final KsLoadManager.SplashScreenAdListener splashScreenAdListener, final KsSplashScreenAd ksSplashScreenAd, final AdTemplate adTemplate, final long j, final int i) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.b.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    KsAdLoadManager.m59006O().m59010a(ksSplashScreenAd);
                    try {
                        C14478d.m66874a(C15136e.m69162eI(adTemplate), SystemClock.elapsedRealtime() - j, i);
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    splashScreenAdListener.onSplashScreenAdLoad(ksSplashScreenAd);
                    C13504a.m62360mt().m62363am(adTemplate);
                } catch (Throwable th2) {
                    C14994c.printStackTrace(th2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m62259a(AdResultData adResultData, a aVar, C13941d c13941d, boolean z, long j) {
        if (adResultData.getAdTemplateList().size() != 0) {
            return false;
        }
        C13505b.m62406mv();
        C13505b.m62397c(z, C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg, j);
        aVar.f57849Gx = true;
        c13941d.mo62265a(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg, z);
        C13823a.m64115vL().m64125bQ(3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m62256a(ImpInfo impInfo) {
        final SceneImpl sceneImpl = impInfo.adScene;
        if (TextUtils.isEmpty(sceneImpl.getBidResponse()) && TextUtils.isEmpty(sceneImpl.getBidResponseV2())) {
            C13823a.m64115vL().m64146vO();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            C13505b.m62406mv();
            C13505b.m62408y(sceneImpl.posId);
            sceneImpl.setAdStyle(4);
            sceneImpl.setAdNum(5);
            ImpInfo impInfo2 = new ImpInfo(sceneImpl);
            C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashScreenCache ");
            KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(impInfo2).m64651aZ(false).m64648a(new C13941d() { // from class: com.kwad.components.ad.splashscreen.b.5
                @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
                public final void onError(int i, String str) {
                    C13505b.m62406mv();
                    C13505b.m62389b(i, str, sceneImpl.getPosId());
                }

                @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
                /* JADX INFO: renamed from: b */
                public final void mo59301b(@NonNull AdResultData adResultData) {
                    try {
                        if (adResultData.getAdTemplateList().size() > 0) {
                            C14994c.m68247d("KsAdSplashScreenLoadManager", "loadSplashScreenCache onSuccess:" + adResultData.getAdTemplateList().size() + " saved " + SplashPreloadManager.m62243lZ().m62248a(adResultData, false, 2));
                            C13505b.m62406mv();
                            C13505b.m62380a(adResultData.getAdTemplateList(), SystemClock.elapsedRealtime() - jElapsedRealtime, sceneImpl.getPosId());
                            C13823a.m64115vL().m64126bR(adResultData.getAdTemplateList().size());
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }
            }).m64653wd());
        }
    }
}
