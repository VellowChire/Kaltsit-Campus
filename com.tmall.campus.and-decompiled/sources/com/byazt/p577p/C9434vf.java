package com.byazt.p577p;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.p.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, 16})
public class C9434vf implements InterfaceC9430g {

    /* JADX INFO: renamed from: a */
    public C9429dt f42080a;

    /* JADX INFO: renamed from: dt */
    public C9435w f42081dt;

    /* JADX INFO: renamed from: fo */
    public int f42082fo;

    /* JADX INFO: renamed from: g */
    public int f42083g;

    /* JADX INFO: renamed from: h */
    public int f42084h;

    /* JADX INFO: renamed from: i */
    public int[] f42085i;

    /* JADX INFO: renamed from: ju */
    public int f42086ju;

    /* JADX INFO: renamed from: l */
    public int[] f42087l;

    /* JADX INFO: renamed from: lg */
    public int f42088lg;

    /* JADX INFO: renamed from: mj */
    public boolean f42089mj;

    /* JADX INFO: renamed from: t */
    public boolean f42090t = false;

    /* JADX INFO: renamed from: w */
    public vf f42091w = new vf();

    /* JADX INFO: renamed from: y */
    public int f42092y;

    /* JADX INFO: renamed from: z */
    public int f42093z;

    @Override // com.byazt.p577p.InterfaceC9432mj
    /* JADX INFO: renamed from: w */
    public int mo45058w() {
        return -1;
    }

    public C9434vf() {
        m45060mj();
    }

