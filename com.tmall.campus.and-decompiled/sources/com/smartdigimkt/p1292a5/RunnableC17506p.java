package com.smartdigimkt.p1292a5;

import android.content.Context;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1320e5.C17807i;
import com.smartdigimkt.p1320e5.C17809k;
import com.smartdigimkt.p1320e5.C17810l;
import com.smartdigimkt.p1320e5.C17815q;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.taobao.android.weex_framework.event.MUSEvent;

/* JADX INFO: renamed from: com.smartdigimkt.a5.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17506p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65048a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65049b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SDMAdRequest f65050c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC17505o f65051d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C17507q f65052e;

    public RunnableC17506p(C17507q c17507q, Context context, int i, SDMAdRequest sDMAdRequest, InterfaceC17505o interfaceC17505o) {
        this.f65052e = c17507q;
        this.f65048a = context;
        this.f65049b = i;
        this.f65050c = sDMAdRequest;
        this.f65051d = interfaceC17505o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17507q c17507q = this.f65052e;
        AbstractC19259w.m78360a(c17507q.f65054b, AbstractC19246j.m78318a(String.valueOf(c17507q.f65053a)), MUSEvent.ON_LOAD, "start", "");
        C17810l c17810l = new C17810l();
        C17815q c17815q = new C17815q();
        c17810l.f65343a = c17815q;
        C17807i c17807i = new C17807i();
        c17815q.f65343a = c17807i;
        c17807i.f65343a = new C17809k();
        Context context = this.f65048a;
        C17507q c17507q2 = this.f65052e;
        c17810l.m76591c(new C17620a(context, c17507q2.f65054b, c17507q2.f65053a, this.f65049b, this.f65050c, this.f65051d));
    }
}
