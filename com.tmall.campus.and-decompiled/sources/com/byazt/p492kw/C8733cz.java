package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.kw.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public final class C8733cz extends C8749w {

    /* JADX INFO: renamed from: mj */
    public final transient int[] f38770mj;

    /* JADX INFO: renamed from: w */
    public final transient byte[][] f38771w;

    public C8733cz(C8746t c8746t, int i) {
        super(null);
        C8744ot.m40598vf(c8746t.f38803a, 0L, i);
        C8742lg c8742lg = c8746t.f38804vf;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = c8742lg.f38795t;
            int i6 = c8742lg.f38791a;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                c8742lg = c8742lg.f38797w;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f38771w = new byte[i4][];
        this.f38770mj = new int[i4 * 2];
        C8742lg c8742lg2 = c8746t.f38804vf;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f38771w;
            bArr[i7] = c8742lg2.f38796vf;
            int i8 = c8742lg2.f38795t;
            int i9 = c8742lg2.f38791a;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f38770mj;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            c8742lg2.f38792dt = true;
            i7++;
            c8742lg2 = c8742lg2.f38797w;
        }
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public String mo40526vf() {
        return m40518g().mo40526vf();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: a */
    public String mo40519a() {
        return m40518g().mo40519a();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: i */
    public String mo40521i() {
        return m40518g().mo40521i();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: w */
    public C8749w mo40530w() {
        return m40518g().mo40530w();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: t */
    public C8749w mo40523t() {
        return m40518g().mo40523t();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: dt */
    public C8749w mo40520dt() {
        return m40518g().mo40520dt();
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public C8749w mo40525vf(int i, int i2) {
        return m40518g().mo40525vf(i, i2);
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public byte mo40524vf(int i) {
        C8744ot.m40598vf(this.f38770mj[this.f38771w.length - 1], i, 1L);
        int iM40517a = m40517a(i);
        int i2 = iM40517a == 0 ? 0 : this.f38770mj[iM40517a - 1];
        int[] iArr = this.f38770mj;
        byte[][] bArr = this.f38771w;
        return bArr[iM40517a][(i - i2) + iArr[bArr.length + iM40517a]];
    }

    /* JADX INFO: renamed from: a */
    private int m40517a(int i) {
        int iBinarySearch = Arrays.binarySearch(this.f38770mj, 0, this.f38771w.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: mj */
    public int mo40522mj() {
        return this.f38770mj[this.f38771w.length - 1];
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: y */
    public byte[] mo40531y() {
        int[] iArr = this.f38770mj;
        byte[][] bArr = this.f38771w;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f38770mj;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f38771w[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public void mo40527vf(C8746t c8746t) {
        int length = this.f38771w.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f38770mj;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C8742lg c8742lg = new C8742lg(this.f38771w[i], i3, (i3 + i4) - i2, true, false);
            C8742lg c8742lg2 = c8746t.f38804vf;
            if (c8742lg2 == null) {
                c8742lg.f38794mj = c8742lg;
                c8742lg.f38797w = c8742lg;
                c8746t.f38804vf = c8742lg;
            } else {
                c8742lg2.f38794mj.m40593vf(c8742lg);
            }
            i++;
            i2 = i4;
        }
        c8746t.f38803a += (long) i2;
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public boolean mo40528vf(int i, C8749w c8749w, int i2, int i3) {
        if (i < 0 || i > mo40522mj() - i3) {
            return false;
        }
        int iM40517a = m40517a(i);
        while (i3 > 0) {
            int i4 = iM40517a == 0 ? 0 : this.f38770mj[iM40517a - 1];
            int iMin = Math.min(i3, ((this.f38770mj[iM40517a] - i4) + i4) - i);
            int[] iArr = this.f38770mj;
            byte[][] bArr = this.f38771w;
            if (!c8749w.mo40529vf(i2, bArr[iM40517a], (i - i4) + iArr[bArr.length + iM40517a], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM40517a++;
        }
        return true;
    }

    @Override // com.byazt.p492kw.C8749w
    /* JADX INFO: renamed from: vf */
    public boolean mo40529vf(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mo40522mj() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iM40517a = m40517a(i);
        while (i3 > 0) {
            int i4 = iM40517a == 0 ? 0 : this.f38770mj[iM40517a - 1];
            int iMin = Math.min(i3, ((this.f38770mj[iM40517a] - i4) + i4) - i);
            int[] iArr = this.f38770mj;
            byte[][] bArr2 = this.f38771w;
            if (!C8744ot.m40600vf(bArr2[iM40517a], (i - i4) + iArr[bArr2.length + iM40517a], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM40517a++;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private C8749w m40518g() {
        return new C8749w(mo40531y());
    }

    @Override // com.byazt.p492kw.C8749w
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8749w) {
            C8749w c8749w = (C8749w) obj;
            if (c8749w.mo40522mj() == mo40522mj() && mo40528vf(0, c8749w, 0, mo40522mj())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p492kw.C8749w
    public int hashCode() {
        int i = this.f38818dt;
        if (i != 0) {
            return i;
        }
        int length = this.f38771w.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f38771w[i2];
            int[] iArr = this.f38770mj;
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
        this.f38818dt = i3;
        return i3;
    }

    @Override // com.byazt.p492kw.C8749w
    public String toString() {
        return m40518g().toString();
    }
}
