package com.kwad.sdk.pngencrypt;

import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C15511j extends DeflatedChunksSet {
    protected final C15506e bjO;
    protected byte[] bkI;
    protected byte[] bkJ;
    protected final C15512k bkK;
    final C15517p bkL;
    protected int[] bkM;

    public C15511j(String str, boolean z, C15512k c15512k, C15506e c15506e) {
        this(str, z, c15512k, c15506e, null, null);
    }

    private C15511j(String str, boolean z, C15512k c15512k, C15506e c15506e, Inflater inflater, byte[] bArr) {
        super(str, z, (c15506e != null ? c15506e.m70574Tb() : c15512k.bkW) + 1, c15512k.bkW + 1, null, null);
        this.bkM = new int[5];
        this.bkK = c15512k;
        this.bjO = c15506e;
        this.bkL = new C15517p(c15512k, c15506e);
    }

    /* JADX INFO: renamed from: Tc */
    private void m70575Tc() {
        m70577fo(this.bkL.bls);
    }

    /* JADX INFO: renamed from: fo */
    private void m70577fo(int i) {
        byte[] bArr = this.bkI;
        if (bArr == null || bArr.length < this.bkh.length) {
            byte[] bArr2 = this.bkh;
            this.bkI = new byte[bArr2.length];
            this.bkJ = new byte[bArr2.length];
        }
        if (this.bkL.blp == 0) {
            Arrays.fill(this.bkI, (byte) 0);
        }
        byte[] bArr3 = this.bkI;
        this.bkI = this.bkJ;
        this.bkJ = bArr3;
        byte b = this.bkh[0];
        if (!FilterType.isValidStandard(b)) {
            throw new PngjException("Filter type " + ((int) b) + " invalid");
        }
        FilterType byVal = FilterType.getByVal(b);
        int[] iArr = this.bkM;
        iArr[b] = iArr[b] + 1;
        this.bkI[0] = this.bkh[0];
        int i2 = AnonymousClass1.bkN[byVal.ordinal()];
        if (i2 == 1) {
            m70579fq(i);
            return;
        }
        if (i2 == 2) {
            m70581fs(i);
            return;
        }
        if (i2 == 3) {
            m70582ft(i);
            return;
        }
        if (i2 == 4) {
            m70578fp(i);
        } else {
            if (i2 == 5) {
                m70580fr(i);
                return;
            }
            throw new PngjException("Filter type " + ((int) b) + " not implemented");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.j$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] bkN;

        static {
            int[] iArr = new int[FilterType.values().length];
            bkN = iArr;
            try {
                iArr[FilterType.FILTER_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                bkN[FilterType.FILTER_SUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                bkN[FilterType.FILTER_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                bkN[FilterType.FILTER_AVERAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                bkN[FilterType.FILTER_PAETH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: fp */
    private void m70578fp(int i) {
        int i2 = 1;
        int i3 = 1 - this.bkK.bkV;
        while (i2 <= i) {
            this.bkI[i2] = (byte) (this.bkh[i2] + (((i3 > 0 ? this.bkI[i3] & 255 : 0) + (this.bkJ[i2] & 255)) / 2));
            i2++;
            i3++;
        }
    }

    /* JADX INFO: renamed from: fq */
    private void m70579fq(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.bkI[i2] = this.bkh[i2];
        }
    }

    /* JADX INFO: renamed from: fr */
    private void m70580fr(int i) {
        int i2 = 1;
        int i3 = 1 - this.bkK.bkV;
        while (i2 <= i) {
            int i4 = 0;
            int i5 = i3 > 0 ? this.bkI[i3] & 255 : 0;
            if (i3 > 0) {
                i4 = this.bkJ[i3] & 255;
            }
            this.bkI[i2] = (byte) (this.bkh[i2] + C15515n.m70587d(i5, this.bkJ[i2] & 255, i4));
            i2++;
            i3++;
        }
    }

    /* JADX INFO: renamed from: fs */
    private void m70581fs(int i) {
        int i2;
        int i3 = 1;
        while (true) {
            i2 = this.bkK.bkV;
            if (i3 > i2) {
                break;
            }
            this.bkI[i3] = this.bkh[i3];
            i3++;
        }
        int i4 = i2 + 1;
        int i5 = 1;
        while (i4 <= i) {
            byte[] bArr = this.bkI;
            bArr[i4] = (byte) (this.bkh[i4] + bArr[i5]);
            i4++;
            i5++;
        }
    }

    /* JADX INFO: renamed from: ft */
    private void m70582ft(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.bkI[i2] = (byte) (this.bkh[i2] + this.bkJ[i2]);
        }
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    /* JADX INFO: renamed from: SR */
    public final void mo70473SR() {
        super.mo70473SR();
        this.bkL.update(m70475ST());
        m70575Tc();
        C15517p c15517p = this.bkL;
        c15517p.m70603h(this.bkI, c15517p.bls + 1);
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    /* JADX INFO: renamed from: SS */
    public final int mo70474SS() {
        return m70576Td();
    }

    /* JADX INFO: renamed from: Td */
    private int m70576Td() {
        int iM70574Tb;
        C15506e c15506e = this.bjO;
        int i = 0;
        if (c15506e == null) {
            int iM70475ST = m70475ST();
            C15512k c15512k = this.bkK;
            if (iM70475ST < c15512k.bkv - 1) {
                iM70574Tb = c15512k.bkW;
                i = iM70574Tb + 1;
            }
        } else if (c15506e.m70568SU()) {
            iM70574Tb = this.bjO.m70574Tb();
            i = iM70574Tb + 1;
        }
        if (!this.bjR) {
            m70478fk(i);
        }
        return i;
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final void close() {
        super.close();
        this.bkI = null;
        this.bkJ = null;
    }
}
