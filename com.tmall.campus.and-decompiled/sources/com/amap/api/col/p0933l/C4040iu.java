package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.iu */
/* JADX INFO: compiled from: MobileUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4040iu extends AbstractC4043ix {

    /* JADX INFO: renamed from: b */
    public Context f7444b;

    /* JADX INFO: renamed from: d */
    public boolean f7445d;

    /* JADX INFO: renamed from: e */
    public int f7446e;

    /* JADX INFO: renamed from: f */
    public int f7447f;

    /* JADX INFO: renamed from: a */
    public String f7443a = "iKey";

    /* JADX INFO: renamed from: g */
    public int f7448g = 0;

    public C4040iu(Context context, boolean z, int i, int i2, String str) {
        m5112a(context, z, i, i2, str, 0);
    }

    public C4040iu(Context context, boolean z, int i, int i2, String str, int i3) {
        m5112a(context, z, i, i2, str, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m5112a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.f7444b = context;
        this.f7445d = z;
        this.f7446e = i;
        this.f7447f = i2;
        this.f7443a = str;
        this.f7448g = i3;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: c */
    public final boolean mo4682c() {
        if (C3948fj.m4422n(this.f7444b) == 1) {
            return true;
        }
        if (!this.f7445d) {
            return false;
        }
        String strM4770a = C3985gt.m4770a(this.f7444b, this.f7443a);
        if (TextUtils.isEmpty(strM4770a)) {
            return true;
        }
        String[] strArrSplit = strM4770a.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f7447f;
        }
        C3985gt.m4776b(this.f7444b, this.f7443a);
        return true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: a */
    public final int mo4678a() {
        int i;
        if ((C3948fj.m4422n(this.f7444b) == 1 || (i = this.f7446e) <= 0) && ((i = this.f7448g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        AbstractC4043ix abstractC4043ix = this.f7454c;
        return abstractC4043ix != null ? Math.max(i, abstractC4043ix.mo4678a()) : i;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: a_ */
    public final void mo5113a_(int i) {
        if (C3948fj.m4422n(this.f7444b) == 1) {
            return;
        }
        String strM4524a = C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd");
        String strM4770a = C3985gt.m4770a(this.f7444b, this.f7443a);
        if (!TextUtils.isEmpty(strM4770a)) {
            String[] strArrSplit = strM4770a.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
            if (strArrSplit == null || strArrSplit.length < 2) {
                C3985gt.m4776b(this.f7444b, this.f7443a);
            } else if (strM4524a.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        C3985gt.m4773a(this.f7444b, this.f7443a, strM4524a + "|" + i);
    }
}
