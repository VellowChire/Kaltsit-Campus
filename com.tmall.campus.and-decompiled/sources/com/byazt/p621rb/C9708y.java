package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.rb.y */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9708y extends C9700dt {

    /* JADX INFO: renamed from: mj */
    public final transient byte[][] f43604mj;

    /* JADX INFO: renamed from: y */
    public final transient int[] f43605y;

    public C9708y(C9706vf c9706vf, int i) {
        super(null);
        C9701fo.m46535vf(c9706vf.f43595a, 0L, i);
        C9707w c9707w = c9706vf.f43596vf;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = c9707w.f43601t;
            int i6 = c9707w.f43597a;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                c9707w = c9707w.f43603w;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f43604mj = new byte[i4][];
        this.f43605y = new int[i4 * 2];
        C9707w c9707w2 = c9706vf.f43596vf;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f43604mj;
            bArr[i7] = c9707w2.f43602vf;
            int i8 = c9707w2.f43601t;
            int i9 = c9707w2.f43597a;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f43605y;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            c9707w2.f43598dt = true;
            i7++;
            c9707w2 = c9707w2.f43603w;
        }
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: vf */
    public String mo46521vf() {
        return m46562i().mo46521vf();
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: a */
    public String mo46515a() {
        return m46562i().mo46515a();
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: vf */
    public C9700dt mo46520vf(int i, int i2) {
        return m46562i().mo46520vf(i, i2);
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: vf */
    public byte mo46518vf(int i) {
        C9701fo.m46535vf(this.f43605y[this.f43604mj.length - 1], i, 1L);
        int iM46561a = m46561a(i);
        int i2 = iM46561a == 0 ? 0 : this.f43605y[iM46561a - 1];
        int[] iArr = this.f43605y;
        byte[][] bArr = this.f43604mj;
        return bArr[iM46561a][(i - i2) + iArr[bArr.length + iM46561a]];
    }

    /* JADX INFO: renamed from: a */
    private int m46561a(int i) {
        int iBinarySearch = Arrays.binarySearch(this.f43605y, 0, this.f43604mj.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: t */
    public int mo46517t() {
        return this.f43605y[this.f43604mj.length - 1];
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: dt */
    public byte[] mo46516dt() {
        int[] iArr = this.f43605y;
        byte[][] bArr = this.f43604mj;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f43605y;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f43604mj[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46522vf(int i, C9700dt c9700dt, int i2, int i3) {
        if (i < 0 || i > mo46517t() - i3) {
            return false;
        }
        int iM46561a = m46561a(i);
        while (i3 > 0) {
            int i4 = iM46561a == 0 ? 0 : this.f43605y[iM46561a - 1];
            int iMin = Math.min(i3, ((this.f43605y[iM46561a] - i4) + i4) - i);
            int[] iArr = this.f43605y;
            byte[][] bArr = this.f43604mj;
            if (!c9700dt.mo46523vf(i2, bArr[iM46561a], (i - i4) + iArr[bArr.length + iM46561a], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM46561a++;
        }
        return true;
    }

    @Override // com.byazt.p621rb.C9700dt
    /* JADX INFO: renamed from: vf */
    public boolean mo46523vf(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mo46517t() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iM46561a = m46561a(i);
        while (i3 > 0) {
            int i4 = iM46561a == 0 ? 0 : this.f43605y[iM46561a - 1];
            int iMin = Math.min(i3, ((this.f43605y[iM46561a] - i4) + i4) - i);
            int[] iArr = this.f43605y;
            byte[][] bArr2 = this.f43604mj;
            if (!C9701fo.m46537vf(bArr2[iM46561a], (i - i4) + iArr[bArr2.length + iM46561a], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM46561a++;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private C9700dt m46562i() {
        return new C9700dt(mo46516dt());
    }

    @Override // com.byazt.p621rb.C9700dt
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9700dt) {
            C9700dt c9700dt = (C9700dt) obj;
            if (c9700dt.mo46517t() == mo46517t() && mo46522vf(0, c9700dt, 0, mo46517t())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p621rb.C9700dt
    public int hashCode() {
        int i = this.f43588i;
        if (i != 0) {
            return i;
        }
        int length = this.f43604mj.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f43604mj[i2];
            int[] iArr = this.f43605y;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f43588i = i3;
        return i3;
    }

    @Override // com.byazt.p621rb.C9700dt
    public String toString() {
        return m46562i().toString();
    }
}
