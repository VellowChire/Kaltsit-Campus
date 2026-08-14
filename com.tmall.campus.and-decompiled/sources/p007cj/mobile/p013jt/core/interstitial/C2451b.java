package p007cj.mobile.p013jt.core.interstitial;

import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.utils.C2634b;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2451b {

    /* JADX INFO: renamed from: a */
    public final C2412a f3618a;

    /* JADX INFO: renamed from: b */
    public final C2634b f3619b;

    /* JADX INFO: renamed from: c */
    public final C2413b f3620c;

    /* JADX INFO: renamed from: d */
    public JuTuiInterstitialListener f3621d;

    /* JADX INFO: renamed from: e */
    public boolean f3622e;

    /* JADX INFO: renamed from: f */
    public boolean f3623f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f3624g;

    public C2451b(C2411b c2411b) {
        C2413b c2413b = new C2413b();
        this.f3620c = c2413b;
        C2412a c2412a = new C2412a();
        this.f3618a = c2412a;
        this.f3619b = new C2634b(c2411b, c2413b, c2412a);
    }
}
