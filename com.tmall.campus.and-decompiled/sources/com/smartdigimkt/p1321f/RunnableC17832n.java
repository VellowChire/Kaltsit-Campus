package com.smartdigimkt.p1321f;

import android.content.Context;
import android.util.TypedValue;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.RunnableC17886l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1345j.AbstractC18089c;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.f.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17832n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65962a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18016a f65963b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18074c f65964c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f65965d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f65966e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Runnable f65967f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC18412b f65968g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C17839u f65969h;

    public RunnableC17832n(C17839u c17839u, Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, Runnable runnable, InterfaceC18412b interfaceC18412b) {
        this.f65969h = c17839u;
        this.f65962a = context;
        this.f65963b = c18016a;
        this.f65964c = abstractC18074c;
        this.f65965d = str;
        this.f65966e = str2;
        this.f65967f = runnable;
        this.f65968g = interfaceC18412b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17839u c17839u = this.f65969h;
        Context context = this.f65962a;
        C18016a c18016a = this.f65963b;
        AbstractC18074c abstractC18074c = this.f65964c;
        String str = this.f65965d;
        String str2 = this.f65966e;
        Runnable runnable = this.f65967f;
        InterfaceC18412b interfaceC18412b = this.f65968g;
        c17839u.getClass();
        if (runnable != null) {
            runnable.run();
        }
        C17892r c17892r = new C17892r();
        c17892r.f66152o = AbstractC19246j.m78317a(abstractC18074c);
        c17892r.f66138a = c18016a.f66593f;
        c17892r.f66143f = abstractC18074c.f66765a;
        c17892r.f66139b = str;
        c17892r.f66151n = str2;
        c17892r.f66142e = abstractC18074c.f66781m;
        c17892r.f66140c = abstractC18074c.f66769c;
        c17892r.f66147j = abstractC18074c;
        c17892r.f66148k = c18016a;
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d != null) {
            c17892r.f66153p = abstractC18075d.f66810F == 1;
            c17892r.f66155r = abstractC18075d.f66816H;
            c17892r.f66154q = abstractC18075d.f66813G;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, context.getResources().getDisplayMetrics());
        c17892r.f66141d = C18478m.m77456a(context).m77462b(new C18480o(1, abstractC18074c.f66773e), iApplyDimension, iApplyDimension);
        String str3 = abstractC18074c.f66779k;
        if (str3 != null) {
            String str4 = c18016a.f66593f;
            if (str4 == null) {
                str4 = "";
            }
            c17892r.f66149l = str3.replaceAll("\\{req_id\\}", str4);
        }
        c17892r.f66150m = interfaceC18412b;
        c17892r.f66160w = AbstractC18089c.m77178a(c17892r.f66152o);
        c17892r.f66157t = c18016a.f66588a;
        c17892r.f66158u = c18016a.f66592e;
        c17892r.f66159v = String.valueOf(c18016a.f66597j);
        ConcurrentHashMap concurrentHashMap = c17839u.f65991h;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(c17892r.f66152o);
        }
        ConcurrentHashMap concurrentHashMap2 = c17839u.f65992i;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.remove(c17892r.f66152o);
        }
        String str5 = c17892r.f66152o;
        if (!c17839u.m76809a(str5)) {
            c17839u.m76814c(c17892r);
            return;
        }
        C17889o c17889o = c17839u.f65998o;
        C17833o c17833o = new C17833o(c17839u, c17892r);
        c17889o.getClass();
        c17889o.f66123c.m78164b(new RunnableC17886l(c17889o, str5, c17833o));
    }
}
