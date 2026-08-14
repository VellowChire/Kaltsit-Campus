package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.f */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23259f {
    protected volatile int cachedSize = -1;

    public static final <T extends AbstractC23259f> T mergeFrom(T t, byte[] bArr) {
        return (T) mergeFrom(t, bArr, 0, bArr.length);
    }

    public static final <T extends AbstractC23259f> T mergeFrom(T t, byte[] bArr, int i, int i2) throws C23257d {
        try {
            C23254a c23254aM79652a = C23254a.m79652a(bArr, i, i2);
            t.mergeFrom(c23254aM79652a);
            c23254aM79652a.m79657a(0);
            return t;
        } catch (C23257d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final boolean messageNanoEquals(AbstractC23259f abstractC23259f, AbstractC23259f abstractC23259f2) {
        int serializedSize;
        if (abstractC23259f == abstractC23259f2) {
            return true;
        }
        if (abstractC23259f == null || abstractC23259f2 == null || abstractC23259f.getClass() != abstractC23259f2.getClass() || abstractC23259f2.getSerializedSize() != (serializedSize = abstractC23259f.getSerializedSize())) {
            return false;
        }
        byte[] bArr = new byte[serializedSize];
        byte[] bArr2 = new byte[serializedSize];
        toByteArray(abstractC23259f, bArr, 0, serializedSize);
        toByteArray(abstractC23259f2, bArr2, 0, serializedSize);
        return Arrays.equals(bArr, bArr2);
    }

    public static final void toByteArray(AbstractC23259f abstractC23259f, byte[] bArr, int i, int i2) {
        try {
            C23255b c23255bM79710a = C23255b.m79710a(bArr, i, i2);
            abstractC23259f.writeTo(c23255bM79710a);
            c23255bM79710a.m79738a();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static final byte[] toByteArray(AbstractC23259f abstractC23259f) {
        int serializedSize = abstractC23259f.getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(abstractC23259f, bArr, 0, serializedSize);
        return bArr;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AbstractC23259f m87497clone() {
        return (AbstractC23259f) super.clone();
    }

    public int computeSerializedSize() {
        return 0;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getSerializedSize() {
        int iComputeSerializedSize = computeSerializedSize();
        this.cachedSize = iComputeSerializedSize;
        return iComputeSerializedSize;
    }

    public abstract AbstractC23259f mergeFrom(C23254a c23254a);

    public String toString() {
        return C23260g.m79799a(this);
    }

    public void writeTo(C23255b c23255b) {
    }
}
