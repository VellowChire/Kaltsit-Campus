package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.s.eo */
/* JADX INFO: compiled from: TimeUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4238eo extends AbstractC4239ep {

    /* JADX INFO: renamed from: a */
    public int f8939a;

    /* JADX INFO: renamed from: b */
    public long f8940b;

    /* JADX INFO: renamed from: d */
    public String f8941d;

    /* JADX INFO: renamed from: e */
    public Context f8942e;

    public C4238eo(Context context, int i, String str, AbstractC4239ep abstractC4239ep) {
        super(abstractC4239ep);
        this.f8939a = i;
        this.f8941d = str;
        this.f8942e = context;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final boolean mo6553a() {
        if (this.f8940b == 0) {
            String strM6302a = C4195cy.m6302a(this.f8942e, this.f8941d);
            this.f8940b = TextUtils.isEmpty(strM6302a) ? 0L : Long.parseLong(strM6302a);
        }
        return System.currentTimeMillis() - this.f8940b >= ((long) this.f8939a);
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final void mo6557a(boolean z) {
        super.mo6557a(z);
        if (z) {
            String str = this.f8941d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f8940b = jCurrentTimeMillis;
            C4195cy.m6305a(this.f8942e, str, String.valueOf(jCurrentTimeMillis));
        }
    }
}
