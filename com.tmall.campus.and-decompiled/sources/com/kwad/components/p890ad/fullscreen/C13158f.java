package com.kwad.components.p890ad.fullscreen;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.offline.p1008a.p1012d.InterfaceC13781a;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13942e;
import com.kwad.components.core.request.InterfaceC13947j;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.p900d.C13061b;
import com.kwad.components.p890ad.p900d.InterfaceC13060a;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.C13351e;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15624l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13158f {
    /* JADX INFO: renamed from: a */
    public static void m60070a(KsScene ksScene, @NonNull final C13157e c13157e) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        C13350d.m61340a(false, sceneImplCovert.getPosId());
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadFullScreenVideoAd");
        sceneImplCovert.setAdStyle(3);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64649a(new InterfaceC13947j() { // from class: com.kwad.components.ad.fullscreen.f.2
            @Override // com.kwad.components.core.request.InterfaceC13947j
            @WorkerThread
            /* JADX INFO: renamed from: ak */
            public final void mo59161ak() {
                C13350d.m61350b(false, sceneImplCovert.posId);
            }
        }).m64648a(new C13942e() { // from class: com.kwad.components.ad.fullscreen.f.1
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ boolean m60075a(AnonymousClass1 anonymousClass1, boolean z) {
                anonymousClass1.ajG = true;
                return true;
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i, final String str) {
                C13350d.m61339a(false, i, str, sceneImplCovert.getPosId());
                if (i != C15085e.aTe.errorCode && i != C15085e.aSZ.errorCode) {
                    C13349c.m61330c(false, i);
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.f.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        c13157e.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo59160a(@NonNull AdResultData adResultData, boolean z) {
                List list;
                String str;
                C13350d.m61358c(false, sceneImplCovert.posId);
                List<AdTemplate> listM60069a = C13158f.m60069a(sceneImplCovert, adResultData.getAdTemplateList());
                String str2 = "onFullScreenVideoAdCacheFailed";
                if (listM60069a.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C15624l.m71393at("fullAd_", "onFullScreenVideoAdCacheFailed");
                    return;
                }
                AdVideoPreCacheConfig adVideoPreCacheConfigObtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, C14969e.m68098Ga());
                final ArrayList<KsFullScreenVideoAd> arrayList = new ArrayList();
                for (AdTemplate adTemplate : listM60069a) {
                    arrayList.add(new C13159g(C15134c.m69142a(adResultData, adTemplate)));
                    C13351e.m61372a(adTemplate, z, adVideoPreCacheConfigObtainVideoPreCacheConfig);
                }
                final AdTemplate adTemplate2 = (AdTemplate) listM60069a.get(0);
                C13350d.m61342a(false, adTemplate2, listM60069a.size(), jElapsedRealtime);
                C14479e.m66881b(sceneImplCovert, listM60069a.size());
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.f.1.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        try {
                            try {
                                C14478d.m66874a(sceneImplCovert.adStyle, SystemClock.elapsedRealtime() - jElapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            c13157e.m60067a(adTemplate2, arrayList);
                        } catch (Throwable unused) {
                        }
                        try {
                            C15547ab.callMethod(c13157e, "onRequestResult", Integer.valueOf(arrayList.size()));
                        } catch (Throwable unused2) {
                        }
                    }
                });
                try {
                    if (C14513d.m67002f(InterfaceC13781a.class) != null) {
                        C14513d.m67002f(InterfaceC13781a.class);
                        listM60069a.get(0);
                        C15136e.m69168eO((AdTemplate) listM60069a.get(0));
                    }
                } catch (Exception unused) {
                }
                final ArrayList arrayList2 = new ArrayList();
                C13350d.m61361d(false, adTemplate2);
                final boolean zM68150KB = C14969e.m68150KB();
                for (final KsFullScreenVideoAd ksFullScreenVideoAd : arrayList) {
                    AdTemplate adTemplate3 = ((C13159g) ksFullScreenVideoAd).getAdTemplate();
                    AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate3);
                    if (C15132a.m68880bj(adInfoM69168eO) || C15132a.m68925cY(adInfoM69168eO)) {
                        list = listM60069a;
                        str = str2;
                        arrayList2.add(ksFullScreenVideoAd);
                        this.ajG = true;
                        C13158f.m60071a(adTemplate2, c13157e, arrayList2, jElapsedRealtime);
                    } else {
                        list = listM60069a;
                        str = str2;
                        C13061b.m59218a(adTemplate3, false, adVideoPreCacheConfigObtainVideoPreCacheConfig, new InterfaceC13060a() { // from class: com.kwad.components.ad.fullscreen.f.1.3
                            @Override // com.kwad.components.p890ad.p900d.InterfaceC13060a
                            /* JADX INFO: renamed from: ai */
                            public final void mo59214ai() {
                                C14994c.m68247d("KsAdFullScreenLoadManager", "loadFullScreenVideoAd startCacheVideo onCacheTargetSuccess");
                                arrayList2.add(ksFullScreenVideoAd);
                                AnonymousClass1.m60075a(AnonymousClass1.this, true);
                                AdTemplate adTemplate4 = adTemplate2;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C13158f.m60071a(adTemplate4, c13157e, arrayList2, jElapsedRealtime);
                            }

                            @Override // com.kwad.components.p890ad.p900d.InterfaceC13060a
                            /* JADX INFO: renamed from: aj */
                            public final void mo59215aj() {
                                if (!zM68150KB || AnonymousClass1.this.ajG) {
                                    return;
                                }
                                AdTemplate adTemplate4 = adTemplate2;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C13158f.m60071a(adTemplate4, c13157e, arrayList, jElapsedRealtime);
                            }
                        });
                    }
                    listM60069a = list;
                    str2 = str;
                }
                List list2 = listM60069a;
                String str3 = str2;
                C14994c.m68247d("KsAdFullScreenLoadManager", "loadFullScreenVideoAd after cache");
                if (!zM68150KB && arrayList2.isEmpty()) {
                    C15085e c15085e = C15085e.aTf;
                    onError(c15085e.errorCode, c15085e.msg);
                    C15624l.m71393at("fullAd_", str3);
                    return;
                }
                C13350d.m61359c(false, (AdTemplate) list2.get(0), list2.size(), jElapsedRealtime);
            }
        }).m64653wd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m60071a(final AdTemplate adTemplate, final C13157e c13157e, final List<KsFullScreenVideoAd> list, final long j) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.f.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15624l.m71393at("fullAd_", "onFullScreenVideoAdCacheFailed");
                KsAdLoadManager.m59006O().m59011b(list);
                c13157e.m60068a(adTemplate, list, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<AdTemplate> m60069a(SceneImpl sceneImpl, List<AdTemplate> list) {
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
                if (1 == C15132a.m68881bk(adInfoM69168eO) && !TextUtils.isEmpty(C15132a.m68775M(adInfoM69168eO))) {
                    arrayList.add(adTemplate);
                } else if (C15132a.m68880bj(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                } else if (C15132a.m68925cY(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}
