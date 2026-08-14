package com.kwad.components.p890ad.p894c;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.InterfaceC13947j;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.p894c.p895a.C13040a;
import com.kwad.components.p890ad.p894c.p895a.InterfaceC13041b;
import com.kwad.components.p890ad.p894c.p897c.C13047c;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15624l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.c.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13057g {

    /* JADX INFO: renamed from: cf */
    public static KsScene f55061cf;

    public static void loadBannerAd(KsScene ksScene, @NonNull final KsLoadManager.BannerAdListener bannerAdListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!C15472o.m70427Gs().m70448Fx()) {
            C14994c.m68249e("KsAdBannerLoadManager", "loadBannerAd please init sdk first");
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.g.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    bannerAdListener.onError(C15085e.aTe.errorCode, C15085e.aTe.msg + "sdk not init");
                }
            });
            return;
        }
        ksScene.setAdNum(C14969e.m68154KF());
        f55061cf = ksScene;
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        C13047c.m59112a(sceneImplCovert, 1);
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadBannerAd");
        sceneImplCovert.setAdStyle(5);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64649a(new InterfaceC13947j() { // from class: com.kwad.components.ad.c.g.3
            @Override // com.kwad.components.core.request.InterfaceC13947j
            @WorkerThread
            /* JADX INFO: renamed from: ak */
            public final void mo59161ak() {
            }
        }).m64648a(new C13941d() { // from class: com.kwad.components.ad.c.g.2
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i, final String str) {
                int i2 = C15085e.aTe.errorCode;
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.g.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        bannerAdListener.onError(i, str);
                        C13047c.m59115a(sceneImplCovert, i, str, SystemClock.elapsedRealtime() - jElapsedRealtime, 0);
                        C13047c.m59121d(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo59160a(@NonNull AdResultData adResultData, boolean z) {
                List<AdTemplate> listM59206a = C13057g.m59206a(sceneImplCovert, adResultData.getAdTemplateList());
                if (listM59206a.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C15624l.m71393at("bannerAd_", "onBannerAdCacheFailed");
                    return;
                }
                C13047c.m59114a(sceneImplCovert, adResultData.getAdTemplateList().size(), SystemClock.elapsedRealtime() - jElapsedRealtime, 0);
                for (AdTemplate adTemplate : listM59206a) {
                    if (adTemplate != null && adTemplate.adStyle != 5) {
                        C13047c.m59124f(adTemplate);
                    }
                }
                AdVideoPreCacheConfig adVideoPreCacheConfigObtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, C14969e.m68098Ga());
                final AdTemplate adTemplate2 = (AdTemplate) listM59206a.get(0);
                C14479e.m66881b(sceneImplCovert, listM59206a.size());
                final C13058h c13058h = new C13058h(adResultData);
                C14969e.m68150KB();
                AdTemplate adTemplate3 = c13058h.getAdTemplate();
                if (C15132a.m68880bj(C15136e.m69168eO(adTemplate3))) {
                    C13057g.m59207a(adTemplate2, bannerAdListener, c13058h, jElapsedRealtime);
                } else {
                    C13040a.m59050a(adTemplate3, adVideoPreCacheConfigObtainVideoPreCacheConfig, new InterfaceC13041b() { // from class: com.kwad.components.ad.c.g.2.2
                        @Override // com.kwad.components.p890ad.p894c.p895a.InterfaceC13041b
                        /* JADX INFO: renamed from: ai */
                        public final void mo59052ai() {
                            C14994c.m68247d("KsAdBannerLoadManager", "loadFullScreenVideoAd startCacheVideo onCacheTargetSuccess");
                            AdTemplate adTemplate4 = adTemplate2;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            C13057g.m59207a(adTemplate4, bannerAdListener, c13058h, jElapsedRealtime);
                        }

                        @Override // com.kwad.components.p890ad.p894c.p895a.InterfaceC13041b
                        /* JADX INFO: renamed from: aj */
                        public final void mo59053aj() {
                            AdTemplate adTemplate4 = adTemplate2;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            C13057g.m59207a(adTemplate4, bannerAdListener, c13058h, jElapsedRealtime);
                        }
                    });
                }
                C14994c.m68247d("KsAdBannerLoadManager", "loadFullScreenVideoAd after cache");
                C13047c.m59113a(sceneImplCovert, listM59206a.size(), SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
        }).m64653wd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<AdTemplate> m59206a(SceneImpl sceneImpl, List<AdTemplate> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (AdTemplate adTemplate : list) {
            if (adTemplate != null) {
                if (adTemplate.mAdScene == null) {
                    adTemplate.mAdScene = sceneImpl;
                }
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                if (1 == C15132a.m68881bk(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                } else if (C15132a.m68880bj(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m59207a(final AdTemplate adTemplate, final KsLoadManager.BannerAdListener bannerAdListener, final KsBannerAd ksBannerAd, final long j) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.g.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15624l.m71393at("bannerAd_", "onBannerAdCacheSuccess");
                try {
                    C14478d.m66874a(C15136e.m69162eI(adTemplate), SystemClock.elapsedRealtime() - j, 2);
                    C13047c.m59116aw();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
                bannerAdListener.onBannerAdLoad(ksBannerAd);
            }
        });
    }
}
