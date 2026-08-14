package com.kwad.components.p890ad.splashscreen.presenter.playcard;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13785b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.components.p890ad.splashscreen.presenter.C13527j;
import com.kwad.components.p890ad.splashscreen.presenter.p971a.C13508a;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.playcard.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13534a extends C13514e {

    /* JADX INFO: renamed from: Kj */
    private InterfaceC13785b f58152Kj;

    /* JADX INFO: renamed from: Kk */
    private long f58153Kk;

    /* JADX INFO: renamed from: Kl */
    private volatile boolean f58154Kl = false;

    /* JADX INFO: renamed from: mU */
    private AbstractC14174g f58157mU = new AbstractC14174g() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.1
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
        /* JADX INFO: renamed from: x */
        public final void mo60054x(String str) {
            C13534a.this.f57954HC.f57909bY = true;
            if ("tk_splash".equals(str)) {
                C13534a.this.m62665bb();
            }
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g
        /* JADX INFO: renamed from: a */
        public final void mo60053a(String str, long j, long j2, long j3) {
            try {
                if (C13534a.this.f57954HC.mStartRenderTime > 0 && !TextUtils.isEmpty(str) && str.equals(C15133b.m69110em(C13534a.this.f57954HC.mAdTemplate))) {
                    C14478d.m66875b(C15136e.m69162eI(C13534a.this.f57954HC.mAdTemplate), 2, SystemClock.elapsedRealtime() - C13534a.this.f57954HC.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
            if (TextUtils.isEmpty(str) || !str.equals(C15133b.m69110em(C13534a.this.f57954HC.mAdTemplate))) {
                return;
            }
            C13505b.m62406mv();
            C13505b.m62377a(C13534a.this.f57954HC.mAdTemplate, C13534a.this.f57954HC.f57891GO, C13534a.this.f57954HC.f57900GX, C13534a.this.f57954HC.f57902GZ, C13534a.this.f57954HC.f57901GY, C13534a.this.f57954HC.f57903Ha, j, j2, j3, SystemClock.elapsedRealtime() - C13534a.this.f58153Kk);
            C13534a.this.f57954HC.f57904Hb = j;
            C13534a.this.f57954HC.f57905Hc = j2;
            C13534a.this.f57954HC.f57906Hd = j3;
            C15599by.m71278b(C13534a.this.f58155Km);
        }
    };

    /* JADX INFO: renamed from: Km */
    private final Runnable f58155Km = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.2
        @Override // java.lang.Runnable
        public final void run() {
            if (C13534a.this.f58154Kl) {
                C13534a.this.f57954HC.f57909bY = true;
                C13534a.this.m62665bb();
                C13505b.m62406mv();
                C13505b.m62396c(C13534a.this.f57954HC.mAdTemplate, C13534a.this.f57954HC.f57891GO);
                return;
            }
            C13534a.this.m62679nF();
        }
    };

    /* JADX INFO: renamed from: Kn */
    private InterfaceC13783a f58156Kn = new InterfaceC13783a() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.3
        @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a
        /* JADX INFO: renamed from: a */
        public final void mo62692a(int i, int i2, long j, long j2) {
            C13534a.this.f57954HC.f57900GX = i;
            C13534a.this.f57954HC.f57901GY = i2;
            C13534a.this.f57954HC.f57902GZ = j;
            C13534a.this.f57954HC.f57903Ha = j2;
            C13505b.m62406mv();
            C13505b.m62403g(C13534a.this.f57954HC.mAdTemplate, SystemClock.elapsedRealtime() - C13534a.this.f58153Kk);
            C13534a.this.m62679nF();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f58153Kk = SystemClock.elapsedRealtime();
        C13505b.m62406mv();
        C13501h c13501h = this.f57954HC;
        C13505b.m62376a(c13501h.mAdTemplate, c13501h.f57891GO);
        C13501h c13501h2 = this.f57954HC;
        c13501h2.f57899GW = this.f58153Kk;
        C15599by.runOnUiThreadDelay(this.f58155Km, C15133b.m69041dX(c13501h2.mAdTemplate));
        C14166c.m65255zG().m65256a(this.f58157mU);
        m62678nE();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        InterfaceC13785b interfaceC13785b = this.f58152Kj;
        if (interfaceC13785b != null) {
            interfaceC13785b.mo63976b(this.f58156Kn);
        }
        C15599by.m71278b(this.f58155Km);
        C14166c.m65255zG().m65257b(this.f58157mU);
    }

    /* JADX INFO: renamed from: nE */
    private void m62678nE() {
        InterfaceC13785b interfaceC13785b = (InterfaceC13785b) C14513d.m67002f(InterfaceC13785b.class);
        this.f58152Kj = interfaceC13785b;
        if (interfaceC13785b != null) {
            interfaceC13785b.mo63975a(this.f58156Kn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nF */
    public void m62679nF() {
        if (this.f58154Kl) {
            return;
        }
        this.f58154Kl = true;
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13534a.this.m70402a(new C13508a(), true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bb */
    public void m62665bb() {
        C13501h c13501h = this.f57954HC;
        if (c13501h.f57898GV) {
            return;
        }
        c13501h.f57898GV = true;
        c13501h.f57897GU = true;
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13534a.this.m70402a(new C13527j(), true);
            }
        });
    }
}
