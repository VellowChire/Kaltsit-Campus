package com.smartdigimkt.p1311d3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.d3.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17721l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17722m f65593a;

    public RunnableC17721l(C17722m c17722m) {
        this.f65593a = c17722m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65593a.f65600f) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Context contextM78225d = C19229g.m78213f().m78225d();
                if (contextM78225d == null) {
                    return;
                }
                Long l = this.f65593a.f65606l;
                if (l != null) {
                    long jLongValue = jCurrentTimeMillis - l.longValue();
                    C17722m c17722m = this.f65593a;
                    if (jLongValue >= c17722m.f65604j) {
                        if (c17722m.f65605k.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = this.f65593a.f65599e.entrySet().iterator();
                            while (it.hasNext()) {
                                C17711b c17711b = (C17711b) ((Map.Entry) it.next()).getValue();
                                String str = c17711b.f65566a;
                                if (!TextUtils.isEmpty(str)) {
                                    long j = jCurrentTimeMillis - c17711b.f65567b;
                                    C17722m c17722m2 = this.f65593a;
                                    if (j > c17722m2.f65604j && !c17722m2.f65605k.contains(str)) {
                                        String str2 = this.f65593a.f65595a;
                                        try {
                                            arrayList.add(new C17712c(contextM78225d, str, c17711b.f65571f, c17711b.f65567b, c17711b.f65568c));
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                C17722m.m76625a(this.f65593a, arrayList, true);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
