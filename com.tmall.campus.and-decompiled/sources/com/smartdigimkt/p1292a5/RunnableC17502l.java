package com.smartdigimkt.p1292a5;

import android.content.Context;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1320e5.C17800b;
import com.smartdigimkt.p1320e5.C17806h;
import com.smartdigimkt.p1320e5.C17807i;
import com.smartdigimkt.p1320e5.C17810l;
import com.smartdigimkt.p1320e5.C17812n;
import com.smartdigimkt.p1320e5.C17815q;
import com.smartdigimkt.p1320e5.C17818t;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.taobao.android.weex_framework.event.MUSEvent;

/* JADX INFO: renamed from: com.smartdigimkt.a5.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17502l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65042b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SDMAdRequest f65043c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC17505o f65044d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C17503m f65045e;

    public RunnableC17502l(C17503m c17503m, Context context, int i, SDMAdRequest sDMAdRequest, InterfaceC17505o interfaceC17505o) {
        this.f65045e = c17503m;
        this.f65041a = context;
        this.f65042b = i;
        this.f65043c = sDMAdRequest;
        this.f65044d = interfaceC17505o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17503m c17503m = this.f65045e;
        AbstractC19259w.m78360a(c17503m.f65047b, AbstractC19246j.m78318a(String.valueOf(c17503m.f65046a)), MUSEvent.ON_LOAD, "start", "");
        C17810l c17810l = new C17810l();
        C17815q c17815q = new C17815q();
        c17810l.f65343a = c17815q;
        C17807i c17807i = new C17807i();
        c17815q.f65343a = c17807i;
        C17818t c17818t = new C17818t();
        c17807i.f65343a = c17818t;
        C17812n c17812n = new C17812n();
        c17818t.f65343a = c17812n;
        C17806h c17806h = new C17806h();
        c17812n.f65343a = c17806h;
        c17806h.f65343a = new C17800b();
        Context context = this.f65041a;
        C17503m c17503m2 = this.f65045e;
        c17810l.m76591c(new C17620a(context, c17503m2.f65047b, c17503m2.f65046a, this.f65042b, this.f65043c, this.f65044d));
    }
}
