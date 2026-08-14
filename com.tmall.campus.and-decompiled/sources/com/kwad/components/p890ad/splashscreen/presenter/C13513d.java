package com.kwad.components.p890ad.splashscreen.presenter;

import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13513d extends C13514e {

    /* JADX INFO: renamed from: cv */
    private List<Integer> f57952cv;
    private final InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.splashscreen.presenter.d.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            C13513d.this.m62458mC();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13513d.this.m62457c(j2);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            C13513d.this.m62459mD();
        }
    };

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57952cv = C15132a.m68892bv(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.mo60550b(this.mVideoPlayStateListener);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13493a c13493a = this.f57954HC.f57890GN;
        if (c13493a != null) {
            c13493a.mo60549a(this.mVideoPlayStateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mC */
    public void m62458mC() {
        C14552c.m67160ct(this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mD */
    public void m62459mD() {
        C14552c.m67161cu(this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m62457c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f57952cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f57952cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a(this.f57954HC.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }
}
