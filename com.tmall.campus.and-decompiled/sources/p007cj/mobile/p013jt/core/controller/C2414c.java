package p007cj.mobile.p013jt.core.controller;

import android.os.Handler;
import android.os.Message;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.AbstractC2171c;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.core.controller.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2414c extends AbstractC2415d {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2416e f3530b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2414c(C2416e c2416e, C2502u c2502u) {
        super(c2502u);
        this.f3530b = c2416e;
    }

    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: a */
    public final void mo1444a(int i) {
        C2168a.m1335a("onException. type=".concat(AbstractC2171c.m1351a(i)));
        C2502u c2502u = this.f3531a;
        if (c2502u.f3785c == null) {
            if (3 == i) {
                c2502u.m1703a(AdErrorCode.PARSE_ERROR);
            } else if (7 == i) {
                c2502u.m1703a(AdErrorCode.SERVER_ERROR);
            } else if (2 == i) {
                c2502u.m1703a(AdErrorCode.NETWORK_ERROR);
            } else if (9 == i) {
                c2502u.m1703a(AdErrorCode.UNKNOWN);
            }
        }
        Handler handler = this.f3530b.f3533b;
        if (handler != null) {
            handler.sendMessage(Message.obtain(handler, 302, this.f3531a));
        }
    }

    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: b */
    public final void mo1445b() {
        if (this.f3530b.f3533b != null) {
            C2168a.m1335a("onSuccess.....");
            Handler handler = this.f3530b.f3533b;
            handler.sendMessage(Message.obtain(handler, 301, this.f3531a));
        }
    }

    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: a */
    public final void mo1443a() {
        C2168a.m1335a("onStart.....");
    }
}
