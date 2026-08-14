package p007cj.mobile.p013jt.core.modle;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2287a;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2470h0 implements IJuTuiBiddingAdData {

    /* JADX INFO: renamed from: a */
    public final long f3706a;

    /* JADX INFO: renamed from: b */
    public final List f3707b;

    /* JADX INFO: renamed from: c */
    public final List f3708c;

    /* JADX INFO: renamed from: d */
    public final String f3709d;

    public C2470h0(long j, List<String> list, List<String> list2, String str) {
        this.f3706a = j;
        this.f3707b = list;
        this.f3708c = list2;
        this.f3709d = str;
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final long getEcpm() {
        return this.f3706a;
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final Map getExtra() {
        return Collections.emptyMap();
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final void notifyLoss(float f, IJuTuiBiddingAdData.LOSS_REASON loss_reason, String str) {
        C2283b.m1456a(this.f3708c, new C2287a((int) f, loss_reason.code, "bid_fail", this.f3709d));
    }

    @Override // p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData
    public final void notifyWin(float f) {
        C2283b.m1456a(this.f3707b, new C2287a((int) this.f3706a, 1, "bid_win", this.f3709d));
    }
}
