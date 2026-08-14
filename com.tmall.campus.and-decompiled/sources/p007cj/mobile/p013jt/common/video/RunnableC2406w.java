package p007cj.mobile.p013jt.common.video;

import android.text.TextUtils;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.nativead.NativeVideoListener;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.w */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2406w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3469b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2385h0 f3470c;

    public RunnableC2406w(C2385h0 c2385h0, int i, String str) {
        this.f3470c = c2385h0;
        this.f3468a = i;
        this.f3469b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeVideoListener nativeVideoListener;
        InterfaceC2399p interfaceC2399p = this.f3470c.f3350e;
        if (interfaceC2399p != null) {
            C2390k c2390k = (C2390k) interfaceC2399p;
            C2168a.m1339b("JuTuiVideoPlayer", "onError: " + this.f3468a + ", " + this.f3469b);
            c2390k.f3426t.removeCallbacks(c2390k.f3427u);
            if (c2390k.f3416j) {
                c2390k.f3416j = false;
                C2343q0.m1543a(c2390k.f3429w, 11);
                if (!(TextUtils.isEmpty(c2390k.f3413g) || c2390k.f3428v) || (nativeVideoListener = c2390k.f3425s) == null) {
                    return;
                }
                nativeVideoListener.onVideoError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
            }
        }
    }
}
