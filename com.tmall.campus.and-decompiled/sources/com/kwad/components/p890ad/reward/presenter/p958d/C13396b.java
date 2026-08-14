package com.kwad.components.p890ad.reward.presenter.p958d;

import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13389c;
import com.kwad.components.p890ad.reward.presenter.C13447s;
import com.kwad.components.p890ad.reward.presenter.p958d.p959a.C13393a;
import com.kwad.components.p890ad.reward.presenter.p958d.p959a.C13394b;
import com.kwad.components.p890ad.reward.presenter.p958d.p959a.C13395c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13396b extends C13385b {
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    public C13396b(AdTemplate adTemplate, boolean z) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        if (z) {
            m61650jQ();
        } else {
            m61651jR();
        }
    }

    /* JADX INFO: renamed from: jQ */
    private void m61650jQ() {
        if (C13290g.m61032g(this.mAdInfo)) {
            m70401a(new C13447s());
        }
        m70401a(new C13394b());
        if (C15133b.m69057dk(this.mAdTemplate)) {
            m70401a(new C13395c());
        }
        m70401a(new a(this.mAdInfo));
        if (C13256b.m60913l(this.mAdInfo) || !C15132a.m68841ay(this.mAdInfo)) {
            return;
        }
        m70401a(new C13393a());
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.b$a */
    public static class a extends C13389c {
        @Override // com.kwad.components.p890ad.reward.presenter.C13389c
        /* JADX INFO: renamed from: iP */
        public final int mo61579iP() {
            return 8;
        }

        public a(AdInfo adInfo) {
            super(adInfo);
        }

        @Override // com.kwad.components.p890ad.reward.presenter.C13389c
        /* JADX INFO: renamed from: iO */
        public final int mo61578iO() {
            return C14385R.id.ksad_blur_end_cover;
        }
    }

    /* JADX INFO: renamed from: jR */
    private void m61651jR() {
        m70401a(new C13394b());
        if (C15133b.m69057dk(this.mAdTemplate)) {
            m70401a(new C13395c());
        }
    }
}
