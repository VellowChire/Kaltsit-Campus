package com.kwad.components.core.proxy;

import android.os.Bundle;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.l */
/* JADX INFO: loaded from: classes5.dex */
public class C13922l {
    private static volatile C13922l aiP;
    private final List<AbstractC13930m> mListeners = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vC */
    public static C13922l m64534vC() {
        if (aiP == null) {
            synchronized (C13922l.class) {
                try {
                    if (aiP == null) {
                        aiP = new C13922l();
                    }
                } finally {
                }
            }
        }
        return aiP;
    }

    /* JADX INFO: renamed from: a */
    public final void m64535a(final AbstractC13916f abstractC13916f, final Bundle bundle) {
        m64533d(new InterfaceC15341a<AbstractC13930m>() { // from class: com.kwad.components.core.proxy.l.1
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(AbstractC13930m abstractC13930m) {
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m64537e(final AbstractC13916f abstractC13916f) {
        m64533d(new InterfaceC15341a<AbstractC13930m>() { // from class: com.kwad.components.core.proxy.l.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(AbstractC13930m abstractC13930m) {
                abstractC13930m.mo60123d(abstractC13916f);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m64538f(final AbstractC13916f abstractC13916f) {
        m64533d(new InterfaceC15341a<AbstractC13930m>() { // from class: com.kwad.components.core.proxy.l.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(AbstractC13930m abstractC13930m) {
                abstractC13930m.mo60122c(abstractC13916f);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m64539g(final AbstractC13916f abstractC13916f) {
        m64533d(new InterfaceC15341a<AbstractC13930m>() { // from class: com.kwad.components.core.proxy.l.4
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(AbstractC13930m abstractC13930m) {
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m64536a(AbstractC13930m abstractC13930m) {
        this.mListeners.add(abstractC13930m);
    }

    /* JADX INFO: renamed from: d */
    private void m64533d(final InterfaceC15341a<AbstractC13930m> interfaceC15341a) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.proxy.l.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                for (AbstractC13930m abstractC13930m : C13922l.this.mListeners) {
                    if (abstractC13930m != null) {
                        try {
                            interfaceC15341a.accept(abstractC13930m);
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                    }
                }
            }
        });
    }
}
