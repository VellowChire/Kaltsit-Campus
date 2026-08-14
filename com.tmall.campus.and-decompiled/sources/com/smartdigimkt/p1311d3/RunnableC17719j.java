package com.smartdigimkt.p1311d3;

import android.content.Context;
import com.anythink.core.common.p202v.C5201o;
import com.smartdigimkt.p1442y4.C19241e;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.d3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17719j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65588b = C5201o.a.f17775a;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19241e f65589c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17722m f65590d;

    public RunnableC17719j(C17722m c17722m, Context context, C19241e c19241e) {
        this.f65590d = c17722m;
        this.f65587a = context;
        this.f65589c = c19241e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C17715f(this.f65587a, this.f65588b, this.f65589c));
        C17722m.m76625a(this.f65590d, arrayList, false);
    }
}
