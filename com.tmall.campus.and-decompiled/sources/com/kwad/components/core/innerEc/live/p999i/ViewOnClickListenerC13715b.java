package com.kwad.components.core.innerEc.live.p999i;

import android.view.View;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.i.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13715b implements View.OnClickListener {

    /* JADX INFO: renamed from: XJ */
    private final View.OnClickListener f59161XJ;

    /* JADX INFO: renamed from: wA */
    private long f59162wA = 0;

    public ViewOnClickListenerC13715b(View.OnClickListener onClickListener) {
        this.f59161XJ = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (System.currentTimeMillis() - this.f59162wA >= 500) {
                this.f59161XJ.onClick(view);
                this.f59162wA = System.currentTimeMillis();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
