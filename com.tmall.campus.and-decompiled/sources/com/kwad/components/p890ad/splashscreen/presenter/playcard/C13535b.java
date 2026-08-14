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
import com.kwad.components.p890ad.splashscreen.presenter.C13541t;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.playcard.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13535b extends C13514e {

    /* JADX INFO: renamed from: Kj */
    private InterfaceC13785b f58163Kj;

    /* JADX INFO: renamed from: Kk */
    private long f58164Kk;

    /* JADX INFO: renamed from: Kl */
    private volatile boolean f58165Kl = false;

    /* JADX INFO: renamed from: mU */
    private AbstractC14174g f58168mU = new AbstractC14174g() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.1
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
        /* JADX INFO: renamed from: x */
        public final void mo60054x(String str) {
            C13535b.this.f57954HC.f57909bY = true;
            if ("tk_splash".equals(str)) {
                C13535b.this.m62709nG();
            }
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g
        /* JADX INFO: renamed from: a */
        public final void mo60053a(String str, long j, long j2, long j3) {
            if (TextUtils.isEmpty(str) || !str.equals(C15133b.m69110em(C13535b.this.f57954HC.mAdTemplate))) {
                return;
            }
            C13505b.m62406mv();
            C13505b.m62377a(C13535b.this.f57954HC.mAdTemplate, C13535b.this.f57954HC.f57891GO, C13535b.this.f57954HC.f57900GX, C13535b.this.f57954HC.f57902GZ, C13535b.this.f57954HC.f57901GY, C13535b.this.f57954HC.f57903Ha, j, j2, j3, SystemClock.elapsedRealtime() - C13535b.this.f58164Kk);
            C13535b.this.f57954HC.f57904Hb = j;
            C13535b.this.f57954HC.f57905Hc = j2;
            C13535b.this.f57954HC.f57906Hd = j3;
            C15599by.m71278b(C13535b.this.f58166Km);
        }
    };

    /* JADX INFO: renamed from: Km */
    private final Runnable f58166Km = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (C13535b.this.f58165Kl) {
                C13535b.this.f57954HC.f57909bY = true;
                C13535b.this.m62709nG();
                C13505b.m62406mv();
                C13505b.m62396c(C13535b.this.f57954HC.mAdTemplate, C13535b.this.f57954HC.f57891GO);
                return;
            }
            C13535b.this.m62708nF();
        }
    };

    /* JADX INFO: renamed from: Kn */
    private InterfaceC13783a f58167Kn = new InterfaceC13783a() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.3
        @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a
        /* JADX INFO: renamed from: a */
        public final void mo62692a(int i, int i2, long j, long j2) {
            C13535b.this.f57954HC.f57900GX = i;
            C13535b.this.f57954HC.f57901GY = i2;
            C13535b.this.f57954HC.f57902GZ = j;
            C13535b.this.f57954HC.f57903Ha = j2;
            C13505b.m62406mv();
            C13505b.m62403g(C13535b.this.f57954HC.mAdTemplate, SystemClock.elapsedRealtime() - C13535b.this.f58164Kk);
            C13535b.this.m62708nF();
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
        this.f58164Kk = SystemClock.elapsedRealtime();
        if (m62710nH()) {
            C13505b.m62406mv();
            C13501h c13501h = this.f57954HC;
            C13505b.m62376a(c13501h.mAdTemplate, c13501h.f57891GO);
            C13501h c13501h2 = this.f57954HC;
            c13501h2.f57899GW = this.f58164Kk;
            C15599by.runOnUiThreadDelay(this.f58166Km, C15133b.m69033dT(C15136e.m69168eO(c13501h2.mAdTemplate)));
            C14166c.m65255zG().m65256a(this.f58168mU);
        }
        if (C14969e.m68118JM()) {
            m62707nE();
        } else {
            m62709nG();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        InterfaceC13785b interfaceC13785b = this.f58163Kj;
        if (interfaceC13785b != null) {
            interfaceC13785b.mo63976b(this.f58167Kn);
        }
        if (m62710nH()) {
            C15599by.m71278b(this.f58166Km);
            C14166c.m65255zG().m65257b(this.f58168mU);
        }
    }

    /* JADX INFO: renamed from: nE */
    private void m62707nE() {
        InterfaceC13785b interfaceC13785b = (InterfaceC13785b) C14513d.m67002f(InterfaceC13785b.class);
        this.f58163Kj = interfaceC13785b;
        if (interfaceC13785b != null) {
            interfaceC13785b.mo63975a(this.f58167Kn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nF */
    public void m62708nF() {
        if (this.f58165Kl) {
            return;
        }
        this.f58165Kl = true;
        if (m62710nH()) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.4
                @Override // java.lang.Runnable
                public final void run() {
                    C13535b.this.m70402a(new C13537d(), true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nG */
    public void m62709nG() {
        if (C15133b.m69107ek(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            C13501h c13501h = this.f57954HC;
            if (c13501h.f57897GU) {
                return;
            }
            c13501h.f57897GU = true;
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    C13535b.this.m70402a(new C13541t(), true);
                }
            });
        }
    }

    /* JADX INFO: renamed from: nH */
    private boolean m62710nH() {
        if (C14969e.m68118JM()) {
            return C15133b.m69024dO(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        }
        return false;
    }
}
