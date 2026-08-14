package com.smartdigimkt.p1417u3;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.smartdigimkt.p1367m3.AbstractC18242e;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.u3.o */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19036o {

    /* JADX INFO: renamed from: b */
    public final Handler f70215b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f70214a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f70216c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final RunnableC19035n f70217d = new RunnableC19035n(this);

    public AbstractC19036o(Context context) {
        Handler handler;
        context.getApplicationContext();
        C19229g.m78213f().m78214a();
        C19199b c19199b = C19202e.m78157a().f70787a;
        c19199b.getClass();
        String strM78150a = C19199b.m78150a(9);
        C19229g.m78213f().getClass();
        synchronized (c19199b) {
            handler = (Handler) c19199b.f70780g.get(strM78150a);
            if (handler == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread(strM78150a);
                    handlerThread.setPriority(1);
                    handlerThread.start();
                    Thread.currentThread().getId();
                    Thread.currentThread().getName();
                    Handler handler2 = new Handler(handlerThread.getLooper());
                    try {
                        c19199b.f70780g.put(strM78150a, handler2);
                        handler = handler2;
                    } catch (Throwable th) {
                        th = th;
                        handler = handler2;
                        th.getMessage();
                        AbstractC19029h.m77935a("create handler thread error", th.getMessage() + ", " + AbstractC19247k.m78327a(th.getStackTrace()), C19229g.m78213f().m78227g(), "");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        this.f70215b = handler;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77951a(AbstractC18242e abstractC18242e, boolean z) {
        Handler handler;
        try {
            if (C19229g.m78213f().f70870e) {
                boolean z2 = true;
                if (z) {
                    this.f70214a.add(abstractC18242e);
                    m77952a(true);
                } else {
                    C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                    if (this.f70216c.compareAndSet(false, true)) {
                        if (c19181aM78058a.f70674n > 0 && (handler = this.f70215b) != null) {
                            handler.removeCallbacks(this.f70217d);
                            this.f70215b.postDelayed(this.f70217d, c19181aM78058a.f70674n);
                            z2 = false;
                        }
                        this.f70214a.add(abstractC18242e);
                        m77952a(z2);
                    } else {
                        z2 = false;
                        this.f70214a.add(abstractC18242e);
                        m77952a(z2);
                    }
                }
            } else {
                this.f70214a.add(abstractC18242e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77910a(ArrayList arrayList);

    /* JADX INFO: renamed from: a */
    public final synchronized void m77952a(boolean z) {
        Handler handler;
        try {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f70214a);
                if (arrayList.size() > 0) {
                    mo77910a(arrayList);
                }
                this.f70214a.clear();
            } else {
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                ArrayList arrayList2 = new ArrayList();
                int size = this.f70214a.size();
                int i = c19181aM78058a.f70673m;
                if (size >= i) {
                    for (int i2 = i - 1; i2 >= 0; i2--) {
                        arrayList2.add((AbstractC18242e) this.f70214a.get(i2));
                        this.f70214a.remove(i2);
                    }
                    if (arrayList2.size() > 0) {
                        mo77910a(arrayList2);
                    }
                }
            }
            if (this.f70214a.isEmpty() && (handler = this.f70215b) != null) {
                handler.removeCallbacks(this.f70217d);
                this.f70216c.set(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
