package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.3l.iw */
/* JADX INFO: compiled from: TimeUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4042iw extends AbstractC4043ix {

    /* JADX INFO: renamed from: a */
    public int f7450a;

    /* JADX INFO: renamed from: b */
    public long f7451b;

    /* JADX INFO: renamed from: d */
    public String f7452d;

    /* JADX INFO: renamed from: e */
    public Context f7453e;

    public C4042iw(Context context, int i, String str, AbstractC4043ix abstractC4043ix) {
        super(abstractC4043ix);
        this.f7450a = i;
        this.f7452d = str;
        this.f7453e = context;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: c */
    public final boolean mo4682c() {
        if (this.f7451b == 0) {
            String strM4770a = C3985gt.m4770a(this.f7453e, this.f7452d);
            this.f7451b = TextUtils.isEmpty(strM4770a) ? 0L : Long.parseLong(strM4770a);
        }
        return System.currentTimeMillis() - this.f7451b >= ((long) this.f7450a);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: a_ */
    public final void mo5114a_(boolean z) {
        super.mo5114a_(z);
        if (z) {
            String str = this.f7452d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f7451b = jCurrentTimeMillis;
            C3985gt.m4773a(this.f7453e, str, String.valueOf(jCurrentTimeMillis));
        }
    }
}
