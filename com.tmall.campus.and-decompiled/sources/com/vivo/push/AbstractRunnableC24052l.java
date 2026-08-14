package com.vivo.push;

import android.content.Context;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.vivo.push.p1582b.C23990n;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.l */
/* JADX INFO: compiled from: PushClientTask.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractRunnableC24052l implements Runnable {

    /* JADX INFO: renamed from: a */
    protected Context f75759a;

    /* JADX INFO: renamed from: b */
    private int f75760b;

    /* JADX INFO: renamed from: c */
    private AbstractC24057o f75761c;

    /* JADX INFO: renamed from: a */
    public abstract void mo83440a(AbstractC24057o abstractC24057o);

    public AbstractRunnableC24052l(AbstractC24057o abstractC24057o) {
        this.f75760b = -1;
        this.f75761c = abstractC24057o;
        int iM83566b = abstractC24057o.m83566b();
        this.f75760b = iM83566b;
        if (iM83566b < 0) {
            throw new IllegalArgumentException("PushTask need a > 0 task id.");
        }
        this.f75759a = C24045e.m83498a().m83535h();
    }

    /* JADX INFO: renamed from: a */
    public final int m83545a() {
        return this.f75760b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f75759a;
        if (context != null && !(this.f75761c instanceof C23990n)) {
            C24077o.m83636a(context, "[执行指令]" + this.f75761c);
        }
        mo83440a(this.f75761c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        AbstractC24057o abstractC24057o = this.f75761c;
        sb.append(abstractC24057o == null ? "[null]" : abstractC24057o.toString());
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
