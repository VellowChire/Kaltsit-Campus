package com.smartdigimkt.p1339i;

import com.smartdigimkt.p1327g.C17892r;

/* JADX INFO: renamed from: com.smartdigimkt.i.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18027f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18030i f66640b;

    public RunnableC18027f(C18030i c18030i, C17892r c17892r) {
        this.f66640b = c18030i;
        this.f66639a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f66640b.f66645a.cancel(C18030i.m77031a(this.f66640b, this.f66639a).f66649a);
            this.f66640b.f66646b.remove(this.f66639a.f66152o);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