    /* JADX INFO: renamed from: vf */
    public void m45069vf(InputStream inputStream) {
        m45068vf();
        if (inputStream != null) {
            this.f42080a = new C9429dt(inputStream, false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45068vf() {
        if (this.f42090t) {
            this.f42090t = false;
            this.f42080a.m45046vf();
            this.f42080a = null;
            this.f42081dt = null;
            this.f42085i = null;
            this.f42091w.m45075vf();
            m45060mj();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m45062a() throws IOException, C9436y {
        if (this.f42080a == null) {
            throw new C9436y("Parser is not opened.", this, null);
        }
        try {
            m45061y();
            return this.f42092y;
        } catch (IOException e) {
            m45068vf();
            throw e;
        }
    }

    @Override // com.byazt.p577p.InterfaceC9432mj
    /* JADX INFO: renamed from: t */
    public int mo45057t() {
        return this.f42083g;
    }

    @Override // com.byazt.p577p.InterfaceC9432mj
    /* JADX INFO: renamed from: dt */
    public String mo45056dt() {
        return "XML line #" + mo45057t();
    }

    /* JADX INFO: renamed from: i */
    public int m45065i() {
        if (this.f42092y != 2) {
            return -1;
        }
        return this.f42087l.length / 5;
    }

    /* JADX INFO: renamed from: vf */
    public String m45067vf(int i) {
        int i2 = this.f42087l[m45059i(i) + 1];
        return i2 == -1 ? "" : this.f42081dt.m45080vf(i2);
    }

    /* JADX INFO: renamed from: a */
    public int m45063a(int i) {
        return this.f42087l[m45059i(i) + 3];
    }

    /* JADX INFO: renamed from: t */
    public int m45066t(int i) {
        return this.f42087l[m45059i(i) + 4];
    }

    /* JADX INFO: renamed from: dt */
    public String m45064dt(int i) {
        int iM45059i = m45059i(i);
        int[] iArr = this.f42087l;
        if (iArr[iM45059i + 3] == 3) {
            return this.f42081dt.m45080vf(iArr[iM45059i + 2]);
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    private final int m45059i(int i) {
        if (this.f42092y != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.f42087l.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    /* JADX INFO: renamed from: mj */
    private final void m45060mj() {
        this.f42092y = -1;
        this.f42083g = -1;
        this.f42082fo = -1;
        this.f42093z = -1;
        this.f42087l = null;
        this.f42086ju = -1;
        this.f42084h = -1;
        this.f42088lg = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0180, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r5 + ").");
     */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m45061y() throws IOException {
        if (this.f42081dt == null) {
            C9428a.m45040vf(this.f42080a, 524291);
            this.f42080a.m45043t();
            this.f42081dt = C9435w.m45079vf(this.f42080a);
            this.f42091w.m45073i();
            this.f42090t = true;
        }
        int i = this.f42092y;
        if (i == 1) {
            return;
        }
        m45060mj();
        while (true) {
            if (this.f42089mj) {
                this.f42089mj = false;
                this.f42091w.m45077w();
            }
            int i2 = 3;
            if (i == 3 && this.f42091w.m45072dt() == 1 && this.f42091w.m45071a() == 0) {
                this.f42092y = 1;
                return;
            }
            int iM45041a = i == 0 ? 1048834 : this.f42080a.m45041a();
            if (iM45041a == 524672) {
                int iM45041a2 = this.f42080a.m45041a();
                if (iM45041a2 < 8 || iM45041a2 % 4 != 0) {
                    break;
                } else {
                    this.f42085i = this.f42080a.m45042a((iM45041a2 / 4) - 2);
                }
            } else {
                if (iM45041a < 1048832 || iM45041a > 1048836) {
                    break;
                }
                if (iM45041a == 1048834 && i == -1) {
                    this.f42092y = 0;
                    return;
                }
                this.f42080a.m45043t();
                int iM45041a3 = this.f42080a.m45041a();
                this.f42080a.m45043t();
                if (iM45041a != 1048832 && iM45041a != 1048833) {
                    this.f42083g = iM45041a3;
                    if (iM45041a == 1048834) {
                        this.f42093z = this.f42080a.m45041a();
                        this.f42082fo = this.f42080a.m45041a();
                        this.f42080a.m45043t();
                        int iM45041a4 = this.f42080a.m45041a();
                        this.f42086ju = (iM45041a4 >>> 16) - 1;
                        int iM45041a5 = this.f42080a.m45041a();
                        this.f42088lg = (iM45041a5 >>> 16) - 1;
                        this.f42084h = (65535 & iM45041a5) - 1;
                        this.f42087l = this.f42080a.m45042a((iM45041a4 & 65535) * 5);
                        while (true) {
                            int[] iArr = this.f42087l;
                            if (i2 < iArr.length) {
                                iArr[i2] = iArr[i2] >>> 24;
                                i2 += 5;
                            } else {
                                this.f42091w.m45073i();
                                this.f42092y = 2;
                                return;
                            }
                        }
                    } else {
                        if (iM45041a == 1048835) {
                            this.f42093z = this.f42080a.m45041a();
                            this.f42082fo = this.f42080a.m45041a();
                            this.f42092y = 3;
                            this.f42089mj = true;
                            return;
                        }
                        if (iM45041a == 1048836) {
                            this.f42082fo = this.f42080a.m45041a();
                            this.f42080a.m45043t();
                            this.f42080a.m45043t();
                            this.f42092y = 4;
                            return;
                        }
                    }
                } else if (iM45041a == 1048832) {
                    this.f42091w.m45076vf(this.f42080a.m45041a(), this.f42080a.m45041a());
                } else {
                    this.f42080a.m45043t();
                    this.f42080a.m45043t();
                    this.f42091w.m45074t();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.p.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 751, 303})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f42094a;

        /* JADX INFO: renamed from: t */
        public int f42095t;

        /* JADX INFO: renamed from: vf */
        public int[] f42096vf = new int[32];

        /* JADX INFO: renamed from: vf */
        public final void m45075vf() {
            this.f42094a = 0;
            this.f42095t = 0;
        }

        /* JADX INFO: renamed from: a */
        public final int m45071a() {
            int i = this.f42094a;
            if (i == 0) {
                return 0;
            }
            return this.f42096vf[i - 1];
        }

        /* JADX INFO: renamed from: vf */
        public final void m45076vf(int i, int i2) {
            if (this.f42095t == 0) {
                m45073i();
            }
            m45070vf(2);
            int i3 = this.f42094a;
            int i4 = i3 - 1;
            int[] iArr = this.f42096vf;
            int i5 = iArr[i4];
            int i6 = (i3 - 2) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i3] = i2;
            iArr[i3 + 1] = i7;
            this.f42094a = i3 + 2;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m45074t() {
            int[] iArr;
            int i;
            int i2 = this.f42094a;
            if (i2 == 0 || (i = (iArr = this.f42096vf)[i2 - 1]) == 0) {
                return false;
            }
            int i3 = i - 1;
            int i4 = i2 - 3;
            iArr[i4] = i3;
            iArr[i4 - ((i3 * 2) + 1)] = i3;
            this.f42094a = i2 - 2;
            return true;
        }

        /* JADX INFO: renamed from: dt */
        public final int m45072dt() {
            return this.f42095t;
        }

        /* JADX INFO: renamed from: i */
        public final void m45073i() {
            m45070vf(2);
            int i = this.f42094a;
            int[] iArr = this.f42096vf;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f42094a = i + 2;
            this.f42095t++;
        }

        /* JADX INFO: renamed from: w */
        public final void m45077w() {
            int i = this.f42094a;
            if (i != 0) {
                int i2 = this.f42096vf[i - 1] * 2;
                if ((i - 2) - i2 != 0) {
                    this.f42094a = i - (i2 + 2);
                    this.f42095t--;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m45070vf(int i) {
            int[] iArr = this.f42096vf;
            int length = iArr.length;
            int i2 = this.f42094a;
            int i3 = length - i2;
            if (i3 <= i) {
                int[] iArr2 = new int[(iArr.length + i3) * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i2);
                this.f42096vf = iArr2;
            }
        }
    }
}
