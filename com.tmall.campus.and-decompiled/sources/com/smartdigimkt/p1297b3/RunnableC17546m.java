package com.smartdigimkt.p1297b3;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.b3.m */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17546m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17549p f65127a;

    public RunnableC17546m(C17549p c17549p) {
        this.f65127a = c17549p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65127a.f65139e) {
            try {
                this.f65127a.m76515a();
                ArrayList arrayListM76952d = this.f65127a.f65136b.m76952d();
                if (arrayListM76952d != null) {
                    for (int i = 0; i < arrayListM76952d.size(); i++) {
                        C17550q c17550q = (C17550q) arrayListM76952d.get(i);
                        String str = TextUtils.isEmpty(c17550q.f65140a) ? "" : c17550q.f65140a;
                        if (!TextUtils.isEmpty(str)) {
                            C17551r c17551r = (C17551r) this.f65127a.f65137c.get(str);
                            if (c17551r == null) {
                                c17551r = new C17551r();
                                this.f65127a.f65137c.put(str, c17551r);
                            }
                            c17551r.m76516a(c17550q);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
