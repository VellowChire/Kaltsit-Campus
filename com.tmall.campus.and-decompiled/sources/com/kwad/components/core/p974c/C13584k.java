package com.kwad.components.core.p974c;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.c.k */
/* JADX INFO: loaded from: classes5.dex */
public class C13584k extends AbstractC15099o<C13938a, AdResultData> {

    /* JADX INFO: renamed from: PG */
    private final C13951a f58571PG;

    /* JADX INFO: renamed from: a */
    public boolean mo63052a(C13951a c13951a, AdResultData adResultData) {
        return false;
    }

    public C13584k(C13951a c13951a) {
        this.f58571PG = c13951a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: m */
    public static void m63050m(AdResultData adResultData) {
        List<AdTemplate> proceedTemplateList = adResultData.getProceedTemplateList();
        C13574a c13574aM62994oI = C13574a.m62994oI();
        if (c13574aM62994oI == null || proceedTemplateList.size() <= 0) {
            return;
        }
        AdTemplate adTemplate = proceedTemplateList.get(0);
        C13578e c13578eM63013A = C13578e.m63013A(adResultData.getPosId());
        c13574aM62994oI.m62999oJ();
        c13574aM62994oI.m62998j(C13582i.m63036a(c13578eM63013A, adResultData));
        c13574aM62994oI.m62996a(C13578e.m63015aB(adTemplate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(@NonNull C13938a c13938a, @NonNull final AdResultData adResultData) {
        super.onSuccess(c13938a, adResultData);
        GlobalThreadPools.m69221Od().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.c.k.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13584k c13584k = C13584k.this;
                C13584k.m63050m(adResultData);
            }
        });
        if (mo63052a(this.f58571PG, adResultData)) {
            return;
        }
        C13951a.m64644a(this.f58571PG, adResultData, false);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onError(@NonNull C13938a c13938a, int i, String str) {
        super.onError(c13938a, i, str);
        C13951a.m64643a(this.f58571PG, i, str, false);
    }
}
