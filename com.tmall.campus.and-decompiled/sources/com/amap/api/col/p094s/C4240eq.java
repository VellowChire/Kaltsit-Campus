package com.amap.api.col.p094s;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.s.eq */
/* JADX INFO: compiled from: WiFiUplateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4240eq extends AbstractC4239ep {

    /* JADX INFO: renamed from: a */
    public Context f8944a;

    /* JADX INFO: renamed from: b */
    public boolean f8945b = false;

    public C4240eq(Context context) {
        this.f8944a = context;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final boolean mo6553a() {
        return C4165bv.m6045m(this.f8944a) == 1 || this.f8945b;
    }
}
