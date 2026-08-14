package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.bfn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 63})
public class C7179a {

    /* JADX INFO: renamed from: cz */
    public int f29977cz;

    /* JADX INFO: renamed from: fo */
    public C7185mj f29979fo;

    /* JADX INFO: renamed from: g */
    public final byte[] f29980g;

    /* JADX INFO: renamed from: h */
    public boolean f29981h;

    /* JADX INFO: renamed from: l */
    public int[] f29984l;

    /* JADX INFO: renamed from: lg */
    public int f29985lg;

    /* JADX INFO: renamed from: qa */
    public int[] f29987qa;

    /* JADX INFO: renamed from: y */
    public final InterfaceC7189y f29991y;

    /* JADX INFO: renamed from: vf */
    public HashMap<Integer, Integer> f29989vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public boolean f29976a = false;

    /* JADX INFO: renamed from: z */
    public boolean f29992z = false;

    /* JADX INFO: renamed from: ju */
    public final vf f29983ju = new vf();

    /* JADX INFO: renamed from: t */
    public int f29988t = 0;

    /* JADX INFO: renamed from: dt */
    public int f29978dt = 1;

    /* JADX INFO: renamed from: i */
    public int f29982i = 2;

    /* JADX INFO: renamed from: w */
    public int f29990w = 3;

    /* JADX INFO: renamed from: mj */
    public int f29986mj = 4;

