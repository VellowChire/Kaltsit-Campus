package com.kwad.sdk.core.report;

import android.content.Context;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.report.AbstractC15107e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15594bt;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.u */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC15123u<T extends AbstractC15107e, R extends InterfaceC15086f> implements Runnable {
    private static AtomicLong aWJ = new AtomicLong(-1);
    protected final InterfaceC15114l<T> aUU;
    protected final AbstractC15104b<T, R> aWK;
    protected final AtomicInteger aWL;
    protected final Context mContext;

    /* JADX INFO: renamed from: com.kwad.sdk.core.report.u$a */
    public interface a {
        /* JADX INFO: renamed from: No */
        void mo68748No();
    }

    public RunnableC15123u(Context context, InterfaceC15114l<T> interfaceC15114l, AbstractC15104b<T, R> abstractC15104b, AtomicInteger atomicInteger) {
        this.mContext = context;
        this.aUU = interfaceC15114l;
        this.aWK = abstractC15104b;
        this.aWL = atomicInteger;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.aWL.get() > 0 || !C15562aq.isNetworkConnected(this.mContext)) {
            return;
        }
        m68747Nn();
    }

    /* JADX INFO: renamed from: Nn */
    public final void m68747Nn() {
        long jM71223WI = C15594bt.m71223WI();
        if (jM71223WI >= aWJ.get() * 2) {
            try {
                List<T> listMo68711eE = this.aUU.mo68711eE(200);
                if (listMo68711eE.isEmpty()) {
                    return;
                }
                this.aWK.m68695a(listMo68711eE, new AtomicBoolean(false), new a() { // from class: com.kwad.sdk.core.report.u.1
                    @Override // com.kwad.sdk.core.report.RunnableC15123u.a
                    /* JADX INFO: renamed from: No */
                    public final void mo68748No() {
                        RunnableC15123u.this.m68747Nn();
                    }
                });
            } catch (OutOfMemoryError e) {
                aWJ.set(jM71223WI);
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(e);
            } catch (Throwable th) {
                ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
            }
        }
    }
}
