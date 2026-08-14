package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.em */
/* JADX INFO: compiled from: MobileUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4236em extends AbstractC4239ep {

    /* JADX INFO: renamed from: b */
    public Context f8933b;

    /* JADX INFO: renamed from: d */
    public boolean f8934d;

    /* JADX INFO: renamed from: e */
    public int f8935e;

    /* JADX INFO: renamed from: f */
    public int f8936f;

    /* JADX INFO: renamed from: a */
    public String f8932a = "iKey";

    /* JADX INFO: renamed from: g */
    public int f8937g = 0;

    public C4236em(Context context, boolean z, int i, int i2, String str, int i3) {
        m6555a(context, z, i, i2, str, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m6555a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.f8933b = context;
        this.f8934d = z;
        this.f8935e = i;
        this.f8936f = i2;
        this.f8932a = str;
        this.f8937g = i3;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final boolean mo6553a() {
        if (C4165bv.m6045m(this.f8933b) == 1) {
            return true;
        }
        if (!this.f8934d) {
            return false;
        }
        String strM6302a = C4195cy.m6302a(this.f8933b, this.f8932a);
        if (TextUtils.isEmpty(strM6302a)) {
            return true;
        }
        String[] strArrSplit = strM6302a.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !C4174cd.m6149a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f8936f;
        }
        C4195cy.m6308b(this.f8933b, this.f8932a);
        return true;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: b */
    public final int mo6556b() {
        int i;
        if ((C4165bv.m6045m(this.f8933b) == 1 || (i = this.f8935e) <= 0) && ((i = this.f8937g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        AbstractC4239ep abstractC4239ep = this.f8943c;
        return abstractC4239ep != null ? Math.max(i, abstractC4239ep.mo6556b()) : i;
    }

    @Override // com.amap.api.col.p094s.AbstractC4239ep
    /* JADX INFO: renamed from: a */
    public final void mo6554a(int i) {
        if (C4165bv.m6045m(this.f8933b) == 1) {
            return;
        }
        String strM6149a = C4174cd.m6149a(System.currentTimeMillis(), "yyyyMMdd");
        String strM6302a = C4195cy.m6302a(this.f8933b, this.f8932a);
        if (!TextUtils.isEmpty(strM6302a)) {
            String[] strArrSplit = strM6302a.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
            if (strArrSplit == null || strArrSplit.length < 2) {
                C4195cy.m6308b(this.f8933b, this.f8932a);
            } else if (strM6149a.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        C4195cy.m6305a(this.f8933b, this.f8932a, strM6149a + "|" + i);
    }
}
