package com.anythink.core.common.p164n.p179c;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5049o extends AbstractList<C5040f> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    final C5040f[] f16630a;

    /* JADX INFO: renamed from: b */
    final int[] f16631b;

    private C5049o(C5040f[] c5040fArr, int[] iArr) {
        this.f16630a = c5040fArr;
        this.f16631b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a3, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5049o m13245a(C5040f... c5040fArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(c5040fArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(-1);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.set(Collections.binarySearch(arrayList, c5040fArr[i2]), Integer.valueOf(i2));
        }
        if (((C5040f) arrayList.get(0)).mo13199j() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            C5040f c5040f = (C5040f) arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = i4;
            while (i5 < arrayList.size()) {
                C5040f c5040f2 = (C5040f) arrayList.get(i5);
                if (c5040f2.m13192c(c5040f)) {
                    if (c5040f2.mo13199j() == c5040f.mo13199j()) {
                        throw new IllegalArgumentException("duplicate option: ".concat(String.valueOf(c5040f2)));
                    }
                    if (((Integer) arrayList2.get(i5)).intValue() > ((Integer) arrayList2.get(i3)).intValue()) {
                        arrayList.remove(i5);
                        arrayList2.remove(i5);
                    } else {
                        i5++;
                    }
                }
            }
            i3 = i4;
        }
        C5037c c5037c = new C5037c();
        m13246a(0L, c5037c, 0, arrayList, 0, arrayList.size(), arrayList2);
        int iM13243a = m13243a(c5037c);
        int[] iArr = new int[iM13243a];
        for (int i6 = 0; i6 < iM13243a; i6++) {
            iArr[i6] = c5037c.mo13127m();
        }
        if (!c5037c.mo13111g()) {
            throw new AssertionError();
        }
        return new C5049o((C5040f[]) c5040fArr.clone(), iArr);
    }

    /* JADX INFO: renamed from: a */
    private static void m13246a(long j, C5037c c5037c, int i, List<C5040f> list, int i2, int i3, List<Integer> list2) {
        int iIntValue;
        int i4;
        int i5;
        int i6;
        int i7;
        C5037c c5037c2;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (list.get(i8).mo13199j() < i) {
                throw new AssertionError();
            }
        }
        C5040f c5040f = list.get(i2);
        C5040f c5040f2 = list.get(i3 - 1);
        if (i == c5040f.mo13199j()) {
            int i9 = i2 + 1;
            i4 = i9;
            iIntValue = list2.get(i2).intValue();
            c5040f = list.get(i9);
        } else {
            iIntValue = -1;
            i4 = i2;
        }
        if (c5040f.mo13187b(i) != c5040f2.mo13187b(i)) {
            int i10 = 1;
            for (int i11 = i4 + 1; i11 < i3; i11++) {
                if (list.get(i11 - 1).mo13187b(i) != list.get(i11).mo13187b(i)) {
                    i10++;
                }
            }
            long jM13243a = j + ((long) m13243a(c5037c)) + 2 + ((long) (i10 * 2));
            c5037c.mo13115i(i10);
            c5037c.mo13115i(iIntValue);
            for (int i12 = i4; i12 < i3; i12++) {
                byte bMo13187b = list.get(i12).mo13187b(i);
                if (i12 == i4 || bMo13187b != list.get(i12 - 1).mo13187b(i)) {
                    c5037c.mo13115i(bMo13187b & 255);
                }
            }
            C5037c c5037c3 = new C5037c();
            int i13 = i4;
            while (i13 < i3) {
                byte bMo13187b2 = list.get(i13).mo13187b(i);
                int i14 = i13 + 1;
                int i15 = i14;
                while (true) {
                    if (i15 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bMo13187b2 != list.get(i15).mo13187b(i)) {
                            i6 = i15;
                            break;
                        }
                        i15++;
                    }
                }
                if (i14 == i6 && i + 1 == list.get(i13).mo13199j()) {
                    c5037c.mo13115i(list2.get(i13).intValue());
                    i7 = i6;
                    c5037c2 = c5037c3;
                } else {
                    c5037c.mo13115i((int) ((((long) m13243a(c5037c3)) + jM13243a) * (-1)));
                    i7 = i6;
                    c5037c2 = c5037c3;
                    m13246a(jM13243a, c5037c3, i + 1, list, i13, i6, list2);
                }
                c5037c3 = c5037c2;
                i13 = i7;
            }
            C5037c c5037c4 = c5037c3;
            c5037c.mo11955a(c5037c4, c5037c4.f16580c);
            return;
        }
        int iMin = Math.min(c5040f.mo13199j(), c5040f2.mo13199j());
        int i16 = 0;
        for (int i17 = i; i17 < iMin && c5040f.mo13187b(i17) == c5040f2.mo13187b(i17); i17++) {
            i16++;
        }
        long jM13243a2 = 1 + j + ((long) m13243a(c5037c)) + 2 + ((long) i16);
        c5037c.mo13115i(-i16);
        c5037c.mo13115i(iIntValue);
        int i18 = i;
        while (true) {
            i5 = i + i16;
            if (i18 >= i5) {
                break;
            }
            c5037c.mo13115i(c5040f.mo13187b(i18) & 255);
            i18++;
        }
        if (i4 + 1 == i3) {
            if (i5 != list.get(i4).mo13199j()) {
                throw new AssertionError();
            }
            c5037c.mo13115i(list2.get(i4).intValue());
        } else {
            C5037c c5037c5 = new C5037c();
            c5037c.mo13115i((int) ((((long) m13243a(c5037c5)) + jM13243a2) * (-1)));
            m13246a(jM13243a2, c5037c5, i5, list, i4, i3, list2);
            c5037c.mo11955a(c5037c5, c5037c5.f16580c);
        }
    }

    /* JADX INFO: renamed from: a */
    private C5040f m13244a(int i) {
        return this.f16630a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16630a.length;
    }

    /* JADX INFO: renamed from: a */
    private static int m13243a(C5037c c5037c) {
        return (int) (c5037c.f16580c / 4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.f16630a[i];
    }
}
