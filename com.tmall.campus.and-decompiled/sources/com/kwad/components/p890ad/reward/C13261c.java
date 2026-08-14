package com.kwad.components.p890ad.reward;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13285m;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13261c {

    /* JADX INFO: renamed from: sc */
    private final Set<InterfaceC13285m> f56545sc;

    public /* synthetic */ C13261c(byte b) {
        this();
    }

    private C13261c() {
        this.f56545sc = new HashSet();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.c$a */
    public static class a {

        /* JADX INFO: renamed from: sf */
        private static final C13261c f56548sf = new C13261c(0);
    }

    /* JADX INFO: renamed from: gz */
    public static C13261c m60949gz() {
        return a.f56548sf;
    }

    /* JADX INFO: renamed from: a */
    public final void m60950a(InterfaceC13285m interfaceC13285m) {
        if (interfaceC13285m != null) {
            this.f56545sc.add(interfaceC13285m);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60951b(InterfaceC13285m interfaceC13285m) {
        this.f56545sc.remove(interfaceC13285m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m60948b(@Nullable C14148r c14148r) {
        if (this.f56545sc.size() == 0) {
            return;
        }
        Iterator<InterfaceC13285m> it = this.f56545sc.iterator();
        while (it.hasNext()) {
            it.next().mo59986a(c14148r);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m60952c(@Nullable final C14148r c14148r) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13261c.this.m60948b(c14148r);
            }
        });
    }
}
