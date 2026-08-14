package p007cj.mobile.p013jt.core.nativead;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2349t0;
import p007cj.mobile.p013jt.common.utils.HandlerC2347s0;
import p007cj.mobile.p013jt.common.utils.InterfaceC2360z;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.controller.C2416e;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2502u;
import p007cj.mobile.p013jt.core.nativead.convert.C2511a;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2519k implements InterfaceC2360z {

    /* JADX INFO: renamed from: a */
    public final C2416e f3849a;

    /* JADX INFO: renamed from: b */
    public JuTuiNativeAdLoadListener f3850b;

    /* JADX INFO: renamed from: c */
    public C2502u f3851c;

    /* JADX INFO: renamed from: d */
    public final C2411b f3852d;

    /* JADX INFO: renamed from: e */
    public final HandlerC2347s0 f3853e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f3854f = false;

    public C2519k(C2411b c2411b) {
        HandlerC2347s0 handlerC2347s0M1547a = new C2349t0(Looper.getMainLooper(), this).m1547a();
        this.f3853e = handlerC2347s0M1547a;
        this.f3849a = new C2416e(c2411b.m1623a(), handlerC2347s0M1547a);
        this.f3852d = c2411b;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    /* JADX INFO: renamed from: a */
    public final void mo1548a(Message message) {
        ArrayList arrayList;
        int i = message.what;
        if (i == 100) {
            this.f3854f = true;
            C2168a.m1335a("load native advert outTime");
            HandlerC2347s0 handlerC2347s0 = this.f3853e;
            if (handlerC2347s0 != null) {
                handlerC2347s0.removeMessages(100);
            }
            JuTuiNativeAdLoadListener juTuiNativeAdLoadListener = this.f3850b;
            if (juTuiNativeAdLoadListener != null) {
                juTuiNativeAdLoadListener.onAdLoadFail(new AdError.Builder().fromAdErrorCode(AdErrorCode.TIMEOUT).build());
                return;
            }
            return;
        }
        if (i != 301) {
            if (i != 302) {
                return;
            }
            m1725a(message.obj);
            return;
        }
        C2502u c2502u = this.f3851c;
        if (c2502u == null || (arrayList = c2502u.f3786d) == null || arrayList.isEmpty()) {
            m1725a(message.obj);
            return;
        }
        if (this.f3854f || this.f3851c == null) {
            return;
        }
        C2168a.m1335a("call back onLoadedSuccess");
        HandlerC2347s0 handlerC2347s02 = this.f3853e;
        if (handlerC2347s02 != null) {
            handlerC2347s02.removeMessages(100);
        }
        ArrayList arrayList2 = new ArrayList(this.f3851c.f3786d.size());
        for (C2468g0 c2468g0 : this.f3851c.f3786d) {
            new C2511a();
            arrayList2.add(new C2517i(c2468g0));
        }
        JuTuiNativeAdLoadListener juTuiNativeAdLoadListener2 = this.f3850b;
        if (juTuiNativeAdLoadListener2 != null) {
            juTuiNativeAdLoadListener2.onAdLoadSuccess(arrayList2);
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    public final void isValid() {
    }

    /* JADX INFO: renamed from: a */
    public final void m1725a(Object obj) {
        if (this.f3854f) {
            return;
        }
        C2168a.m1335a("load advert fail");
        HandlerC2347s0 handlerC2347s0 = this.f3853e;
        if (handlerC2347s0 != null) {
            handlerC2347s0.removeMessages(100);
        }
        if (this.f3850b != null) {
            AdError adErrorBuild = obj instanceof C2502u ? ((C2502u) obj).f3785c : null;
            if (adErrorBuild == null) {
                adErrorBuild = new AdError.Builder().fromAdErrorCode(AdErrorCode.NO_FILL).build();
            }
            C2168a.m1335a("onLoadedFail " + adErrorBuild.getMessage() + " index = " + adErrorBuild.getCode());
            this.f3850b.onAdLoadFail(adErrorBuild);
        }
    }
}
