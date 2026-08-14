package com.kwad.components.core.p974c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.c.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13587n implements InterfaceC13576c {
    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    public final String getName() {
        return "StrategyNetworkFirst";
    }

    /* JADX INFO: renamed from: com.kwad.components.core.c.n$1, reason: invalid class name */
    public class AnonymousClass1 extends C13584k {

        /* JADX INFO: renamed from: bJ */
        final /* synthetic */ C13951a f58577bJ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C13951a c13951a, C13951a c13951a2) {
            super(c13951a);
            this.f58577bJ = c13951a2;
        }

        @Override // com.kwad.components.core.p974c.C13584k
        /* JADX INFO: renamed from: a */
        public final boolean mo63052a(final C13951a c13951a, final AdResultData adResultData) {
            AdResultData adResultDataM63054e;
            final SceneImpl adScene = adResultData.getAdScene(c13951a.getPosId());
            final int adNum = adScene.getAdNum();
            if (adResultData.isAdResultDataEmpty()) {
                GlobalThreadPools.m69221Od().submit(new Runnable() { // from class: com.kwad.components.core.c.n.1.1
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        AnonymousClass1.this.m63058a(adScene, adResultData, adNum, new InterfaceC13585l() { // from class: com.kwad.components.core.c.n.1.1.1
                            @Override // com.kwad.components.core.p974c.InterfaceC13585l
                            /* JADX INFO: renamed from: pd */
                            public final void mo63053pd() {
                                RunnableC261251 runnableC261251 = RunnableC261251.this;
                                C13951a.m64644a(c13951a, adResultData, false);
                            }
                        });
                    }
                });
                return true;
            }
            if (adResultData.isBidding() && (adResultDataM63054e = C13586m.m63054e(c13951a)) != null && !adResultDataM63054e.isAdResultDataEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(adResultDataM63054e.getProceedTemplateList());
                arrayList.addAll(adResultData.getProceedTemplateList());
                List<AdTemplate> listM63056m = C13587n.m63056m(arrayList);
                List<AdTemplate> listSubList = listM63056m.subList(0, Math.min(adNum, listM63056m.size()));
                if (listSubList != null && listSubList.size() > 0) {
                    C13951a.m64644a(c13951a, new AdResultData(adResultData, adScene, listSubList), true);
                    return true;
                }
            }
            return false;
        }

        @Override // com.kwad.components.core.p974c.C13584k, com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
        /* JADX INFO: renamed from: a */
        public final void onError(@NonNull final C13938a c13938a, final int i, final String str) {
            GlobalThreadPools.m69221Od().submit(new Runnable() { // from class: com.kwad.components.core.c.n.1.2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    AnonymousClass1.this.m63058a(c13938a.getScene(), null, c13938a.getAdNum(), new InterfaceC13585l() { // from class: com.kwad.components.core.c.n.1.2.1
                        @Override // com.kwad.components.core.p974c.InterfaceC13585l
                        /* JADX INFO: renamed from: pd */
                        public final void mo63053pd() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            C13951a.m64643a(AnonymousClass1.this.f58577bJ, i, str, false);
                        }
                    });
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* JADX INFO: renamed from: a */
        public void m63058a(SceneImpl sceneImpl, @Nullable AdResultData adResultData, int i, InterfaceC13585l interfaceC13585l) throws Throwable {
            AdResultData adResultDataM63054e = C13586m.m63054e(this.f58577bJ);
            if (adResultDataM63054e == null || adResultDataM63054e.isAdResultDataEmpty()) {
                if (interfaceC13585l != null) {
                    interfaceC13585l.mo63053pd();
                    return;
                }
                return;
            }
            List<AdTemplate> listM63056m = C13587n.m63056m(adResultDataM63054e.getProceedTemplateList());
            List<AdTemplate> listSubList = listM63056m.subList(0, Math.min(i, listM63056m.size()));
            if (listSubList.size() > 0) {
                if (adResultData == null) {
                    adResultData = new AdResultData(sceneImpl);
                }
                C13951a.m64644a(this.f58577bJ, new AdResultData(adResultData, sceneImpl, listSubList), false);
            }
        }
    }

    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    /* JADX INFO: renamed from: d */
    public final void mo63005d(C13951a c13951a) {
        C13588o.m63060a(c13951a, new AnonymousClass1(c13951a, c13951a));
    }

    /* JADX INFO: renamed from: m */
    public static List<AdTemplate> m63056m(List<AdTemplate> list) {
        if (list == null) {
            return null;
        }
        Collections.sort(list, new a((byte) 0));
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (AdTemplate adTemplate : list) {
            long jM69178eY = C15136e.m69178eY(adTemplate);
            if (!hashSet.contains(Long.valueOf(jM69178eY))) {
                hashSet.add(Long.valueOf(jM69178eY));
                arrayList.add(adTemplate);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.c.n$a */
    public static class a implements Comparator<AdTemplate> {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(AdTemplate adTemplate, AdTemplate adTemplate2) {
            return m63059a(adTemplate, adTemplate2);
        }

        /* JADX INFO: renamed from: a */
        private static int m63059a(AdTemplate adTemplate, AdTemplate adTemplate2) {
            int iM69182fc = C15136e.m69182fc(adTemplate2) - C15136e.m69182fc(adTemplate);
            if (iM69182fc != 0) {
                return iM69182fc;
            }
            boolean z = adTemplate.fromCache;
            if (z && adTemplate2.fromCache) {
                return 0;
            }
            return z ? 1 : -1;
        }
    }
}
