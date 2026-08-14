package com.kwad.components.core.p976e.p977a;

import android.app.Activity;
import com.kwad.components.p890ad.p892b.p893a.AbstractC13029c;
import com.kwad.components.p890ad.p892b.p893a.InterfaceC13027a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.e.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13594e {

    /* JADX INFO: renamed from: Qb */
    private final List<InterfaceC13591b> f58603Qb;

    /* JADX INFO: renamed from: Qc */
    private final Stack<AdTemplate> f58604Qc;

    /* JADX INFO: renamed from: Qd */
    private final AtomicBoolean f58605Qd;

    /* JADX INFO: renamed from: Qe */
    private final Set<String> f58606Qe;
    private final String TAG;

    /* JADX INFO: renamed from: rR */
    private final AtomicBoolean f58607rR;

    public /* synthetic */ C13594e(byte b) {
        this();
    }

    private C13594e() {
        this.TAG = "InstalledActivateManager";
        this.f58603Qb = new CopyOnWriteArrayList();
        this.f58604Qc = new Stack<>();
        this.f58607rR = new AtomicBoolean();
        this.f58605Qd = new AtomicBoolean();
        this.f58606Qe = new HashSet();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.e.a.e$a */
    public static class a {

        /* JADX INFO: renamed from: Qi */
        private static final C13594e f58614Qi = new C13594e(0);
    }

    /* JADX INFO: renamed from: pu */
    public static C13594e m63099pu() {
        return a.f58614Qi;
    }

    public final boolean isShowing() {
        return this.f58607rR.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m63101a(InterfaceC13591b interfaceC13591b) {
        this.f58603Qb.add(interfaceC13591b);
    }

    /* JADX INFO: renamed from: b */
    public final void m63103b(InterfaceC13591b interfaceC13591b) {
        this.f58603Qb.remove(interfaceC13591b);
    }

    /* JADX INFO: renamed from: fh */
    public final void m63105fh() {
        this.f58607rR.set(true);
        Iterator<InterfaceC13591b> it = this.f58603Qb.iterator();
        while (it.hasNext()) {
            it.next().mo63090ps();
        }
    }

    /* JADX INFO: renamed from: eS */
    public final void m63104eS() {
        this.f58607rR.set(false);
        Iterator<InterfaceC13591b> it = this.f58603Qb.iterator();
        while (it.hasNext()) {
            it.next().mo60132gk();
        }
    }

    /* JADX INFO: renamed from: aE */
    public final synchronized void m63102aE(AdTemplate adTemplate) {
        String strM68795aE = C15132a.m68795aE(C15136e.m69168eO(adTemplate));
        if (C15133b.m69093ed(adTemplate) && !this.f58606Qe.contains(strM68795aE)) {
            this.f58606Qe.add(strM68795aE);
            m63095aF(adTemplate);
        }
    }

    /* JADX INFO: renamed from: aF */
    private void m63095aF(final AdTemplate adTemplate) {
        if (this.f58605Qd.get() || this.f58607rR.get()) {
            C14994c.m68247d("InstalledActivateManager", "mLoadDisable: " + this.f58607rR.get() + ", mLoadDisable: " + this.f58605Qd.get());
            this.f58604Qc.add(adTemplate);
            return;
        }
        C14994c.m68247d("InstalledActivateManager", "showInstalledActivate");
        this.f58605Qd.set(true);
        C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.a.e.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                final InterfaceC13027a interfaceC13027a = (InterfaceC13027a) C14513d.m67002f(InterfaceC13027a.class);
                if (interfaceC13027a != null && interfaceC13027a.mo59038X()) {
                    interfaceC13027a.mo59039a(new AbstractC13029c() { // from class: com.kwad.components.core.e.a.e.1.1
                        @Override // com.kwad.components.p890ad.p892b.p893a.AbstractC13029c, com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b
                        /* JADX INFO: renamed from: Z */
                        public final void mo59042Z() {
                            interfaceC13027a.mo59040b(this);
                            m63108pw();
                            C14994c.m68247d("InstalledActivateManager", "startShow onPushAdClose");
                        }
                    });
                } else {
                    m63108pw();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: pw */
            public void m63108pw() {
                C14962b.m68046LW();
                if (!C14962b.isEnable()) {
                    C13594e.this.f58605Qd.set(false);
                    return;
                }
                C14962b.m68046LW();
                if (C14962b.getCurrentActivity() != null) {
                    C14962b.m68046LW();
                    if (C14962b.isAppOnForeground()) {
                        m63109px();
                        return;
                    }
                }
                C14962b.m68046LW();
                C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.core.e.a.e.1.2
                    @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                    /* JADX INFO: renamed from: onActivityResumed */
                    public final void mo60123d(Activity activity) {
                        super.mo60123d(activity);
                        C14962b.m68046LW();
                        C14962b.m68050b((InterfaceC14963c) this);
                        C14994c.m68247d("InstalledActivateManager", "startShow onBackToForeground");
                        m63109px();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: px */
            public void m63109px() {
                C14994c.m68247d("InstalledActivateManager", "startShow");
                C13594e.this.m63096aG(adTemplate);
                C13594e.this.f58605Qd.set(false);
                C13594e.this.f58606Qe.remove(C15132a.m68795aE(C15136e.m69168eO(adTemplate)));
            }
        }, C15133b.m69095ee(adTemplate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aG */
    public void m63096aG(AdTemplate adTemplate) {
        if (m63094a(adTemplate, new InterfaceC13591b() { // from class: com.kwad.components.core.e.a.e.2
            @Override // com.kwad.components.core.p976e.p977a.InterfaceC13591b
            /* JADX INFO: renamed from: ps */
            public final void mo63090ps() {
                C14994c.m68247d("InstalledActivateManager", "onViewShow");
                C13594e.this.m63105fh();
            }

            @Override // com.kwad.components.core.p976e.p977a.InterfaceC13591b
            /* JADX INFO: renamed from: gk */
            public final void mo60132gk() {
                C14994c.m68247d("InstalledActivateManager", "onViewClose");
                C13594e.this.m63104eS();
                C13594e.this.m63100pv();
            }
        })) {
            return;
        }
        m63100pv();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m63094a(AdTemplate adTemplate, InterfaceC13591b interfaceC13591b) {
        C14994c.m68247d("InstalledActivateManager", "showToActivityWindow");
        return new C13597h().m63122b(adTemplate, interfaceC13591b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pv */
    public synchronized void m63100pv() {
        if (this.f58604Qc.isEmpty()) {
            return;
        }
        m63095aF(this.f58604Qc.pop());
    }
}
