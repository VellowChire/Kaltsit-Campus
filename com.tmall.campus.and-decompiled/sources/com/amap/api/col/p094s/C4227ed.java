package com.amap.api.col.p094s;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.amap.api.col.s.ed */
/* JADX INFO: compiled from: ByteJoinDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4227ed extends AbstractC4233ej {

    /* JADX INFO: renamed from: a */
    public ByteArrayOutputStream f8917a;

    public C4227ed(AbstractC4233ej abstractC4233ej) {
        super(abstractC4233ej);
        this.f8917a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: a */
    public final byte[] mo6547a(byte[] bArr) {
        byte[] byteArray = this.f8917a.toByteArray();
        try {
            this.f8917a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f8917a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: b */
    public final void mo6548b(byte[] bArr) {
        try {
            this.f8917a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
