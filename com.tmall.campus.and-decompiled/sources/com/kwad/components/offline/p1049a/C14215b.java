package com.kwad.components.offline.p1049a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a;
import com.kwad.components.core.offline.p1016b.AbstractC13787a;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15600bz;

/* JADX INFO: renamed from: com.kwad.components.offline.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14215b extends AbstractC13787a<IAdInnerEcOfflineCompo> {

    /* JADX INFO: renamed from: jk */
    private static Handler f59536jk;

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo63986a(Context context, boolean z, IOfflineCompo iOfflineCompo) {
        m65492a(context, (IAdInnerEcOfflineCompo) iOfflineCompo);
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.a.b$a */
    public static final class a {
        private static final C14215b awM = new C14215b();
    }

    /* JADX INFO: renamed from: Aj */
    private static C14215b m65489Aj() {
        return a.awM;
    }

    @InvokeBy(invokerClass = C13810b.class, methodId = "initOC")
    /* JADX INFO: renamed from: aV */
    public static void m65497aV(Context context) {
        m65489Aj().init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m65493a(InterfaceC13778a interfaceC13778a) {
        C14994c.m68247d("AdInnerEcInitModule", ": setHostProvider 执行：");
        if (ServiceProvider.m70651Ud() != null) {
            interfaceC13778a.mo63970ts();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65492a(Context context, final IAdInnerEcOfflineCompo iAdInnerEcOfflineCompo) {
        iAdInnerEcOfflineCompo.init(context, new C14216c(), new InitCallBack() { // from class: com.kwad.components.offline.a.b.1
            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onSuccess(boolean z) {
                try {
                    C14994c.m68247d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件初始化成功");
                    final C14213a c14213a = new C14213a(iAdInnerEcOfflineCompo);
                    C14513d.m67000a(InterfaceC13778a.class, c14213a);
                    C14215b.this.m63993tx();
                    if (C14215b.f59536jk == null) {
                        Handler unused = C14215b.f59536jk = new Handler(Looper.getMainLooper());
                    }
                    C14215b.f59536jk.postDelayed(new Runnable() { // from class: com.kwad.components.offline.a.b.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C14215b c14215b = C14215b.this;
                            C14215b.m65493a(c14213a);
                        }
                    }, C3774b.f5560a);
                    C14994c.m68247d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件 注册 完成：");
                } catch (Throwable th) {
                    C14994c.m68247d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件 异常：" + th.getMessage());
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onError(int i) {
                C14215b.this.m63987bq(i);
            }
        });
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final String getTag() {
        return "AdInnerEcInitModule";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final boolean isEnabled() {
        return ((Boolean) C14969e.m68212b(C14967c.aQv)).booleanValue() && C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), (String) C14969e.m68212b(C14967c.aQA));
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: ty */
    public final String mo63994ty() {
        return "INNEREC";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tz */
    public final String mo63995tz() {
        return IAdInnerEcOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tA */
    public final String mo63988tA() {
        return "5.3.11";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tB */
    public final String mo63989tB() {
        return "https://p4-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/adInnerEc/ks_so-adInnerEcNoSoRelease-5.3.11-49e860ead1-316.zip";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tC */
    public final String mo63990tC() {
        return "c83175d4d1c849edf401288424862e74";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tD */
    public final String mo63991tD() {
        return "ks_adinnerec_410302";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tE */
    public final String mo63992tE() {
        return IAdInnerEcOfflineCompo.IMPL;
    }
}
