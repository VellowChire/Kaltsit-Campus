package com.anythink.core.common.p164n.p179c;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.u */
/* JADX INFO: loaded from: classes2.dex */
final class C5055u extends C5040f {

    /* JADX INFO: renamed from: f */
    final transient byte[][] f16658f;

    /* JADX INFO: renamed from: g */
    final transient int[] f16659g;

    public C5055u(C5037c c5037c, int i) {
        super(null);
        C5059y.m13265a(c5037c.f16580c, 0L, i);
        C5053s c5053s = c5037c.f16579b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = c5053s.f16650e;
            int i6 = c5053s.f16649d;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                c5053s = c5053s.f16653h;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f16658f = new byte[i4][];
        this.f16659g = new int[i4 * 2];
        C5053s c5053s2 = c5037c.f16579b;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f16658f;
            bArr[i7] = c5053s2.f16648c;
            int i8 = c5053s2.f16650e;
            int i9 = c5053s2.f16649d;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f16659g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            c5053s2.f16651f = true;
            i7++;
            c5053s2 = c5053s2.f16653h;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final String mo13181a() {
        return m13257n().mo13181a();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final String mo13182a(Charset charset) {
        return m13257n().mo13182a(charset);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: b */
    public final String mo13190b() {
        return m13257n().mo13190b();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: g */
    public final String mo13196g() {
        return m13257n().mo13196g();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: h */
    public final C5040f mo13197h() {
        return m13257n().mo13197h();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: i */
    public final C5040f mo13198i() {
        return m13257n().mo13198i();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: c */
    public final C5040f mo13191c() {
        return m13257n().mo13191c();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: d */
    public final C5040f mo13193d() {
        return m13257n().mo13193d();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: e */
    public final C5040f mo13194e() {
        return m13257n().mo13194e();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final C5040f mo13180a(C5040f c5040f) {
        return m13257n().mo13180a(c5040f);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: b */
    public final C5040f mo13189b(C5040f c5040f) {
        return m13257n().mo13189b(c5040f);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: f */
    public final String mo13195f() {
        return m13257n().mo13195f();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final C5040f mo13178a(int i) {
        return m13257n().mo13178a(i);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final C5040f mo13179a(int i, int i2) {
        return m13257n().mo13179a(i, i2);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: b */
    public final byte mo13187b(int i) {
        C5059y.m13265a(this.f16659g[this.f16658f.length - 1], i, 1L);
        int iM13256c = m13256c(i);
        int i2 = iM13256c == 0 ? 0 : this.f16659g[iM13256c - 1];
        int[] iArr = this.f16659g;
        byte[][] bArr = this.f16658f;
        return bArr[iM13256c][(i - i2) + iArr[bArr.length + iM13256c]];
    }

    /* JADX INFO: renamed from: c */
    private int m13256c(int i) {
        int iBinarySearch = Arrays.binarySearch(this.f16659g, 0, this.f16658f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: j */
    public final int mo13199j() {
        return this.f16659g[this.f16658f.length - 1];
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: k */
    public final byte[] mo13200k() {
        int[] iArr = this.f16659g;
        byte[][] bArr = this.f16658f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f16659g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f16658f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: m */
    public final ByteBuffer mo13202m() {
        return ByteBuffer.wrap(mo13200k()).asReadOnlyBuffer();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final void mo13184a(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.f16658f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f16659g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            outputStream.write(this.f16658f[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final void mo13183a(C5037c c5037c) {
        int length = this.f16658f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f16659g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            C5053s c5053s = new C5053s(this.f16658f[i], i3, (i3 + i4) - i2, true, false);
            C5053s c5053s2 = c5037c.f16579b;
            if (c5053s2 == null) {
                c5053s.f16654i = c5053s;
                c5053s.f16653h = c5053s;
                c5037c.f16579b = c5053s;
            } else {
                c5053s2.f16654i.m13249a(c5053s);
            }
            i++;
            i2 = i4;
        }
        c5037c.f16580c += (long) i2;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final boolean mo13185a(int i, C5040f c5040f, int i2, int i3) {
        if (i < 0 || i > mo13199j() - i3) {
            return false;
        }
        int iM13256c = m13256c(i);
        while (i3 > 0) {
            int i4 = iM13256c == 0 ? 0 : this.f16659g[iM13256c - 1];
            int iMin = Math.min(i3, ((this.f16659g[iM13256c] - i4) + i4) - i);
            int[] iArr = this.f16659g;
            byte[][] bArr = this.f16658f;
            if (!c5040f.mo13186a(i2, bArr[iM13256c], (i - i4) + iArr[bArr.length + iM13256c], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM13256c++;
        }
        return true;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final boolean mo13186a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mo13199j() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iM13256c = m13256c(i);
        while (i3 > 0) {
            int i4 = iM13256c == 0 ? 0 : this.f16659g[iM13256c - 1];
            int iMin = Math.min(i3, ((this.f16659g[iM13256c] - i4) + i4) - i);
            int[] iArr = this.f16659g;
            byte[][] bArr2 = this.f16658f;
            if (!C5059y.m13267a(bArr2[iM13256c], (i - i4) + iArr[bArr2.length + iM13256c], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iM13256c++;
        }
        return true;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: a */
    public final int mo13177a(byte[] bArr, int i) {
        return m13257n().mo13177a(bArr, i);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: b */
    public final int mo13188b(byte[] bArr, int i) {
        return m13257n().mo13188b(bArr, i);
    }

    /* JADX INFO: renamed from: n */
    private C5040f m13257n() {
        return new C5040f(mo13200k());
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    /* JADX INFO: renamed from: l */
    public final byte[] mo13201l() {
        return mo13200k();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5040f) {
            C5040f c5040f = (C5040f) obj;
            if (c5040f.mo13199j() == mo13199j() && mo13185a(0, c5040f, 0, mo13199j())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    public final int hashCode() {
        int i = this.f16594d;
        if (i != 0) {
            return i;
        }
        int length = this.f16658f.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f16658f[i2];
            int[] iArr = this.f16659g;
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
        this.f16594d = i3;
        return i3;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5040f
    public final String toString() {
        return m13257n().toString();
    }

    /* JADX INFO: renamed from: o */
    private Object m13258o() {
        return m13257n();
    }
}
