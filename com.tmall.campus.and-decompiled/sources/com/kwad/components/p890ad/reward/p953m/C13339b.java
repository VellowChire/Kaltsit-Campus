package com.kwad.components.p890ad.reward.p953m;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p984h.C13627c;
import com.kwad.components.core.video.InterfaceC14008i;
import com.kwad.components.p890ad.p931k.AbstractC13218a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.m.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13339b extends AbstractC13218a<InterfaceC14008i> implements C13290g.a {

    /* JADX INFO: renamed from: CB */
    private C13627c f56811CB;

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hp */
    public final void mo61108hp() {
    }

    public C13339b(@NonNull AdTemplate adTemplate) {
        super(adTemplate);
        long jM68778O = C15132a.m68778O(C15136e.m69168eO(adTemplate));
        C13627c c13627c = new C13627c();
        this.f56811CB = c13627c;
        c13627c.m63407H(jM68778O);
    }

    /* JADX INFO: renamed from: T */
    public final FrameLayout m61264T(Context context) {
        FrameLayout imagePlayerView = this.f56811CB.getImagePlayerView(context);
        this.f56811CB.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
        return imagePlayerView;
    }

    /* JADX INFO: renamed from: lo */
    public final void m61265lo() {
        this.f56811CB.setURLs(C15132a.m68877bg(C15136e.m69168eO(this.mAdTemplate)));
        this.f56811CB.play();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void skipToEnd() {
        this.f56811CB.skipToEnd();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final long getPlayDuration() {
        return this.f56811CB.getPlayDuration();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        this.f56811CB.resume();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void pause() {
        this.f56811CB.pause();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    /* JADX INFO: renamed from: b */
    public final void mo60550b(InterfaceC14008i interfaceC14008i) {
        this.f56811CB.m63408c(interfaceC14008i);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    /* JADX INFO: renamed from: a */
    public final void mo60549a(InterfaceC14008i interfaceC14008i) {
        this.f56811CB.m63409d(interfaceC14008i);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void release() {
        super.release();
        this.f56811CB.destroy();
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hq */
    public final void mo61109hq() {
        resume();
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hr */
    public final void mo61110hr() {
        pause();
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hs */
    public final void mo61111hs() {
        this.f56811CB.destroy();
    }
}
