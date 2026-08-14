package com.kwad.components.p890ad.nativead.p933a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d;
import com.kwad.components.p890ad.nativead.p936d.C13240a;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.mvp.AbstractC15470a;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13224b extends AbstractC15470a {

    @Nullable
    public C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: pD */
    @NonNull
    public DialogInterfaceOnDismissListenerC13239d.a f56230pD;

    /* JADX INFO: renamed from: pR */
    @NonNull
    public AdBasePvFrameLayout f56231pR;

    /* JADX INFO: renamed from: pX */
    @NonNull
    public C13240a f56232pX;

    /* JADX INFO: renamed from: pv */
    @NonNull
    public KsNativeAd.VideoPlayListener f56233pv;

    /* JADX INFO: renamed from: qc */
    public boolean f56234qc = false;

    /* JADX INFO: renamed from: qd */
    public boolean f56235qd = false;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.clear();
        }
        this.f56232pX.release();
    }
}
