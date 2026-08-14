package com.kwad.components.p890ad.interstitial;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1012d.InterfaceC13781a;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.interstitial.p921a.C13171a;
import com.kwad.components.p890ad.interstitial.report.C13211c;
import com.kwad.components.p890ad.interstitial.report.realtime.C13213a;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15624l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13192f {
    public static void loadInterstitialAd(@NonNull KsScene ksScene, @NonNull final KsLoadManager.InterstitialAdListener interstitialAdListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!C15472o.m70427Gs().m70448Fx()) {
            C14994c.m68249e("KsAdInterstitialLoadManager", "loadInterstitialAd please init sdk first");
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    interstitialAdListener.onError(C15085e.aTe.errorCode, C15085e.aTe.msg + "sdk not init");
                }
            });
            return;
        }
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadInterstitialAd");
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        sceneImplCovert.setAdStyle(23);
        C13211c.m60505eZ().m60517p(sceneImplCovert.getPosId());
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64648a(new C13941d() { // from class: com.kwad.components.ad.interstitial.f.2
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i, final String str) {
                C13211c.m60505eZ().m60512a(i, str, sceneImplCovert.getPosId());
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        interstitialAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo59160a(@NonNull AdResultData adResultData, boolean z) {
                final List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
                if (adTemplateList.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C15624l.m71393at("insertAd_", "onInterstitialAdCacheFailed");
                    return;
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        try {
                            interstitialAdListener.onRequestResult(adTemplateList.size());
                        } catch (Throwable th) {
                            C14994c.printStackTraceOnly(th);
                        }
                    }
                });
                try {
                    if (C14513d.m67002f(InterfaceC13781a.class) != null) {
                        C14513d.m67002f(InterfaceC13781a.class);
                        adTemplateList.get(0);
                        C15136e.m69168eO(adTemplateList.get(0));
                    }
                } catch (Exception unused) {
                }
                C13211c.m60505eZ().m60514a(adTemplateList.get(0), z);
                C14479e.m66881b(sceneImplCovert, adTemplateList.size());
                SystemClock.elapsedRealtime();
                final ArrayList arrayList = new ArrayList();
                if (C15134c.m69148u(adResultData)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (AdTemplate adTemplate : adTemplateList) {
                        if (adTemplate != null) {
                            if (adTemplate.mAdScene == null) {
                                adTemplate.mAdScene = sceneImplCovert;
                            }
                            String strM68775M = C15132a.m68775M(C15136e.m69168eO(adTemplate));
                            if (!C15133b.m69014dJ(adTemplate)) {
                                C13213a.m60530fd();
                                C13213a.m60525J(adTemplate);
                            }
                            if (!TextUtils.isEmpty(strM68775M)) {
                                boolean zM60150w = C13171a.m60150w(adTemplate);
                                if (C14969e.m68138Jp() || zM60150w) {
                                    arrayList2.add(adTemplate);
                                }
                            } else {
                                arrayList2.add(adTemplate);
                            }
                        }
                    }
                    adResultData.setAdTemplateList(arrayList2);
                    arrayList.add(C13189e.m60237f(adResultData));
                } else {
                    for (AdTemplate adTemplate2 : adTemplateList) {
                        if (adTemplate2 != null) {
                            if (adTemplate2.mAdScene == null) {
                                adTemplate2.mAdScene = sceneImplCovert;
                            }
                            String strM68775M2 = C15132a.m68775M(C15136e.m69168eO(adTemplate2));
                            if (!C15133b.m69014dJ(adTemplate2)) {
                                C13213a.m60530fd();
                                C13213a.m60525J(adTemplate2);
                            }
                            AdResultData adResultDataM69142a = C15134c.m69142a(adResultData, adTemplate2);
                            if (!TextUtils.isEmpty(strM68775M2)) {
                                boolean zM60150w2 = C13171a.m60150w(adTemplate2);
                                if (C14969e.m68138Jp() || zM60150w2) {
                                    arrayList.add(C13189e.m60237f(adResultDataM69142a));
                                }
                            } else {
                                arrayList.add(C13189e.m60237f(adResultDataM69142a));
                            }
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C13213a.m60530fd();
                    C13213a.m60527a(C15085e.aTe);
                    C15624l.m71393at("insertAd_", "onInterstitialAdCacheFailed");
                    return;
                }
                C13211c.m60505eZ().m60515b(adTemplateList.get(0), z);
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.2.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        KsAdLoadManager.m59006O().m59011b(arrayList);
                        C15624l.m71393at("insertAd_", "onInterstitialAdCacheSuccess");
                        try {
                            C14478d.m66874a(sceneImplCovert.adStyle, SystemClock.elapsedRealtime() - jElapsedRealtime, 2);
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                        interstitialAdListener.onInterstitialAdLoad(arrayList);
                    }
                });
            }
        }).m64653wd());
    }
}
