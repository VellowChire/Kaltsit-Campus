package com.kwad.components.p890ad.reward.p944g;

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
import com.kwad.components.p890ad.reward.KsRewardVideoAdControl;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.C13351e;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.components.C14513d;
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
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15624l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13292b {
    /* JADX INFO: renamed from: a */
    public static void m61114a(KsScene ksScene, @NonNull final C13293c c13293c) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        C13350d.m61340a(true, sceneImplCovert.getPosId());
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadRewardVideoAd");
        sceneImplCovert.setAdStyle(2);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64649a(new InterfaceC13947j() { // from class: com.kwad.components.ad.reward.g.b.2
            @Override // com.kwad.components.core.request.InterfaceC13947j
            @WorkerThread
            /* JADX INFO: renamed from: ak */
            public final void mo59161ak() {
                C13350d.m61350b(true, sceneImplCovert.posId);
            }
        }).m64648a(new C13942e() { // from class: com.kwad.components.ad.reward.g.b.1
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ boolean m61119a(AnonymousClass1 anonymousClass1, boolean z) {
                anonymousClass1.ajG = true;
                return true;
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i, final String str) {
                C13350d.m61339a(true, i, str, sceneImplCovert.getPosId());
                if (i != C15085e.aTe.errorCode && i != C15085e.aSZ.errorCode) {
                    C13349c.m61330c(true, i);
                }
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.b.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        c13293c.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.AbstractC13940c
            /* JADX INFO: renamed from: a */
            public final void mo59160a(@NonNull AdResultData adResultData, boolean z) {
                List list;
                ArrayList arrayList;
                C13350d.m61358c(true, sceneImplCovert.posId);
                List listM61113a = C13292b.m61113a(sceneImplCovert, adResultData.getProceedTemplateList());
                if (listM61113a.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                    C15624l.m71393at("rewardAd_", "onRewardVideoAdCacheFailed");
                    return;
                }
                AdVideoPreCacheConfig adVideoPreCacheConfigObtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, C14969e.m68098Ga());
                final ArrayList<KsRewardVideoAd> arrayList2 = new ArrayList();
                final AdTemplate adTemplate = (AdTemplate) listM61113a.get(0);
                arrayList2.add(new KsRewardVideoAdControl(adResultData));
                C13351e.m61372a(adTemplate, z, adVideoPreCacheConfigObtainVideoPreCacheConfig);
                C13350d.m61342a(true, (AdTemplate) listM61113a.get(0), listM61113a.size(), jElapsedRealtime);
                C14479e.m66881b(sceneImplCovert, listM61113a.size());
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.b.1.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        try {
                            KsAdLoadManager.m59006O().m59011b(arrayList2);
                            try {
                                C14478d.m66874a(sceneImplCovert.adStyle, SystemClock.elapsedRealtime() - jElapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            c13293c.m61120b(adTemplate, arrayList2);
                        } catch (Throwable unused) {
                        }
                        try {
                            C15547ab.callMethod(c13293c, "onRequestResult", Integer.valueOf(arrayList2.size()));
                        } catch (Throwable unused2) {
                        }
                    }
                });
                try {
                    if (C14513d.m67002f(InterfaceC13781a.class) != null) {
                        C14513d.m67002f(InterfaceC13781a.class);
                        listM61113a.get(0);
                        C15136e.m69168eO((AdTemplate) listM61113a.get(0));
                    }
                } catch (Exception unused) {
                }
                ArrayList arrayList3 = new ArrayList();
                C13350d.m61361d(true, adTemplate);
                final boolean zM68150KB = C14969e.m68150KB();
                boolean z2 = false;
                for (final KsRewardVideoAd ksRewardVideoAd : arrayList2) {
                    AdTemplate adTemplate2 = ((KsRewardVideoAdControl) ksRewardVideoAd).getAdTemplate();
                    AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate2);
                    if (adTemplate2.isNativeRewardPreview || C15132a.m68925cY(adInfoM69168eO)) {
                        list = listM61113a;
                        arrayList = arrayList3;
                    } else if (C15132a.m68880bj(adInfoM69168eO)) {
                        arrayList = arrayList3;
                        list = listM61113a;
                    } else {
                        final ArrayList arrayList4 = arrayList3;
                        C13061b.m59218a(adTemplate2, true, adVideoPreCacheConfigObtainVideoPreCacheConfig, new InterfaceC13060a() { // from class: com.kwad.components.ad.reward.g.b.1.3
                            @Override // com.kwad.components.p890ad.p900d.InterfaceC13060a
                            /* JADX INFO: renamed from: ai */
                            public final void mo59214ai() {
                                C14994c.m68247d("KsAdRewardLoadManager", "loadRewardVideoAd startCacheVideo onCacheTargetSuccess");
                                arrayList4.add(ksRewardVideoAd);
                                AdTemplate adTemplate3 = adTemplate;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C13292b.m61115a(adTemplate3, c13293c, arrayList4, jElapsedRealtime);
                                AnonymousClass1.m61119a(AnonymousClass1.this, true);
                            }

                            @Override // com.kwad.components.p890ad.p900d.InterfaceC13060a
                            /* JADX INFO: renamed from: aj */
                            public final void mo59215aj() {
                                if (!zM68150KB || AnonymousClass1.this.ajG) {
                                    return;
                                }
                                AdTemplate adTemplate3 = adTemplate;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C13292b.m61115a(adTemplate3, c13293c, arrayList2, jElapsedRealtime);
                            }
                        });
                        listM61113a = listM61113a;
                        arrayList3 = arrayList3;
                    }
                    arrayList.add(ksRewardVideoAd);
                    C13292b.m61115a(adTemplate, c13293c, arrayList, jElapsedRealtime);
                    arrayList3 = arrayList;
                    z2 = true;
                    listM61113a = list;
                }
                ArrayList arrayList5 = arrayList3;
                List list2 = listM61113a;
                C14994c.m68247d("KsAdRewardLoadManager", "loadRewardVideoAd after cache");
                if (!zM68150KB && !z2 && arrayList5.isEmpty()) {
                    C15085e c15085e = C15085e.aTf;
                    onError(c15085e.errorCode, c15085e.msg);
                    C15624l.m71393at("rewardAd_", "onRewardVideoAdCacheFailed");
                    return;
                }
                C13350d.m61359c(true, (AdTemplate) list2.get(0), list2.size(), jElapsedRealtime);
            }
        }).m64653wd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m61115a(final AdTemplate adTemplate, final C13293c c13293c, final List<KsRewardVideoAd> list, final long j) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.g.b.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15624l.m71393at("rewardAd_", "onRewardVideoAdCacheSuccess");
                c13293c.m61121b(adTemplate, list, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: a */
    public static List<AdTemplate> m61113a(SceneImpl sceneImpl, List<AdTemplate> list) {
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
                int iM68881bk = C15132a.m68881bk(adInfoM69168eO);
                if (adTemplate.isNativeRewardPreview) {
                    arrayList.add(adTemplate);
                } else if (C15132a.m68925cY(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                } else if (1 == iM68881bk && !TextUtils.isEmpty(C15132a.m68775M(adInfoM69168eO))) {
                    arrayList.add(adTemplate);
                } else if (C15132a.m68880bj(adInfoM69168eO)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}
