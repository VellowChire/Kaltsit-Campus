package com.kwad.components.p890ad.draw;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1037t.C13977t;
import com.kwad.components.core.request.C13941d;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.p890ad.KsAdLoadManager;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.response.helper.C15132a;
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

/* JADX INFO: renamed from: com.kwad.components.ad.draw.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13073d {
    public static void loadDrawAd(KsScene ksScene, @NonNull final KsLoadManager.DrawAdListener drawAdListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl sceneImplCovert = SceneImpl.covert(ksScene);
        if (sceneImplCovert.getAdNum() <= 0) {
            C13066d.m59247a(sceneImplCovert, "ad_num");
        }
        boolean zM64747b = C13977t.m64745wU().m64747b(sceneImplCovert, "loadDrawAd");
        sceneImplCovert.setAdStyle(6);
        C13066d.m59251b(sceneImplCovert);
        C14479e.m66883d(sceneImplCovert);
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        KsAdLoadManager.m59006O().m59009a(new C13951a.a().m64652e(new ImpInfo(sceneImplCovert)).m64651aZ(zM64747b).m64648a(new C13941d() { // from class: com.kwad.components.ad.draw.d.1
            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i, final String str) {
                C13066d.m59246a(sceneImplCovert, i, str, SystemClock.elapsedRealtime() - jElapsedRealtime2);
                C13066d.m59245a(sceneImplCovert, i, str);
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.draw.d.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        drawAdListener.onError(i, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.C13941d, com.kwad.components.core.request.InterfaceC13949l
            /* JADX INFO: renamed from: b */
            public final void mo59301b(@NonNull AdResultData adResultData) {
                C13066d.m59252b(sceneImplCovert, adResultData.getAdTemplateList().size(), SystemClock.elapsedRealtime() - jElapsedRealtime2);
                final ArrayList arrayList = new ArrayList();
                for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                    if (adTemplate != null) {
                        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                        if (adTemplate.adStyle != 6) {
                            C13066d.m59258l(adTemplate);
                        }
                        if (!C15132a.m68925cY(adInfoM69168eO) && TextUtils.isEmpty(C15132a.m68775M(adInfoM69168eO))) {
                            C13066d.m59258l(adTemplate);
                        } else {
                            arrayList.add(new C13071c(C15134c.m69142a(adResultData, adTemplate)));
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg + "(无视频资源)" : adResultData.testErrorMsg);
                } else {
                    C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.draw.d.1.2
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            KsAdLoadManager.m59006O().m59011b(arrayList);
                            try {
                                C14478d.m66874a(sceneImplCovert.adStyle, SystemClock.elapsedRealtime() - jElapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            drawAdListener.onDrawAdLoad(arrayList);
                            C13066d.m59255c(sceneImplCovert, arrayList.size(), SystemClock.elapsedRealtime() - jElapsedRealtime2);
                            C13066d.m59254c(sceneImplCovert);
                        }
                    });
                }
                C14479e.m66881b(sceneImplCovert, arrayList.size());
            }
        }).m64653wd());
    }
}
