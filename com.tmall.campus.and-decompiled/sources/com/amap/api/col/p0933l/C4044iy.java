package com.amap.api.col.p0933l;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.3l.iy */
/* JADX INFO: compiled from: WiFiUplateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4044iy extends AbstractC4043ix {

    /* JADX INFO: renamed from: a */
    public Context f7455a;

    /* JADX INFO: renamed from: b */
    public boolean f7456b;

    public C4044iy(Context context, boolean z) {
        this.f7455a = context;
        this.f7456b = z;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: c */
    public final boolean mo4682c() {
        return C3948fj.m4422n(this.f7455a) == 1 || this.f7456b;
    }
}
