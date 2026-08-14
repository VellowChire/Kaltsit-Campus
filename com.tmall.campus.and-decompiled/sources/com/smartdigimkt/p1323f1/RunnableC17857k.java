package com.smartdigimkt.p1323f1;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.f1.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17857k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f66054a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17858l f66055b;

    public RunnableC17857k(C17858l c17858l, ViewGroup viewGroup) {
        this.f66055b = c17858l;
        this.f66054a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = this.f66055b.f66033h;
        if (map == null) {
            map = new HashMap(2);
        }
        C17858l c17858l = this.f66055b;
        c17858l.f66034i.mo77021a(this.f66054a, map, c17858l.f66056n);
    }
}
