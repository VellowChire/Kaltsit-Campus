package com.kwad.components.core.p1001j;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1007o.C13777a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.request.AbstractC13948k;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.j.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13761a {
    private static int aaL = 12;
    private static int aaM = 4;
    private static int aaN = 1;

    /* JADX INFO: renamed from: com.kwad.components.core.j.a$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        void mo60131e(@Nullable List<C13763c> list);

        void onError(int i, String str);

        void onRequestResult(int i);
    }

    /* JADX INFO: renamed from: a */
    public static void m63945a(@NonNull SceneImpl sceneImpl, a aVar) {
        m63942a(15, aaM, sceneImpl, C13765e.AGGREGATION, aVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m63948b(@NonNull SceneImpl sceneImpl, a aVar) {
        m63942a(17, aaN, sceneImpl, C13765e.aaY, aVar);
    }

    /* JADX INFO: renamed from: a */
    private static void m63942a(int i, int i2, @NonNull SceneImpl sceneImpl, final int i3, final a aVar) {
        SceneImpl sceneImplM87130clone = sceneImpl.m87130clone();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        sceneImplM87130clone.setAdStyle(i);
        sceneImplM87130clone.setAdNum(i2);
        m63943a(new ImpInfo(sceneImplM87130clone), null, false, true, new AbstractC13948k() { // from class: com.kwad.components.core.j.a.1
            @Override // com.kwad.components.core.request.InterfaceC13949l
            public final void onError(final int i4, final String str) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.j.a.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        aVar.onError(i4, str);
                    }
                });
            }

            @Override // com.kwad.components.core.request.InterfaceC13949l
            /* JADX INFO: renamed from: b */
            public final void mo59301b(@NonNull final AdResultData adResultData) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.j.a.1.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        try {
                            aVar.onRequestResult(adResultData.getAdTemplateList().size());
                        } catch (Throwable th) {
                            C14994c.printStackTraceOnly(th);
                        }
                    }
                });
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.j.a.1.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        aVar.mo60131e(C13761a.m63946b(adResultData.getAdTemplateList(), i3));
                        C13761a.m63944a(adResultData, jElapsedRealtime);
                    }
                });
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static List<C13763c> m63946b(List<AdTemplate> list, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<AdTemplate> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C13763c(it.next(), i));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63944a(AdResultData adResultData, long j) {
        AdTemplate adTemplate;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (adResultData.getAdTemplateList().size() <= 0 || (adTemplate = adResultData.getAdTemplateList().get(0)) == null) {
            return;
        }
        C13823a.m64115vL().m64136h(adTemplate, jElapsedRealtime - j);
    }

    /* JADX INFO: renamed from: a */
    private static void m63943a(final ImpInfo impInfo, List<String> list, boolean z, boolean z2, @NonNull final AbstractC13948k abstractC13948k, boolean z3) {
        final boolean z4 = false;
        final boolean z5 = true;
        final List list2 = null;
        final boolean z6 = false;
        new C13777a(impInfo) { // from class: com.kwad.components.core.j.a.2
            @Override // com.kwad.components.core.p1007o.C13777a, com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] */
            public final C13938a createRequest() {
                C13938a c13938a = new C13938a(impInfo, list2, z4, null);
                c13938a.m64619bS(z5 ? 1 : 0);
                return c13938a;
            }
        }.request(new AbstractC15099o<C13938a, AdResultData>() { // from class: com.kwad.components.core.j.a.3
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m63951o(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m63950n((AdResultData) baseResultData);
            }

            /* JADX INFO: renamed from: n */
            private void m63950n(@NonNull AdResultData adResultData) {
                if (adResultData.isAdResultDataEmpty() && !z6) {
                    abstractC13948k.onError(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg);
                } else {
                    abstractC13948k.mo59301b(adResultData);
                }
            }

            /* JADX INFO: renamed from: o */
            private void m63951o(int i, String str) {
                abstractC13948k.onError(i, str);
            }
        });
    }
}
