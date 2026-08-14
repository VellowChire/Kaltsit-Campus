package com.kwad.components.p890ad.nativead.p933a;

import android.view.View;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13223a extends Presenter {
    public InterfaceC14011l mVideoPlayStateListener;

    /* JADX INFO: renamed from: pW */
    public C13224b f56229pW;

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        this.f56229pW = (C13224b) m70400SB();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        this.f56229pW.f56232pX.mo60549a(this.mVideoPlayStateListener);
    }

    /* JADX INFO: renamed from: a */
    public static void m60617a(View view, String str) {
        if (view == null) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException(" findViewById failed " + str));
        }
    }
}
