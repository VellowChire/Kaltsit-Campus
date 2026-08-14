package com.amap.api.col.p094s;

import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.eg */
/* JADX INFO: compiled from: LogJsonDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4230eg extends AbstractC4233ej {

    /* JADX INFO: renamed from: a */
    public StringBuilder f8923a;

    /* JADX INFO: renamed from: b */
    public boolean f8924b;

    public C4230eg(AbstractC4233ej abstractC4233ej) {
        super(abstractC4233ej);
        this.f8923a = new StringBuilder();
        this.f8924b = true;
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: a */
    public final byte[] mo6547a(byte[] bArr) {
        byte[] bArrM6162a = C4174cd.m6162a(this.f8923a.toString());
        this.f8929d = bArrM6162a;
        this.f8924b = true;
        StringBuilder sb = this.f8923a;
        sb.delete(0, sb.length());
        return bArrM6162a;
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: b */
    public final void mo6548b(byte[] bArr) {
        String strM6153a = C4174cd.m6153a(bArr);
        if (this.f8924b) {
            this.f8924b = false;
        } else {
            this.f8923a.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        StringBuilder sb = this.f8923a;
        sb.append("{\"log\":\"");
        sb.append(strM6153a);
        sb.append("\"}");
    }
}
