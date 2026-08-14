package com.kwad.components.offline.p1052b;

import android.content.Context;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.offline.p1016b.AbstractC13787a;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.adLive.IAdLiveOfflineCompo;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.offline.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14226b extends AbstractC13787a<IAdLiveOfflineCompo> {
    public /* synthetic */ C14226b(byte b) {
        this();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo63986a(Context context, boolean z, IOfflineCompo iOfflineCompo) {
        m65503a(context, (IAdLiveOfflineCompo) iOfflineCompo);
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.b.b$a */
    public static final class a {
        private static final C14226b axq = new C14226b(0);
    }

    /* JADX INFO: renamed from: An */
    private static C14226b m65502An() {
        return a.axq;
    }

    private C14226b() {
    }

    @InvokeBy(invokerClass = C13810b.class, methodId = "initOC")
    /* JADX INFO: renamed from: aV */
    public static void m65506aV(Context context) {
        m65502An().init(context);
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final String getTag() {
        return "AdLiveInitModule";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final boolean isEnabled() {
        return ((Boolean) C14969e.m68212b(C14967c.aOq)).booleanValue();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: ty */
    public final String mo63994ty() {
        return "LIVE";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tz */
    public final String mo63995tz() {
        return IAdLiveOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tA */
    public final String mo63988tA() {
        return "4.8.13";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tB */
    public final String mo63989tB() {
        return "https://p5-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/adLive/ks_so-adLiveNoSoRelease-4.8.13-9cf471c757-289.zip";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tC */
    public final String mo63990tC() {
        return "0fbf552d09e097f1684d4cea957d070e";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tD */
    public final String mo63991tD() {
        return "ks_live_4810";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tE */
    public final String mo63992tE() {
        return IAdLiveOfflineCompo.IMPL;
    }

    /* JADX INFO: renamed from: a */
    private void m65503a(Context context, final IAdLiveOfflineCompo iAdLiveOfflineCompo) {
        iAdLiveOfflineCompo.init(context, new C14227c(), new InitCallBack() { // from class: com.kwad.components.offline.b.b.1
            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onSuccess(boolean z) {
                try {
                    C14513d.m67000a(InterfaceC13780a.class, new C14224a(iAdLiveOfflineCompo));
                    C14226b.this.m63993tx();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onError(int i) {
                C14226b.this.m63987bq(i);
            }
        });
    }
}
