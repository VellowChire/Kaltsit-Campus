package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: renamed from: com.xiaomi.push.e */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24266e {
    /* JADX INFO: renamed from: a */
    public abstract int mo84462a();

    /* JADX INFO: renamed from: a */
    public abstract AbstractC24266e mo84464a(C24190b c24190b);

    /* JADX INFO: renamed from: a */
    public AbstractC24266e m84671a(byte[] bArr) {
        return m84672a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC24266e m84672a(byte[] bArr, int i, int i2) throws C24241d {
        try {
            C24190b c24190bM84108a = C24190b.m84108a(bArr, i, i2);
            mo84464a(c24190bM84108a);
            c24190bM84108a.m84116a(0);
            return this;
        } catch (C24241d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84468a(C24217c c24217c);

    /* JADX INFO: renamed from: a */
    public void m84673a(byte[] bArr, int i, int i2) {
        try {
            C24217c c24217cM84249a = C24217c.m84249a(bArr, i, i2);
            mo84468a(c24217cM84249a);
            c24217cM84249a.m84274b();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84674a(C24190b c24190b, int i) {
        return c24190b.m84119a(i);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m84675a() {
        int iMo84470b = mo84470b();
        byte[] bArr = new byte[iMo84470b];
        m84673a(bArr, 0, iMo84470b);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo84470b();
}
