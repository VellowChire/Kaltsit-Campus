package com.kwad.components.p890ad.p931k;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.ad.k.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13219b extends AbstractC13218a<InterfaceC14011l> {

    /* JADX INFO: renamed from: Nx */
    public C14001b f56183Nx;

    /* JADX INFO: renamed from: Ny */
    private boolean f56184Ny;

    /* JADX INFO: renamed from: Nz */
    private InterfaceC14011l f56185Nz;
    protected DetailVideoView mDetailVideoView;

    public C13219b(@NonNull AdTemplate adTemplate, DetailVideoView detailVideoView) {
        super(adTemplate);
        this.f56184Ny = false;
        this.f56185Nz = new C14012m() { // from class: com.kwad.components.ad.k.b.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C13219b.this.mAdTemplate.setmCurPlayTime(-1L);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                C13219b.this.mAdTemplate.setmCurPlayTime(j2);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                try {
                    super.onMediaPlayError(i, i2);
                    if (!C13219b.this.f56184Ny) {
                        C13219b.this.m60556op();
                    } else if (C14969e.m68192Kr()) {
                        C13219b.this.m60556op();
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.mDetailVideoView = detailVideoView;
        this.f56183Nx = new C14001b(this.mDetailVideoView, adTemplate);
        m60554on();
    }

    /* JADX INFO: renamed from: on */
    private void m60554on() {
        this.f56183Nx.m64865c(this.f56185Nz);
    }

    /* JADX INFO: renamed from: oo */
    private void m60555oo() {
        InterfaceC14011l interfaceC14011l;
        C14001b c14001b = this.f56183Nx;
        if (c14001b == null || (interfaceC14011l = this.f56185Nz) == null) {
            return;
        }
        c14001b.m64866d(interfaceC14011l);
        this.f56185Nz = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: op */
    public void m60556op() {
        C13823a.m64115vL().m64139j(this.mAdTemplate, 21008);
        this.f56184Ny = true;
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public long getPlayDuration() {
        C14001b c14001b = this.f56183Nx;
        if (c14001b != null) {
            return c14001b.getPlayDuration();
        }
        return 0L;
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public void resume() {
        this.f56183Nx.resume();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public void pause() {
        this.f56183Nx.pause();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    @MainThread
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo60550b(InterfaceC14011l interfaceC14011l) {
        C14001b c14001b;
        if (interfaceC14011l == null || (c14001b = this.f56183Nx) == null) {
            return;
        }
        c14001b.m64865c(interfaceC14011l);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    @MainThread
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void mo60549a(InterfaceC14011l interfaceC14011l) {
        if (interfaceC14011l == null) {
            return;
        }
        this.f56183Nx.m64866d(interfaceC14011l);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    @WorkerThread
    public void release() {
        super.release();
        this.f56184Ny = false;
        m60555oo();
        C14001b c14001b = this.f56183Nx;
        if (c14001b != null) {
            c14001b.clear();
            this.f56183Nx.release();
        }
    }
}
