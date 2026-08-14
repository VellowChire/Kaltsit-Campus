package p007cj.mobile.p013jt.core.reward;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2441q;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.C2470h0;
import p007cj.mobile.p013jt.core.utils.C2634b;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2530c extends AbstractC2441q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2531d f3873a;

    public C2530c(C2531d c2531d) {
        this.f3873a = c2531d;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1638a(C2470h0 c2470h0) {
        C2168a.m1335a("Ad loaded successfully");
        C2531d c2531d = this.f3873a;
        c2531d.f3876c.m1625a();
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onAdLoaded(c2470h0);
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
        C2634b c2634b = c2531d.f3875b;
        if (c2634b != null) {
            c2634b.f4185a = true;
            c2531d.f3875b.m1807b();
        }
        c2531d.f3878e = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdClicked() {
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = this.f3873a.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onAdClicked();
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdDismissed() {
        C2531d c2531d = this.f3873a;
        c2531d.f3876c.m1627c();
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onAdDismissed();
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
        if (c2531d.f3881h) {
            return;
        }
        c2531d.f3881h = true;
        C2168a.m1335a("Destroying controller");
        c2531d.f3874a.m1624a();
        c2531d.f3876c.f3529a.clear();
        c2531d.f3875b.m1805a();
        c2531d.f3877d = null;
        c2531d.f3879f = false;
        c2531d.f3878e = false;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdPresent() {
        C2531d c2531d = this.f3873a;
        c2531d.f3876c.m1627c();
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onAdPresent();
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
        c2531d.f3879f = true;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onShowError(AdError adError) {
        C2168a.m1335a("Show error: " + adError.getMessage());
        C2531d c2531d = this.f3873a;
        c2531d.f3876c.m1627c();
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onShowError(adError);
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2441q
    public final void onVideoAdComplete() {
        C2168a.m1335a("Video ad complete");
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = this.f3873a.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onVideoAdComplete();
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2441q
    public final void onVideoRewarded() {
        C2168a.m1335a("Video rewarded");
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = this.f3873a.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onVideoRewarded();
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1637a(AdError adError) {
        C2168a.m1335a("Ad load failed: " + adError.getMessage() + ", code=" + adError.getCode());
        C2531d c2531d = this.f3873a;
        c2531d.f3876c.m1625a();
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
        if (juTuiRewardVideoAdListener != null) {
            try {
                juTuiRewardVideoAdListener.onNoAd(adError);
            } catch (Exception unused) {
                C2168a.m1338b("Error notifying listener");
            }
        }
        C2634b c2634b = c2531d.f3875b;
        if (c2634b != null) {
            c2634b.f4185a = true;
            c2531d.f3875b.m1807b();
        }
    }
}
