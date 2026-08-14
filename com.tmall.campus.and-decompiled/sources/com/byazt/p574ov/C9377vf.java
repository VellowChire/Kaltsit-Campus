package com.byazt.p574ov;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.ov.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 206, 16})
public class C9377vf {

    /* JADX INFO: renamed from: g */
    public int[] f41564g;

    /* JADX INFO: renamed from: mj */
    public boolean f41567mj;

    /* JADX INFO: renamed from: w */
    public int f41570w;

    /* JADX INFO: renamed from: y */
    public C9373a f41571y;

    /* JADX INFO: renamed from: z */
    public C9378w f41572z;

    /* JADX INFO: renamed from: fo */
    public boolean f41563fo = false;

    /* JADX INFO: renamed from: l */
    public final C9376t f41566l = new C9376t();

    /* JADX INFO: renamed from: vf */
    public int f41569vf = 0;

    /* JADX INFO: renamed from: a */
    public int f41561a = 1;

    /* JADX INFO: renamed from: t */
    public int f41568t = 2;

    /* JADX INFO: renamed from: dt */
    public int f41562dt = 3;

    /* JADX INFO: renamed from: i */
    public int f41565i = 4;

    public C9377vf() {
        m44304dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m44314vf(InputStream inputStream) {
        m44313vf();
        if (inputStream != null) {
            this.f41571y = new C9373a(inputStream);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44313vf() {
        if (this.f41563fo) {
            this.f41563fo = false;
            this.f41571y.m44290vf();
            this.f41572z = null;
            this.f41571y = null;
            this.f41566l.m44301vf();
            m44304dt();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m44307a() throws IOException {
        try {
            if (this.f41571y != null) {
                m44306i();
                return this.f41570w;
            }
            throw new IOException("Parser is not opened.");
        } catch (IOException e) {
            m44313vf();
            throw e;
        }
    }

    /* JADX INFO: renamed from: t */
    public int m44310t() {
        if (this.f41570w != 2) {
            return -1;
        }
        return this.f41564g.length / 5;
    }

    /* JADX INFO: renamed from: vf */
    public String m44312vf(int i) {
        int i2 = this.f41564g[m44305i(i) + 1];
        return i2 == -1 ? "" : this.f41572z.m44317vf(i2);
    }

    /* JADX INFO: renamed from: a */
    public int m44308a(int i) {
        return this.f41564g[m44305i(i) + 3];
    }

    /* JADX INFO: renamed from: t */
    public int m44311t(int i) {
        return this.f41564g[m44305i(i) + 4];
    }

    /* JADX INFO: renamed from: dt */
    public String m44309dt(int i) {
        int iM44305i = m44305i(i);
        int[] iArr = this.f41564g;
        if (iArr[iM44305i + 3] == 3) {
            return this.f41572z.m44317vf(iArr[iM44305i + 2]);
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    private int m44305i(int i) {
        if (this.f41570w != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.f41564g.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    /* JADX INFO: renamed from: dt */
    private void m44304dt() {
        this.f41564g = null;
        this.f41570w = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016b, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m44306i() throws IOException {
        if (this.f41572z == null) {
            this.f41571y.m44288a(524291);
            this.f41571y.m44289t();
            this.f41572z = C9378w.m44316vf(this.f41571y);
            this.f41566l.m44299i();
            this.f41563fo = true;
        }
        int i = this.f41570w;
        if (i == this.f41561a) {
            return;
        }
        m44304dt();
        while (true) {
            if (this.f41567mj) {
                this.f41567mj = false;
                this.f41566l.m44303w();
            }
            if (i == this.f41562dt && this.f41566l.m44298dt() == 1 && this.f41566l.m44297a() == 0) {
                this.f41570w = this.f41561a;
                return;
            }
            int iM44287a = i == this.f41569vf ? 1048834 : this.f41571y.m44287a();
            if (iM44287a == 524672) {
                int iM44287a2 = this.f41571y.m44287a();
                if (iM44287a2 < 8 || iM44287a2 % 4 != 0) {
                    break;
                } else {
                    this.f41571y.m44292vf((iM44287a2 / 4) - 2);
                }
            } else {
                if (iM44287a < 1048832 || iM44287a > 1048836) {
                    break;
                }
                if (iM44287a == 1048834 && i == -1) {
                    this.f41570w = this.f41569vf;
                    return;
                }
                this.f41571y.m44289t();
                this.f41571y.m44287a();
                this.f41571y.m44289t();
                if (iM44287a == 1048832 || iM44287a == 1048833) {
                    if (iM44287a == 1048832) {
                        this.f41566l.m44302vf(this.f41571y.m44287a(), this.f41571y.m44287a());
                    } else {
                        this.f41571y.m44289t();
                        this.f41571y.m44289t();
                        this.f41566l.m44300t();
                    }
                } else if (iM44287a == 1048834) {
                    this.f41571y.m44287a();
                    this.f41571y.m44287a();
                    this.f41571y.m44289t();
                    int iM44287a3 = this.f41571y.m44287a() & 65535;
                    this.f41571y.m44287a();
                    this.f41564g = this.f41571y.m44292vf(iM44287a3 * 5);
                    int i2 = 3;
                    while (true) {
                        int[] iArr = this.f41564g;
                        if (i2 < iArr.length) {
                            iArr[i2] = iArr[i2] >>> 24;
                            i2 += 5;
                        } else {
                            this.f41566l.m44299i();
                            this.f41570w = this.f41568t;
                            return;
                        }
                    }
                } else {
                    if (iM44287a == 1048835) {
                        this.f41571y.m44287a();
                        this.f41571y.m44287a();
                        this.f41570w = this.f41562dt;
                        this.f41567mj = true;
                        return;
                    }
                    if (iM44287a == 1048836) {
                        this.f41571y.m44287a();
                        this.f41571y.m44289t();
                        this.f41571y.m44289t();
                        this.f41570w = this.f41565i;
                        return;
                    }
                }
            }
        }
    }
}
