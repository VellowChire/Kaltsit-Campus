package com.smartdigimkt.p1311d3;

import android.content.Context;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.d3.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17717h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f65579a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17722m f65580b;

    public RunnableC17717h(C17722m c17722m, ArrayList arrayList) {
        this.f65580b = c17722m;
        this.f65579a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context contextM78225d;
        List list = this.f65579a;
        if (list == null || list.size() <= 0 || (contextM78225d = C19229g.m78213f().m78225d()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f65579a.size(); i++) {
            C17710a c17710a = (C17710a) this.f65579a.get(i);
            if (c17710a != null) {
                arrayList.add(new C17714e(contextM78225d, c17710a.f65564a, c17710a.f65565b, AbstractC19261y.m78363a(contextM78225d, "sdm_adx_rp_sdk", "det_time_" + c17710a.f65565b)));
            }
        }
        if (arrayList.size() > 0) {
            C17722m.m76625a(this.f65580b, arrayList, false);
        }
    }
}
