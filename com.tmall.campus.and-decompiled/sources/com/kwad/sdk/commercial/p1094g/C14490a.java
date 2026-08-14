package com.kwad.sdk.commercial.p1094g;

import android.content.Context;
import com.anythink.core.common.p115b.C4541e;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.components.C14516g;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a;
import com.kwad.sdk.p1154i.C15359g;
import com.kwad.sdk.p1154i.C15360h;
import com.kwad.sdk.p1154i.InterfaceC15358f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15621i;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14490a implements InterfaceC14992a {
    private final AtomicBoolean mHasInit;

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    public final void printStackTraceOnly(Throwable th) {
    }

    public /* synthetic */ C14490a(byte b) {
        this();
    }

    private C14490a() {
        this.mHasInit = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.commercial.g.a$a */
    public static final class a {
        private static final C14490a aKz = new C14490a(0);
    }

    /* JADX INFO: renamed from: Iv */
    public static C14490a m66943Iv() {
        return a.aKz;
    }

    @InvokeBy(invokerClass = C14994c.class, methodId = "registerLogger")
    public static void register() {
        C14994c.m68244a(m66943Iv());
    }

    /* JADX INFO: renamed from: dC */
    public final void m66944dC(String str) {
        try {
            if (this.mHasInit.get()) {
                return;
            }
            Context contextM70651Ud = ServiceProvider.m70651Ud();
            final InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
            C15360h.m70001RQ().m70023a(str, C15359g.m69985RL().m69991gP(ServiceProvider.getSDKConfig().appId).m69992gQ(ServiceProvider.getSdkVersion()).m69993gR(C15580bf.getOaid()).m69996gU(C15580bf.m71103dO(contextM70651Ud)).m69994gS(C15580bf.getDeviceId()).m69995gT(C15580bf.m71104dP(contextM70651Ud)).m69999n(interfaceC15528f.mo70111FC()).m69990cd(C14516g.encryptDisable()).m69997gV(interfaceC15528f.mo70110FB()).m69998i(interfaceC15528f.mo70113FE()).m70000o(interfaceC15528f.mo70112FD()), new InterfaceC15358f() { // from class: com.kwad.sdk.commercial.g.a.1
                @Override // com.kwad.sdk.p1154i.InterfaceC15358f
                /* JADX INFO: renamed from: ax */
                public final String mo66946ax(String str2) {
                    return interfaceC15528f.mo70121ax(str2);
                }

                @Override // com.kwad.sdk.p1154i.InterfaceC15358f
                /* JADX INFO: renamed from: a */
                public final void mo66945a(String str2, Map<String, String> map, String str3) {
                    interfaceC15528f.mo70120a(str2, map, str3);
                }
            });
            C14962b.m68046LW();
            C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.commercial.g.a.2
                @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                public final void onBackToForeground() {
                    super.onBackToForeground();
                    C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.commercial.g.a.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C15360h.m70001RQ().m70017RR();
                        }
                    }, 3L, TimeUnit.SECONDS);
                }

                @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                public final void onBackToBackground() {
                    super.onBackToBackground();
                }
            });
            this.mHasInit.set(true);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65526v(String str, String str2) {
        C15360h.m70001RQ().m70024g("v", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65527v(String str, String str2, boolean z) {
        C15360h.m70001RQ().m70024g("v", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: d */
    public final void mo65523d(String str, String str2) {
        C15360h.m70001RQ().m70024g("d", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: i */
    public final void mo65525i(String str, String str2) {
        C15360h.m70001RQ().m70024g("i", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65528w(String str, String str2) {
        C15360h.m70001RQ().m70024g("w", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65529w(String str, String str2, boolean z) {
        C15360h.m70001RQ().m70024g("w", str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: e */
    public final void mo65524e(String str, String str2) {
        C15360h.m70001RQ().m70024g(C4541e.f11120a, str, str2);
    }
}
