package com.kwad.components.p890ad.draw.presenter.p906c;

import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13082b extends C13069a {

    /* JADX INFO: renamed from: dW */
    @Nullable
    private C13221b f55200dW;

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f55201fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.draw.presenter.c.b.1
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            if (C13082b.this.f55094dQ.f55095dB != null) {
                C13082b.this.f55094dQ.f55095dB.onAdClicked();
            }
        }
    };

    /* JADX INFO: renamed from: fu */
    private FrameLayout f55202fu;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55202fu = (FrameLayout) findViewById(C14385R.id.ksad_play_end_web_card_container);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13221b c13221b = this.f55094dQ.f55101dW;
        this.f55200dW = c13221b;
        if (c13221b == null) {
            return;
        }
        c13221b.m60602a(this.f55201fl);
        C13221b c13221b2 = this.f55200dW;
        FrameLayout frameLayout = this.f55202fu;
        C13070b c13070b = this.f55094dQ;
        c13221b2.m60596a(frameLayout, c13070b.mRootContainer, c13070b.mAdTemplate, c13070b.mApkDownloadHelper);
        this.f55200dW.m60600a((C13221b.b) null);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13221b c13221b = this.f55200dW;
        if (c13221b != null) {
            c13221b.m60612oe();
        }
    }
}
