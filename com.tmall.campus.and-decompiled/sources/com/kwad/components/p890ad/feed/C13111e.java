package com.kwad.components.p890ad.feed;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.model.FeedType;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.feed.C13109c;
import com.kwad.components.p890ad.feed.monitor.C13114a;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13111e {
    /* JADX INFO: renamed from: a */
    public static void m59578a(KsScene ksScene, @NonNull final KsLoadManager.FeedAdListener feedAdListener, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!C15472o.m70427Gs().m70448Fx()) {
            C14994c.m68249e("KsAdFeedLoadManager", "loadConfigFeedAd please init sdk first");
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.e.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    feedAdListener.onError(C15085e.aTe.errorCode, C15085e.aTe.msg + "sdk not init");
                }
            });
            return;
        }
        SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        C14479e.m66883d(sceneImplCovert);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C13115b.m59584M(sceneImplCovert.getAdNum());
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadConfigFeedAd");
        sceneImplCovert.setAdStyle(1);
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64648a(new AnonymousClass2(feedAdListener, sceneImplCovert, z, jElapsedRealtime2, jElapsedRealtime)).m64653wd());
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.e$2, reason: invalid class name */
    public class AnonymousClass2 extends C13941d {

        /* JADX INFO: renamed from: cg */
        final /* synthetic */ SceneImpl f55412cg;

        /* JADX INFO: renamed from: ch */
        final /* synthetic */ long f55413ch;

        /* JADX INFO: renamed from: gZ */
        final /* synthetic */ KsLoadManager.FeedAdListener f55414gZ;

        /* JADX INFO: renamed from: hE */
        final /* synthetic */ boolean f55415hE;

        /* JADX INFO: renamed from: hF */
        final /* synthetic */ long f55416hF;

        public AnonymousClass2(KsLoadManager.FeedAdListener feedAdListener, SceneImpl sceneImpl, boolean z, long j, long j2) {
            this.f55414gZ = feedAdListener;
            this.f55412cg = sceneImpl;
            this.f55415hE = z;
            this.f55416hF = j;
            this.f55413ch = j2;
        }

        @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
        public final void onError(final int i, final String str) {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.e.2.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    AnonymousClass2.this.f55414gZ.onError(i, str);
                }
            });
            C13115b.m59605f(i, str);
            if (i == C15085e.aSZ.errorCode || i == C15085e.aTe.errorCode) {
                return;
            }
            C13115b.m59607h(i, str);
        }

        @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
        /* JADX INFO: renamed from: b */
        public final void mo59301b(@NonNull AdResultData adResultData) {
            final ArrayList arrayList = new ArrayList();
            List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
            C14994c.m68247d("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + adTemplateList.size());
            if (adTemplateList.isEmpty()) {
                C13115b.m59603cn();
            }
            String str = null;
            for (AdTemplate adTemplate : adTemplateList) {
                if (adTemplate != null) {
                    AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                    if (!FeedType.checkTypeValid(adTemplate)) {
                        str = String.format("(模板不匹配materialType:%s_feedType:%s)", Integer.valueOf(C15132a.m68881bk(adInfoM69168eO)), FeedType.fromInt(adTemplate.type, adTemplate.defaultType));
                        C13115b.m59599b(C15132a.m68881bk(adInfoM69168eO), adTemplate.type, adTemplate);
                    } else {
                        adTemplate.mAdScene = this.f55412cg;
                        if (!TextUtils.isEmpty(C15132a.m68775M(adInfoM69168eO))) {
                            Pair<Integer, String> pairM59583q = C13114a.m59583q(adTemplate);
                            C13115b.m59606g(((Integer) pairM59583q.first).intValue(), (String) pairM59583q.second);
                        }
                        arrayList.add(new C13109c(C15134c.m69142a(adResultData, adTemplate), this.f55415hE));
                    }
                }
            }
            C14994c.m68247d("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + arrayList.size());
            C13115b.m59585N(arrayList.size());
            if (arrayList.isEmpty()) {
                C13115b.m59605f(C15085e.aTe.errorCode, C15085e.aTe.msg + str);
                onError(C15085e.aTe.errorCode, C15085e.aTe.msg + str);
                C14994c.m68247d("KsAdFeedLoadManager", "loadFeedAd onError");
                return;
            }
            C14479e.m66881b(this.f55412cg, arrayList.size());
            if (C14969e.m68136Jn() && (!C15472o.m70427Gs().m70445Fu() || (C15472o.m70427Gs().m70445Fu() && C14969e.m68137Jo() == 1))) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.e.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13115b.m59587a(arrayList.size(), SystemClock.elapsedRealtime() - AnonymousClass2.this.f55416hF);
                        KsAdLoadManager.m59006O().m59011b(arrayList);
                        try {
                            C14478d.m66874a(AnonymousClass2.this.f55412cg.adStyle, SystemClock.elapsedRealtime() - AnonymousClass2.this.f55413ch, 1);
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                        AnonymousClass2.this.f55414gZ.onFeedAdLoad(arrayList);
                        C13115b.m59590a(AnonymousClass2.this.f55412cg.getPosId(), (List<KsFeedAd>) arrayList);
                    }
                });
            } else {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.e.2.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        final int size = arrayList.size();
                        final int[] iArr = {0};
                        for (final KsFeedAd ksFeedAd : arrayList) {
                            final C13109c c13109c = (C13109c) ksFeedAd;
                            C14994c.m68247d("KsAdFeedLoadManager", "ksFeedAd " + ksFeedAd);
                            final int i = C15133b.m69006dD(c13109c.getAdTemplate()) ? 3 : 2;
                            final long jElapsedRealtime = SystemClock.elapsedRealtime();
                            c13109c.m59550a(new C13109c.a() { // from class: com.kwad.components.ad.feed.e.2.3.1
                                @Override // com.kwad.components.p890ad.feed.C13109c.a
                                /* JADX INFO: renamed from: e */
                                public final void mo59551e(int i2, String str2) {
                                    C14994c.m68247d("KsAdFeedLoadManager", "ksFeedAd onLoadFinished" + c13109c);
                                    C13115b.m59592a(((C13109c) ksFeedAd).getAdTemplate(), i2, i, SystemClock.elapsedRealtime() - jElapsedRealtime, str2);
                                    int[] iArr2 = iArr;
                                    int i3 = iArr2[0] + 1;
                                    iArr2[0] = i3;
                                    int i4 = size;
                                    if (i3 == i4) {
                                        C13115b.m59587a(i4, SystemClock.elapsedRealtime() - AnonymousClass2.this.f55416hF);
                                        KsAdLoadManager.m59006O().m59011b(arrayList);
                                        try {
                                            C14478d.m66874a(AnonymousClass2.this.f55412cg.adStyle, SystemClock.elapsedRealtime() - AnonymousClass2.this.f55413ch, 1);
                                        } catch (Throwable th) {
                                            ServiceProvider.reportSdkCaughtException(th);
                                        }
                                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                        AnonymousClass2.this.f55414gZ.onFeedAdLoad(arrayList);
                                        C13115b.m59590a(AnonymousClass2.this.f55412cg.getPosId(), (List<KsFeedAd>) arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }
}
