package com.kwad.components.p890ad.nativead.p934b;

import android.view.View;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13228c extends C13223a {

    /* JADX INFO: renamed from: cv */
    private List<Integer> f56259cv;

    /* JADX INFO: renamed from: eV */
    private volatile boolean f56260eV = false;

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f56259cv = C15132a.m68892bv(C15136e.m69168eO(this.f56229pW.mAdTemplate));
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.c.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                C13228c.this.f56260eV = false;
                if (!C13228c.this.f56229pW.mAdTemplate.mPvReported) {
                    C13228c.this.f56229pW.f56230pD.mo60775fy();
                }
                C14554b c14554b = new C14554b();
                View view = (View) C13228c.this.f56229pW.f56231pR.getParent();
                if (view != null) {
                    c14554b.m67247z(view.getHeight(), view.getWidth());
                }
                C13959b.m64682wF().m64683a(C13228c.this.f56229pW.mAdTemplate, null, c14554b);
                C14552c.m67160ct(C13228c.this.f56229pW.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                if (C13228c.this.f56260eV) {
                    return;
                }
                C13228c.this.f56260eV = true;
                C13823a.m64115vL().m64118a(C13228c.this.f56229pW.mAdTemplate, System.currentTimeMillis(), 1);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                C13228c.this.m60647c(j2);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C14552c.m67161cu(C13228c.this.f56229pW.mAdTemplate);
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60647c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f56259cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.f56259cv) {
            if (iCeil >= num.intValue()) {
                C14552c.m67124a(this.f56229pW.mAdTemplate, iCeil, (JSONObject) null);
                this.f56259cv.remove(num);
                return;
            }
        }
    }
}
