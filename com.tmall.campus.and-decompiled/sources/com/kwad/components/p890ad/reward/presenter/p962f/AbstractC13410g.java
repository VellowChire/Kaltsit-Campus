package com.kwad.components.p890ad.reward.presenter.p962f;

import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13410g extends AbstractDialogInterfaceOnDismissListenerC13407d {

    /* JADX INFO: renamed from: Ba */
    public KSFrameLayout f57308Ba;

    /* JADX INFO: renamed from: a */
    public void mo61675a(FrameLayout frameLayout) {
    }

    @IdRes
    /* JADX INFO: renamed from: jj */
    public abstract int mo61536jj();

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public FrameLayout getTKContainer() {
        KSFrameLayout kSFrameLayout = this.f57308Ba;
        if (kSFrameLayout != null) {
            return kSFrameLayout;
        }
        KSFrameLayout kSFrameLayout2 = (KSFrameLayout) findViewById(mo61536jj());
        this.f57308Ba = kSFrameLayout2;
        if (kSFrameLayout2 == null) {
            KSFrameLayout kSFrameLayout3 = new KSFrameLayout(getContext());
            this.f57308Ba = kSFrameLayout3;
            kSFrameLayout3.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            mo61675a(this.f57308Ba);
            ((FrameLayout) getRootView()).addView(this.f57308Ba, layoutParams);
        }
        return this.f57308Ba;
    }
}
