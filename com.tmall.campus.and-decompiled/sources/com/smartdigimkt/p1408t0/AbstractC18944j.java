package com.smartdigimkt.p1408t0;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.smartdigimkt.p1315e0.AbstractC17743a;
import com.smartdigimkt.p1315e0.C17754f0;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1395r0.C18551i0;
import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.t0.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18944j extends AbstractC18946l {
    /* JADX WARN: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02e1 A[PHI: r16 r17 r18
  0x02e1: PHI (r16v12 int[]) = (r16v13 int[]), (r16v15 int[]), (r16v15 int[]), (r16v15 int[]) binds: [B:128:0x0258, B:179:0x02ca, B:176:0x02c3, B:174:0x02c0] A[DONT_GENERATE, DONT_INLINE]
  0x02e1: PHI (r17v13 int) = (r17v14 int), (r17v15 int), (r17v16 int), (r17v16 int) binds: [B:128:0x0258, B:179:0x02ca, B:176:0x02c3, B:174:0x02c0] A[DONT_GENERATE, DONT_INLINE]
  0x02e1: PHI (r18v8 java.util.ArrayList) = (r18v9 java.util.ArrayList), (r18v11 java.util.ArrayList), (r18v13 java.util.ArrayList), (r18v13 java.util.ArrayList) binds: [B:128:0x0258, B:179:0x02ca, B:176:0x02c3, B:174:0x02c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x05a3 A[EDGE_INSN: B:467:0x05a3->B:363:0x05a3 BREAK  A[LOOP:24: B:375:0x05c2->B:380:0x05d3]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018d  */
    @Override // com.smartdigimkt.p1408t0.AbstractC18946l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18947m mo77875a(AbstractC17743a[] abstractC17743aArr, C18555k0 c18555k0) {
        int i;
        boolean z;
        boolean z2;
        C18942h c18942h;
        boolean z3;
        C18555k0 c18555k02;
        int[][] iArr;
        C18551i0 c18551i0;
        int i2;
        int[][] iArr2;
        int i3;
        C18942h[] c18942hArr;
        int i4;
        int[][][] iArr3;
        int[] iArr4;
        C18943i c18943i;
        int i5;
        C18942h[] c18942hArr2;
        int i6;
        int[] iArr5;
        ArrayList arrayList;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        C18942h[] c18942hArr3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Point point;
        int i19;
        int[] iArr6;
        int[] iArr7 = new int[abstractC17743aArr.length + 1];
        int length = abstractC17743aArr.length + 1;
        C18551i0[][] c18551i0Arr = new C18551i0[length][];
        int[][][] iArr8 = new int[abstractC17743aArr.length + 1][][];
        for (int i20 = 0; i20 < length; i20++) {
            int i21 = c18555k0.f68496a;
            c18551i0Arr[i20] = new C18551i0[i21];
            iArr8[i20] = new int[i21][];
        }
        int length2 = abstractC17743aArr.length;
        int[] iArr9 = new int[length2];
        for (int i22 = 0; i22 < length2; i22++) {
            iArr9[i22] = abstractC17743aArr[i22].mo76645j();
        }
        for (int i23 = 0; i23 < c18555k0.f68496a; i23++) {
            C18551i0 c18551i02 = c18555k0.f68497b[i23];
            int length3 = abstractC17743aArr.length;
            int i24 = 0;
            int i25 = 0;
            while (true) {
                if (i24 >= abstractC17743aArr.length) {
                    break;
                }
                AbstractC17743a abstractC17743a = abstractC17743aArr[i24];
                for (int i26 = 0; i26 < c18551i02.f68478a; i26++) {
                    int iMo76632a = abstractC17743a.mo76632a(c18551i02.f68479b[i26]) & 7;
                    if (iMo76632a > i25) {
                        if (iMo76632a == 4) {
                            length3 = i24;
                            break;
                        }
                        i25 = iMo76632a;
                        length3 = i24;
                    }
                }
                i24++;
            }
            if (length3 == abstractC17743aArr.length) {
                iArr6 = new int[c18551i02.f68478a];
            } else {
                AbstractC17743a abstractC17743a2 = abstractC17743aArr[length3];
                int[] iArr10 = new int[c18551i02.f68478a];
                for (int i27 = 0; i27 < c18551i02.f68478a; i27++) {
                    iArr10[i27] = abstractC17743a2.mo76632a(c18551i02.f68479b[i27]);
                }
                iArr6 = iArr10;
            }
            int i28 = iArr7[length3];
            c18551i0Arr[length3][i28] = c18551i02;
            iArr8[length3][i28] = iArr6;
            iArr7[length3] = i28 + 1;
        }
        C18555k0[] c18555k0Arr = new C18555k0[abstractC17743aArr.length];
        int[] iArr11 = new int[abstractC17743aArr.length];
        for (int i29 = 0; i29 < abstractC17743aArr.length; i29++) {
            int i30 = iArr7[i29];
            c18555k0Arr[i29] = new C18555k0((C18551i0[]) AbstractC19100t.m78044a(c18551i0Arr[i29], i30));
            iArr8[i29] = (int[][]) AbstractC19100t.m78044a(iArr8[i29], i30);
            iArr11[i29] = abstractC17743aArr[i29].f65639a;
        }
        new C18555k0((C18551i0[]) AbstractC19100t.m78044a(c18551i0Arr[abstractC17743aArr.length], iArr7[abstractC17743aArr.length]));
        C18943i c18943i2 = new C18943i(iArr11, c18555k0Arr);
        C18938d c18938d = (C18938d) ((C18941g) this).f69985a.get();
        int i31 = c18943i2.f69990a;
        C18942h[] c18942hArr4 = new C18942h[i31];
        int i32 = 0;
        boolean z5 = false;
        while (i32 < i31) {
            if (2 == c18943i2.f69991b[i32]) {
                if (z5) {
                    i3 = i31;
                    c18942hArr = c18942hArr4;
                    i4 = i32;
                    iArr3 = iArr8;
                    iArr4 = iArr9;
                } else {
                    C18555k0 c18555k03 = c18943i2.f69992c[i32];
                    int[][] iArr12 = iArr8[i32];
                    int i33 = iArr9[i32];
                    boolean z6 = c18938d.f69977n;
                    C18551i0 c18551i03 = null;
                    int i34 = 0;
                    int i35 = 0;
                    int i36 = 0;
                    int i37 = -1;
                    int i38 = -1;
                    while (i34 < c18555k03.f68496a) {
                        C18551i0 c18551i04 = c18555k03.f68497b[i34];
                        int i39 = c18938d.f69974k;
                        int i40 = c18938d.f69975l;
                        boolean z7 = c18938d.f69976m;
                        C18555k0 c18555k04 = c18555k03;
                        int[] iArr13 = iArr9;
                        ArrayList arrayList2 = new ArrayList(c18551i04.f68478a);
                        int[][][] iArr14 = iArr8;
                        for (int i41 = 0; i41 < c18551i04.f68478a; i41++) {
                            arrayList2.add(Integer.valueOf(i41));
                        }
                        int i42 = Integer.MAX_VALUE;
                        if (i39 == Integer.MAX_VALUE || i40 == Integer.MAX_VALUE) {
                            c18943i = c18943i2;
                            i5 = i31;
                            c18942hArr2 = c18942hArr4;
                            i6 = i32;
                        } else {
                            i5 = i31;
                            int i43 = 0;
                            while (i43 < c18551i04.f68478a) {
                                C17775s c17775s = c18551i04.f68479b[i43];
                                C18943i c18943i3 = c18943i2;
                                int i44 = c17775s.f65793k;
                                if (i44 > 0) {
                                    c18942hArr3 = c18942hArr4;
                                    int i45 = c17775s.f65794l;
                                    if (i45 > 0) {
                                        z4 = z7;
                                        if (z7) {
                                            i15 = i39;
                                            if ((i44 > i45) != (i39 > i40)) {
                                                i18 = i40;
                                                i16 = i18;
                                                i17 = i15;
                                            }
                                            i14 = i32;
                                            if (i44 * i17 < i45 * i18) {
                                                int i46 = AbstractC19100t.f70365a;
                                                point = new Point(i18, ((r5 + i44) - 1) / i44);
                                            } else {
                                                int i47 = AbstractC19100t.f70365a;
                                                point = new Point(((r12 + i45) - 1) / i45, i17);
                                            }
                                            i19 = c17775s.f65793k;
                                            int i48 = c17775s.f65794l;
                                            int i49 = i19 * i48;
                                            if (i19 < ((int) (point.x * 0.98f)) && i48 >= ((int) (point.y * 0.98f)) && i49 < i42) {
                                                i42 = i49;
                                            }
                                            i43++;
                                            c18943i2 = c18943i3;
                                            c18942hArr4 = c18942hArr3;
                                            z7 = z4;
                                            i39 = i15;
                                            i40 = i16;
                                            i32 = i14;
                                        } else {
                                            i15 = i39;
                                        }
                                        i17 = i40;
                                        i16 = i17;
                                        i18 = i15;
                                        i14 = i32;
                                        if (i44 * i17 < i45 * i18) {
                                        }
                                        i19 = c17775s.f65793k;
                                        int i482 = c17775s.f65794l;
                                        int i492 = i19 * i482;
                                        if (i19 < ((int) (point.x * 0.98f))) {
                                        }
                                        i43++;
                                        c18943i2 = c18943i3;
                                        c18942hArr4 = c18942hArr3;
                                        z7 = z4;
                                        i39 = i15;
                                        i40 = i16;
                                        i32 = i14;
                                    } else {
                                        z4 = z7;
                                    }
                                } else {
                                    z4 = z7;
                                    c18942hArr3 = c18942hArr4;
                                }
                                i14 = i32;
                                i15 = i39;
                                i16 = i40;
                                i43++;
                                c18943i2 = c18943i3;
                                c18942hArr4 = c18942hArr3;
                                z7 = z4;
                                i39 = i15;
                                i40 = i16;
                                i32 = i14;
                            }
                            c18943i = c18943i2;
                            c18942hArr2 = c18942hArr4;
                            i6 = i32;
                            if (i42 != Integer.MAX_VALUE) {
                                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                    C17775s c17775s2 = c18551i04.f68479b[((Integer) arrayList2.get(size)).intValue()];
                                    int i50 = c17775s2.f65793k;
                                    int i51 = (i50 == -1 || (i13 = c17775s2.f65794l) == -1) ? -1 : i50 * i13;
                                    if (i51 == -1 || i51 > i42) {
                                        arrayList2.remove(size);
                                    }
                                }
                            }
                        }
                        int[] iArr15 = iArr12[i34];
                        int i52 = i36;
                        int i53 = i37;
                        int i54 = i38;
                        int i55 = 0;
                        while (i55 < c18551i04.f68478a) {
                            if (C18941g.m77873a(iArr15[i55], c18938d.f69980q)) {
                                C17775s c17775s3 = c18551i04.f68479b[i55];
                                boolean z8 = arrayList2.contains(Integer.valueOf(i55)) && ((i10 = c17775s3.f65793k) == -1 || i10 <= c18938d.f69970g) && (((i11 = c17775s3.f65794l) == -1 || i11 <= c18938d.f69971h) && ((i12 = c17775s3.f65784b) == -1 || i12 <= c18938d.f69972i));
                                if (z8 || c18938d.f69973j) {
                                    int i56 = z8 ? 2 : 1;
                                    iArr5 = iArr15;
                                    boolean zM77873a = C18941g.m77873a(iArr15[i55], false);
                                    if (zM77873a) {
                                        i56 += 1000;
                                    }
                                    boolean z9 = i56 > i52;
                                    if (i56 == i52) {
                                        if (c18938d.f69977n) {
                                            int i57 = c17775s3.f65784b;
                                            if (i57 != -1 ? i53 != -1 && i57 - i53 < 0 : i53 != -1) {
                                                arrayList = arrayList2;
                                            }
                                        } else {
                                            i7 = i52;
                                            int i58 = -1;
                                            int i59 = c17775s3.f65793k;
                                            arrayList = arrayList2;
                                            int i60 = (i59 == -1 || (i9 = c17775s3.f65794l) == -1) ? -1 : i59 * i9;
                                            if (i60 != i54) {
                                                if (i60 != -1) {
                                                    i58 = i54 == -1 ? 1 : i60 - i54;
                                                } else if (i54 == -1) {
                                                    i58 = 0;
                                                }
                                                if (zM77873a || !z8 ? i58 >= 0 : i58 <= 0) {
                                                }
                                            } else {
                                                int i61 = c17775s3.f65784b;
                                                if (i61 == -1) {
                                                    if (i53 == -1) {
                                                    }
                                                } else if (i53 != -1) {
                                                    i58 = i61 - i53;
                                                }
                                                i52 = zM77873a ? i7 : i7;
                                            }
                                        }
                                        int i62 = c17775s3.f65784b;
                                        int i63 = c17775s3.f65793k;
                                        i53 = i62;
                                        i35 = i55;
                                        i54 = (i63 != -1 || (i8 = c17775s3.f65794l) == -1) ? -1 : i63 * i8;
                                        i52 = i56;
                                        c18551i03 = c18551i04;
                                    } else {
                                        i7 = i52;
                                        arrayList = arrayList2;
                                        if (z9) {
                                            int i622 = c17775s3.f65784b;
                                            int i632 = c17775s3.f65793k;
                                            if (i632 != -1) {
                                                i53 = i622;
                                                i35 = i55;
                                                i54 = (i632 != -1 || (i8 = c17775s3.f65794l) == -1) ? -1 : i632 * i8;
                                                i52 = i56;
                                                c18551i03 = c18551i04;
                                            }
                                        }
                                    }
                                } else {
                                    iArr5 = iArr15;
                                }
                                i7 = i52;
                                arrayList = arrayList2;
                            }
                            i55++;
                            iArr15 = iArr5;
                            arrayList2 = arrayList;
                        }
                        i34++;
                        i38 = i54;
                        i36 = i52;
                        c18555k03 = c18555k04;
                        iArr9 = iArr13;
                        iArr8 = iArr14;
                        i31 = i5;
                        c18943i2 = c18943i;
                        i32 = i6;
                        i37 = i53;
                        c18942hArr4 = c18942hArr2;
                    }
                    C18943i c18943i4 = c18943i2;
                    i3 = i31;
                    c18942hArr = c18942hArr4;
                    i4 = i32;
                    iArr3 = iArr8;
                    iArr4 = iArr9;
                    C18942h c18942h2 = c18551i03 == null ? null : new C18942h(c18551i03, i35);
                    c18942hArr[i4] = c18942h2;
                    c18943i2 = c18943i4;
                    z5 = c18942h2 != null;
                }
                int i64 = c18943i2.f69992c[i4].f68496a;
            } else {
                i3 = i31;
                c18942hArr = c18942hArr4;
                i4 = i32;
                iArr3 = iArr8;
                iArr4 = iArr9;
            }
            i32 = i4 + 1;
            iArr9 = iArr4;
            iArr8 = iArr3;
            i31 = i3;
            c18942hArr4 = c18942hArr;
        }
        C18942h[] c18942hArr5 = c18942hArr4;
        int[][][] iArr16 = iArr8;
        int[] iArr17 = iArr9;
        int i65 = i31;
        boolean z10 = false;
        boolean z11 = false;
        for (int i66 = 0; i66 < i65; i66++) {
            int i67 = c18943i2.f69991b[i66];
            if (i67 != 1) {
                if (i67 == 2) {
                    z11 = z11;
                } else {
                    if (i67 != 3) {
                        C18555k0 c18555k05 = c18943i2.f69992c[i66];
                        int[][] iArr18 = iArr16[i66];
                        C18551i0 c18551i05 = null;
                        int i68 = 0;
                        int i69 = 0;
                        for (int i70 = 0; i70 < c18555k05.f68496a; i70++) {
                            C18551i0 c18551i06 = c18555k05.f68497b[i70];
                            int[] iArr19 = iArr18[i70];
                            int i71 = 0;
                            while (i71 < c18551i06.f68478a) {
                                C18555k0 c18555k06 = c18555k05;
                                if (C18941g.m77873a(iArr19[i71], c18938d.f69980q)) {
                                    int i72 = (c18551i06.f68479b[i71].f65806x & 1) != 0 ? 2 : 1;
                                    iArr2 = iArr18;
                                    if (C18941g.m77873a(iArr19[i71], false)) {
                                        i72 += 1000;
                                    }
                                    if (i72 > i69) {
                                        i69 = i72;
                                        c18551i05 = c18551i06;
                                        i68 = i71;
                                    }
                                } else {
                                    iArr2 = iArr18;
                                }
                                i71++;
                                c18555k05 = c18555k06;
                                iArr18 = iArr2;
                            }
                        }
                        c18942hArr5[i66] = c18551i05 == null ? null : new C18942h(c18551i05, i68);
                    } else if (!z11) {
                        C18555k0 c18555k07 = c18943i2.f69992c[i66];
                        int[][] iArr20 = iArr16[i66];
                        C18551i0 c18551i07 = null;
                        int i73 = 0;
                        int i74 = 0;
                        int i75 = 0;
                        while (i73 < c18555k07.f68496a) {
                            C18551i0 c18551i08 = c18555k07.f68497b[i73];
                            int[] iArr21 = iArr20[i73];
                            int i76 = i75;
                            int i77 = i74;
                            C18551i0 c18551i09 = c18551i07;
                            int i78 = 0;
                            while (i78 < c18551i08.f68478a) {
                                if (C18941g.m77873a(iArr21[i78], c18938d.f69980q)) {
                                    C17775s c17775s4 = c18551i08.f68479b[i78];
                                    c18555k02 = c18555k07;
                                    int i79 = (~c18938d.f69969f) & c17775s4.f65806x;
                                    boolean z12 = (i79 & 1) != 0;
                                    iArr = iArr20;
                                    boolean z13 = (i79 & 2) != 0;
                                    boolean zM77874a = C18941g.m77874a(c17775s4, c18938d.f69967d);
                                    c18551i0 = c18551i09;
                                    if (zM77874a || (c18938d.f69968e && (TextUtils.isEmpty(c17775s4.f65807y) || C18941g.m77874a(c17775s4, "und")))) {
                                        i2 = (z12 ? 8 : !z13 ? 6 : 4) + (zM77874a ? 1 : 0);
                                    } else if (z12) {
                                        i2 = 3;
                                    } else if (z13) {
                                        i2 = C18941g.m77874a(c17775s4, c18938d.f69966c) ? 2 : 1;
                                    }
                                    if (C18941g.m77873a(iArr21[i78], false)) {
                                        i2 += 1000;
                                    }
                                    if (i2 > i76) {
                                        i76 = i2;
                                        i77 = i78;
                                        c18551i09 = c18551i08;
                                    }
                                    i78++;
                                    c18555k07 = c18555k02;
                                    iArr20 = iArr;
                                } else {
                                    c18555k02 = c18555k07;
                                    iArr = iArr20;
                                    c18551i0 = c18551i09;
                                }
                                c18551i09 = c18551i0;
                                i78++;
                                c18555k07 = c18555k02;
                                iArr20 = iArr;
                            }
                            C18551i0 c18551i010 = c18551i09;
                            i73++;
                            i74 = i77;
                            i75 = i76;
                            c18551i07 = c18551i010;
                        }
                        C18942h c18942h3 = c18551i07 == null ? null : new C18942h(c18551i07, i74);
                        c18942hArr5[i66] = c18942h3;
                        z11 = c18942h3 != null;
                    }
                    z11 = z11;
                }
            } else if (!z10) {
                C18555k0 c18555k08 = c18943i2.f69992c[i66];
                int[][] iArr22 = iArr16[i66];
                int i80 = iArr17[i66];
                C18936b c18936b = null;
                int i81 = 0;
                int i82 = -1;
                int i83 = -1;
                while (i81 < c18555k08.f68496a) {
                    C18551i0 c18551i011 = c18555k08.f68497b[i81];
                    int[] iArr23 = iArr22[i81];
                    int i84 = i83;
                    int i85 = i82;
                    C18936b c18936b2 = c18936b;
                    int i86 = 0;
                    while (i86 < c18551i011.f68478a) {
                        if (C18941g.m77873a(iArr23[i86], c18938d.f69980q)) {
                            z3 = z11;
                            C18936b c18936b3 = new C18936b(c18551i011.f68479b[i86], c18938d, iArr23[i86]);
                            if (c18936b2 == null || c18936b3.compareTo(c18936b2) > 0) {
                                i84 = i86;
                                i85 = i81;
                                c18936b2 = c18936b3;
                            }
                        } else {
                            z3 = z11;
                        }
                        i86++;
                        z11 = z3;
                    }
                    i81++;
                    c18936b = c18936b2;
                    i82 = i85;
                    i83 = i84;
                }
                boolean z14 = z11;
                if (i82 == -1) {
                    c18942h = null;
                } else {
                    C18551i0 c18551i012 = c18555k08.f68497b[i82];
                    boolean z15 = c18938d.f69977n;
                    c18942h = new C18942h(c18551i012, i83);
                }
                c18942hArr5[i66] = c18942h;
                if (c18942h != null) {
                    z11 = z14;
                    z10 = true;
                } else {
                    z11 = z14;
                    z10 = false;
                }
            }
        }
        for (int i87 = 0; i87 < i65; i87++) {
            if (c18938d.f69965b.get(i87)) {
                c18942hArr5[i87] = null;
            } else {
                C18555k0 c18555k09 = c18943i2.f69992c[i87];
                Map map = (Map) c18938d.f69964a.get(i87);
                if (map != null && map.containsKey(c18555k09)) {
                    Map map2 = (Map) c18938d.f69964a.get(i87);
                    C18940f c18940f = map2 != null ? (C18940f) map2.get(c18555k09) : null;
                    if (c18940f == null) {
                        c18942hArr5[i87] = null;
                    } else {
                        if (c18940f.f69984c != 1) {
                            throw null;
                        }
                        c18942hArr5[i87] = new C18942h(c18555k09.f68497b[c18940f.f69982a], c18940f.f69983b[0]);
                    }
                }
            }
        }
        C17754f0[] c17754f0Arr = new C17754f0[i65];
        for (int i88 = 0; i88 < i65; i88++) {
            c17754f0Arr[i88] = (c18938d.f69965b.get(i88) || (c18943i2.f69991b[i88] != 5 && c18942hArr5[i88] == null)) ? null : C17754f0.f65676b;
        }
        int i89 = c18938d.f69981r;
        if (i89 != 0) {
            int i90 = -1;
            int i91 = -1;
            for (int i92 = 0; i92 < c18943i2.f69990a; i92++) {
                int i93 = c18943i2.f69991b[i92];
                C18942h c18942h4 = c18942hArr5[i92];
                if (i93 == 1 || i93 == 2) {
                    if (c18942h4 != null) {
                        int[][] iArr24 = iArr16[i92];
                        C18555k0 c18555k010 = c18943i2.f69992c[i92];
                        C18551i0 c18551i013 = c18942h4.f69986a;
                        int i94 = 0;
                        while (true) {
                            if (i94 >= c18555k010.f68496a) {
                                i94 = -1;
                                break;
                            }
                            if (c18555k010.f68497b[i94] == c18551i013) {
                                break;
                            }
                            i94++;
                        }
                        int i95 = 0;
                        while (true) {
                            int[] iArr25 = c18942h4.f69987b;
                            if (i95 >= iArr25.length) {
                                z = true;
                                if (i93 == 1) {
                                    i = -1;
                                    if (i90 != -1) {
                                        z2 = false;
                                        break;
                                    }
                                    i90 = i92;
                                } else {
                                    i = -1;
                                    if (i91 != -1) {
                                        z2 = false;
                                        break;
                                    }
                                    i91 = i92;
                                }
                            } else {
                                if ((iArr24[i94][iArr25[i95]] & 32) != 32) {
                                    break;
                                }
                                i95++;
                            }
                        }
                    }
                }
            }
            i = -1;
            z = true;
            z2 = true;
            if (z2 & ((i90 == i || i91 == i) ? false : z)) {
                C17754f0 c17754f0 = new C17754f0(i89);
                c17754f0Arr[i90] = c17754f0;
                c17754f0Arr[i91] = c17754f0;
            }
        }
        Pair pairCreate = Pair.create(c17754f0Arr, c18942hArr5);
        return new C18947m((C17754f0[]) pairCreate.first, (C18942h[]) pairCreate.second, c18943i2);
    }
}