    public C7179a(byte[] bArr, InterfaceC7189y interfaceC7189y) {
        this.f29991y = interfaceC7189y;
        this.f29980g = bArr;
        m29417dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m29423vf(InputStream inputStream) {
        m29422vf();
        if (inputStream != null) {
            this.f29979fo = new C7185mj(new C7182g(new C7183i(inputStream)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29422vf() {
        if (this.f29992z) {
            this.f29992z = false;
            this.f29979fo = null;
            this.f29984l = null;
            this.f29983ju.m29429vf();
            m29417dt();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m29419a() throws IOException {
        if (this.f29979fo == null) {
            throw new RuntimeException("Parser is not opened.");
        }
        try {
            m29418i();
            return this.f29985lg;
        } catch (IOException e) {
            m29422vf();
            throw e;
        }
    }

    /* JADX INFO: renamed from: t */
    public int m29421t() throws IOException {
        return m29419a();
    }

    /* JADX INFO: renamed from: a */
    public void m29420a(InputStream inputStream) {
        m29423vf(inputStream);
    }

    /* JADX INFO: renamed from: com.byazt.bfn.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1112, 108})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f29993a;

        /* JADX INFO: renamed from: t */
        public int f29994t;

        /* JADX INFO: renamed from: vf */
        public int[] f29995vf = new int[32];

        /* JADX INFO: renamed from: vf */
        public void m29429vf() {
            this.f29993a = 0;
            this.f29994t = 0;
        }

        /* JADX INFO: renamed from: a */
        public int m29425a() {
            int i = this.f29993a;
            if (i == 0) {
                return 0;
            }
            return this.f29995vf[i - 1];
        }

        /* JADX INFO: renamed from: vf */
        public void m29430vf(int i, int i2) {
            if (this.f29994t == 0) {
                m29427i();
            }
            m29424vf(2);
            int i3 = this.f29993a;
            int i4 = i3 - 1;
            int[] iArr = this.f29995vf;
            int i5 = iArr[i4];
            int i6 = (i3 - 2) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i3] = i2;
            iArr[i3 + 1] = i7;
            this.f29993a = i3 + 2;
        }

        /* JADX INFO: renamed from: t */
        public boolean m29428t() {
            int[] iArr;
            int i;
            int i2 = this.f29993a;
            if (i2 == 0 || (i = (iArr = this.f29995vf)[i2 - 1]) == 0) {
                return false;
            }
            int i3 = i - 1;
            int i4 = i2 - 3;
            iArr[i4] = i3;
            iArr[i4 - ((i3 * 2) + 1)] = i3;
            this.f29993a = i2 - 2;
            return true;
        }

        /* JADX INFO: renamed from: dt */
        public int m29426dt() {
            return this.f29994t;
        }

        /* JADX INFO: renamed from: i */
        public void m29427i() {
            m29424vf(2);
            int i = this.f29993a;
            int[] iArr = this.f29995vf;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f29993a = i + 2;
            this.f29994t++;
        }

        /* JADX INFO: renamed from: w */
        public void m29431w() {
            int i = this.f29993a;
            if (i == 0) {
                return;
            }
            int i2 = this.f29995vf[i - 1] * 2;
            if ((i - 2) - i2 == 0) {
                return;
            }
            this.f29993a = i - (i2 + 2);
            this.f29994t--;
        }

        /* JADX INFO: renamed from: vf */
        private void m29424vf(int i) {
            int[] iArr = this.f29995vf;
            int length = iArr.length;
            int i2 = this.f29993a;
            int i3 = length - i2;
            if (i3 > i) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f29995vf = iArr2;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m29417dt() {
        this.f29985lg = -1;
        this.f29987qa = null;
        this.f29977cz = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e5, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0213, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m29418i() throws IOException {
        int[] iArr;
        if (!this.f29992z) {
            this.f29979fo.m29449vf(524291, 524289);
            this.f29979fo.m29447vf();
            C7184l.m29445vf(this.f29979fo);
            this.f29983ju.m29427i();
            this.f29992z = true;
        }
        int i = this.f29985lg;
        if (i == this.f29978dt) {
            return;
        }
        m29417dt();
        while (true) {
            int i2 = 0;
            if (this.f29981h) {
                this.f29981h = false;
                this.f29983ju.m29431w();
            }
            if (i == this.f29990w && this.f29983ju.m29426dt() == 1 && this.f29983ju.m29425a() == 0) {
                this.f29985lg = this.f29978dt;
                return;
            }
            int i3 = i == this.f29988t ? 1048834 : this.f29979fo.readInt();
            if (i3 == 524672) {
                this.f29989vf.clear();
                int i4 = this.f29979fo.readInt();
                if (i4 < 8 || i4 % 4 != 0) {
                    break;
                }
                int iM29474vf = C7190z.m29474vf(this.f29979fo);
                this.f29984l = this.f29979fo.m29451vf((i4 / 4) - 2);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    int[] iArr2 = this.f29984l;
                    if (i2 >= iArr2.length) {
                        break;
                    }
                    int iM29475vf = C7190z.m29475vf(this.f29980g, iArr2[i2], (i2 * 4) + iM29474vf, this.f29991y);
                    if (iM29475vf >= 2130706432) {
                        this.f29989vf.put(Integer.valueOf(i2), Integer.valueOf(iM29475vf));
                        arrayList.add(Integer.valueOf(iM29475vf));
                    }
                    i2++;
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
                if (!arrayList.equals(arrayList2)) {
                    this.f29976a = true;
                }
            } else {
                if (i3 < 1048832 || i3 > 1048836) {
                    break;
                }
                if (i3 == 1048834 && i == -1) {
                    this.f29985lg = this.f29988t;
                    return;
                }
                this.f29979fo.m29447vf();
                this.f29979fo.readInt();
                this.f29979fo.m29447vf();
                if (i3 == 1048832 || i3 == 1048833) {
                    if (i3 == 1048832) {
                        this.f29983ju.m29430vf(this.f29979fo.readInt(), this.f29979fo.readInt());
                    } else {
                        this.f29979fo.m29447vf();
                        this.f29979fo.m29447vf();
                        this.f29983ju.m29428t();
                    }
                } else {
                    if (i3 == 1048834) {
                        this.f29979fo.readInt();
                        this.f29979fo.readInt();
                        this.f29979fo.m29447vf();
                        int i5 = this.f29979fo.readInt() & 65535;
                        this.f29977cz = (65535 & this.f29979fo.readInt()) - 1;
                        int iM29474vf2 = C7190z.m29474vf(this.f29979fo);
                        int i6 = i5 * 5;
                        this.f29987qa = this.f29979fo.m29451vf(i6);
                        int i7 = 3;
                        while (true) {
                            iArr = this.f29987qa;
                            if (i7 >= iArr.length) {
                                break;
                            }
                            iArr[i7] = iArr[i7] >>> 24;
                            i7 += 5;
                        }
                        if (iArr.length != i6) {
                            throw new RuntimeException();
                        }
                        boolean z = false;
                        while (i2 < i5) {
                            int i8 = i2 * 5;
                            if (this.f29989vf.containsKey(Integer.valueOf(this.f29987qa[i8 + 1]))) {
                                z = true;
                            }
                            int[] iArr3 = this.f29987qa;
                            int i9 = iArr3[i8 + 3];
                            if (i9 == 1 || i9 == 2) {
                                int i10 = i8 + 4;
                                C7190z.m29475vf(this.f29980g, iArr3[i10], (i10 * 4) + iM29474vf2, this.f29991y);
                            }
                            i2++;
                        }
                        if (z && this.f29976a) {
                            C7190z.m29476vf(iM29474vf2, this.f29980g, this.f29987qa, i5, this.f29989vf);
                        }
                        this.f29983ju.m29427i();
                        this.f29985lg = this.f29982i;
                        return;
                    }
                    if (i3 == 1048835) {
                        this.f29979fo.readInt();
                        this.f29979fo.readInt();
                        this.f29985lg = this.f29990w;
                        this.f29981h = true;
                        return;
                    }
                    if (i3 == 1048836) {
                        this.f29979fo.readInt();
                        this.f29979fo.m29447vf();
                        this.f29979fo.m29447vf();
                        this.f29985lg = this.f29986mj;
                        return;
                    }
                }
            }
        }
    }
}
