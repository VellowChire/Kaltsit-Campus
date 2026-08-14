package com.amap.api.col.p0933l;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.amap.api.col.3l.il */
/* JADX INFO: compiled from: ByteJoinDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4031il extends AbstractC4037ir {

    /* JADX INFO: renamed from: a */
    public ByteArrayOutputStream f7428a;

    public C4031il(AbstractC4037ir abstractC4037ir) {
        super(abstractC4037ir);
        this.f7428a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) {
        byte[] byteArray = this.f7428a.toByteArray();
        try {
            this.f7428a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f7428a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: b */
    public final void mo5107b(byte[] bArr) {
        try {
            this.f7428a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
