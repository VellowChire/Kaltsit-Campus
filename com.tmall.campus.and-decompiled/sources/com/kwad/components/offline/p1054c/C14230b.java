package com.kwad.components.offline.p1054c;

import android.content.Context;
import android.os.Build;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a;
import com.kwad.components.core.offline.p1016b.AbstractC13787a;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompo;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.offline.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14230b extends AbstractC13787a<IAdWaynePlayerOfflineCompo> {
    public /* synthetic */ C14230b(byte b) {
        this();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo63986a(Context context, boolean z, IOfflineCompo iOfflineCompo) {
        m65512a(context, (IAdWaynePlayerOfflineCompo) iOfflineCompo);
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.c.b$a */
    public static final class a {
        private static final C14230b axy = new C14230b(0);
    }

    /* JADX INFO: renamed from: Ap */
    private static C14230b m65511Ap() {
        return a.axy;
    }

    private C14230b() {
    }

    @InvokeBy(invokerClass = C13810b.class, methodId = "initOC")
    /* JADX INFO: renamed from: aV */
    public static void m65515aV(Context context) {
        m65511Ap().init(context);
    }

    /* JADX INFO: renamed from: a */
    private void m65512a(Context context, final IAdWaynePlayerOfflineCompo iAdWaynePlayerOfflineCompo) {
        iAdWaynePlayerOfflineCompo.init(context, new C14231c(), new InitCallBack() { // from class: com.kwad.components.offline.c.b.1
            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onSuccess(boolean z) {
                try {
                    C14513d.m67000a(InterfaceC13779a.class, new C14228a(iAdWaynePlayerOfflineCompo));
                    C14230b.this.m63993tx();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onError(int i) {
                C14230b.this.m63987bq(i);
            }
        });
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final String getTag() {
        return "AdWaynePlayerInitModule";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final boolean isEnabled() {
        return Build.VERSION.SDK_INT >= C14969e.m68205a(C14967c.aQt) && ((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: ty */
    public final String mo63994ty() {
        return "WAYNEPLAYER";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tz */
    public final String mo63995tz() {
        return IAdWaynePlayerOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tA */
    public final String mo63988tA() {
        return "5.4.10.1";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tB */
    public final String mo63989tB() {
        return "https://p3-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/adWaynePlayer/ks_so-adWaynePlayerNoSoRelease-5.4.10.1-d7b01836ac-303.zip";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tC */
    public final String mo63990tC() {
        return "0d54546e8c718b53e84fe64e88f2b7e7";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tD */
    public final String mo63991tD() {
        return "ks_wayne_player_54101";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tE */
    public final String mo63992tE() {
        return IAdWaynePlayerOfflineCompo.IMPL;
    }
}
