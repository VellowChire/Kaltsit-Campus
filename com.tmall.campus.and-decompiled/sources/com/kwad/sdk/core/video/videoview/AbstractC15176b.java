package com.kwad.sdk.core.video.videoview;

import android.content.Context;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.videoview.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15176b extends RelativeLayout {

    @NonNull
    protected final InterfaceC15177c aZI;
    private Runnable amB;

    public abstract void onPlayStateChanged(int i);

    /* JADX INFO: renamed from: q */
    public void mo64801q(int i, int i2) {
    }

    public abstract void reset();

    /* JADX INFO: renamed from: xk */
    public abstract void mo64808xk();

    public AbstractC15176b(Context context, @NonNull InterfaceC15177c interfaceC15177c) {
        super(context);
        this.aZI = interfaceC15177c;
    }

    /* JADX INFO: renamed from: xq */
    public final void m69326xq() {
        m69327xr();
        if (this.amB == null) {
            this.amB = new Runnable() { // from class: com.kwad.sdk.core.video.videoview.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC15176b.this.mo64808xk();
                    if (AbstractC15176b.this.amB != null) {
                        AbstractC15176b abstractC15176b = AbstractC15176b.this;
                        abstractC15176b.postDelayed(abstractC15176b.amB, 1000L);
                    }
                }
            };
        }
        post(this.amB);
    }

    /* JADX INFO: renamed from: xr */
    public final void m69327xr() {
        Runnable runnable = this.amB;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.amB = null;
        }
    }
}
