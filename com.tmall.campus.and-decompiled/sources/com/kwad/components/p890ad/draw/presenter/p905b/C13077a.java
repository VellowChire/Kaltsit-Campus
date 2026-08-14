package com.kwad.components.p890ad.draw.presenter.p905b;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13077a {

    /* JADX INFO: renamed from: eY */
    private a f55152eY;

    /* JADX INFO: renamed from: eZ */
    @Nullable
    private b f55153eZ;

    /* JADX INFO: renamed from: fa */
    private boolean f55154fa = false;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b.a$a */
    public interface a {
        /* JADX INFO: renamed from: bb */
        void mo59329bb();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b.a$b */
    public interface b {
        /* JADX INFO: renamed from: bc */
        boolean mo59330bc();
    }

    public C13077a(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: renamed from: ba */
    public final void m59328ba() {
        a aVar;
        if (this.f55154fa) {
            return;
        }
        this.f55154fa = true;
        if (C15136e.m69168eO(this.mAdTemplate).status == 1 || C15136e.m69168eO(this.mAdTemplate).status == 2 || C15136e.m69168eO(this.mAdTemplate).status == 3) {
            return;
        }
        b bVar = this.f55153eZ;
        if ((bVar == null || !bVar.mo59330bc()) && (aVar = this.f55152eY) != null) {
            aVar.mo59329bb();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m59326a(a aVar) {
        this.f55152eY = aVar;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m59327a(b bVar) {
        this.f55153eZ = bVar;
    }
}
