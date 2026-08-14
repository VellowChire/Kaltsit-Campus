package com.kwad.components.offline.p1056d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.offline.p1008a.p1013e.InterfaceC13782a;
import com.kwad.components.core.offline.p1016b.AbstractC13787a;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.core.request.C13945h;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.obiwan.IObiwanOfflineCompo;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.offline.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14233b extends AbstractC13787a<IObiwanOfflineCompo> {
    public /* synthetic */ C14233b(byte b) {
        this();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo63986a(Context context, boolean z, IOfflineCompo iOfflineCompo) {
        m65518a(context, (IObiwanOfflineCompo) iOfflineCompo);
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.d.b$a */
    public static final class a {
        private static final C14233b axR = new C14233b(0);
    }

    /* JADX INFO: renamed from: Ar */
    private static C14233b m65517Ar() {
        return a.axR;
    }

    private C14233b() {
    }

    @InvokeBy(invokerClass = C13810b.class, methodId = "initOC")
    /* JADX INFO: renamed from: aV */
    public static void m65521aV(Context context) {
        m65517Ar().init(context);
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final String getTag() {
        return "ObiwanInitModule";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final boolean isEnabled() {
        return ((Boolean) C14969e.m68212b(C14967c.aOT)).booleanValue();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: ty */
    public final String mo63994ty() {
        return "OBIWAN";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tz */
    public final String mo63995tz() {
        return IObiwanOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tA */
    public final String mo63988tA() {
        return "3.3.56";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tB */
    public final String mo63989tB() {
        return "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/obiwan/ks_so-obiwanNoSoRelease-3.3.56-445ef4f109-409.zip";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tC */
    public final String mo63990tC() {
        return "d4a07cc878d997efd944c0182236fa7c";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tD */
    public final String mo63991tD() {
        return "ks_obiwan_3356";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tE */
    public final String mo63992tE() {
        return IObiwanOfflineCompo.IMPL;
    }

    /* JADX INFO: renamed from: a */
    private void m65518a(Context context, final IObiwanOfflineCompo iObiwanOfflineCompo) {
        iObiwanOfflineCompo.init(context, new C14235d(), new InitCallBack() { // from class: com.kwad.components.offline.d.b.1
            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onSuccess(boolean z) {
                try {
                    final C14232a c14232a = new C14232a(iObiwanOfflineCompo);
                    C14513d.m67000a(InterfaceC13782a.class, c14232a);
                    C14994c.m68244a(new C14234c(c14232a.getLog()));
                    C14233b.this.m63993tx();
                    C13945h.m64628b(new C13945h.a() { // from class: com.kwad.components.offline.d.b.1.1
                        @Override // com.kwad.components.core.request.C13945h.a
                        /* JADX INFO: renamed from: vZ */
                        public final void mo64641vZ() {
                            updateConfigs();
                        }

                        @Override // com.kwad.components.core.request.C13945h.a
                        /* JADX INFO: renamed from: d */
                        public final void mo64640d(@NonNull SdkConfigData sdkConfigData) {
                            updateConfigs();
                        }

                        private void updateConfigs() {
                            C14994c.m68244a(C14969e.m68210a(C14967c.aOT) ? new C14234c(c14232a.getLog()) : null);
                            c14232a.updateConfigs();
                        }
                    });
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onError(int i) {
                C14233b.this.m63987bq(i);
            }
        });
    }
}
