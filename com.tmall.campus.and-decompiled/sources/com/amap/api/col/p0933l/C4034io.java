package com.amap.api.col.p0933l;

import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.io */
/* JADX INFO: compiled from: LogJsonDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4034io extends AbstractC4037ir {

    /* JADX INFO: renamed from: a */
    public StringBuilder f7434a;

    /* JADX INFO: renamed from: b */
    public boolean f7435b;

    public C4034io(AbstractC4037ir abstractC4037ir) {
        super(abstractC4037ir);
        this.f7434a = new StringBuilder();
        this.f7435b = true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) {
        byte[] bArrM4537a = C3957fs.m4537a(this.f7434a.toString());
        this.f7440d = bArrM4537a;
        this.f7435b = true;
        StringBuilder sb = this.f7434a;
        sb.delete(0, sb.length());
        return bArrM4537a;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: b */
    public final void mo5107b(byte[] bArr) {
        String strM4528a = C3957fs.m4528a(bArr);
        if (this.f7435b) {
            this.f7435b = false;
        } else {
            this.f7434a.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        StringBuilder sb = this.f7434a;
        sb.append("{\"log\":\"");
        sb.append(strM4528a);
        sb.append("\"}");
    }
}
