package com.smartdigimkt.p1395r0;

import android.net.Uri;
import com.smartdigimkt.p1315e0.AbstractC17770n0;
import com.smartdigimkt.p1315e0.InterfaceC17757h;
import com.smartdigimkt.p1322f0.C17845c;
import com.smartdigimkt.p1346j0.InterfaceC18095f;
import com.smartdigimkt.p1414u0.C18973a0;
import com.smartdigimkt.p1414u0.HandlerC18997w;
import com.smartdigimkt.p1414u0.InterfaceC18982h;
import com.smartdigimkt.p1414u0.RunnableC18999y;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.r0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18552j {

    /* JADX INFO: renamed from: c */
    public InterfaceC17757h f68483c;

    /* JADX INFO: renamed from: d */
    public AbstractC17770n0 f68484d;

    /* JADX INFO: renamed from: e */
    public Object f68485e;

    /* JADX INFO: renamed from: f */
    public final Uri f68486f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18982h f68487g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18095f f68488h;

    /* JADX INFO: renamed from: n */
    public boolean f68494n;

    /* JADX INFO: renamed from: a */
    public final ArrayList f68481a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public final C18569x f68482b = new C18569x(new CopyOnWriteArrayList(), null);

    /* JADX INFO: renamed from: i */
    public final int f68489i = -1;

    /* JADX INFO: renamed from: j */
    public final String f68490j = null;

    /* JADX INFO: renamed from: k */
    public final int f68491k = 1048576;

    /* JADX INFO: renamed from: m */
    public long f68493m = -9223372036854775807L;

    /* JADX INFO: renamed from: l */
    public final Object f68492l = null;

    public C18552j(Uri uri, InterfaceC18982h interfaceC18982h, InterfaceC18095f interfaceC18095f) {
        this.f68486f = uri;
        this.f68487g = interfaceC18982h;
        this.f68488h = interfaceC18095f;
    }

    /* JADX INFO: renamed from: a */
    public final void m77542a(C17845c c17845c) {
        C18569x c18569x = this.f68482b;
        for (C18568w c18568w : c18569x.f68523c) {
            if (c18568w.f68520b == c17845c) {
                c18569x.f68523c.remove(c18568w);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77543a(InterfaceC18556l interfaceC18556l) {
        long jM77515a;
        C18550i c18550i = (C18550i) interfaceC18556l;
        if (c18550i.f68471t) {
            for (C18543e0 c18543e0 : c18550i.f68468q) {
                C18537b0 c18537b0 = c18543e0.f68411c;
                synchronized (c18537b0) {
                    int i = c18537b0.f68393i;
                    if (i == 0) {
                        jM77515a = -1;
                    } else {
                        jM77515a = c18537b0.m77515a(i);
                    }
                }
                c18543e0.m77526a(jM77515a);
            }
        }
        C18973a0 c18973a0 = c18550i.f68460i;
        HandlerC18997w handlerC18997w = c18973a0.f70068b;
        if (handlerC18997w != null) {
            handlerC18997w.m77903a(true);
        }
        c18973a0.f70067a.execute(new RunnableC18999y(c18550i));
        c18973a0.f70067a.shutdown();
        c18550i.f68465n.removeCallbacksAndMessages(null);
        c18550i.f68466o = null;
        c18550i.f68451L = true;
        C18569x c18569x = c18550i.f68455d;
        if (c18569x.f68522b != null) {
            for (C18568w c18568w : c18569x.f68523c) {
                C18569x.m77546a(c18568w.f68519a, new RunnableC18561p(c18569x, c18568w.f68520b));
            }
            return;
        }
        throw new IllegalStateException();
    }
}
