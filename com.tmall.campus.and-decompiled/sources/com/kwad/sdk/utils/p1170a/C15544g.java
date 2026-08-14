package com.kwad.sdk.utils.p1170a;

import com.kwad.sdk.utils.p1170a.C15540c;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.g */
/* JADX INFO: loaded from: classes5.dex */
final class C15544g implements C15540c.b<Set<String>> {
    static final C15544g bsE = new C15544g();

    @Override // com.kwad.sdk.utils.p1170a.C15540c.b
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Set<String> mo70764f(byte[] bArr, int i, int i2) {
        return m70778g(bArr, i, i2);
    }

    @Override // com.kwad.sdk.utils.p1170a.C15540c.b
    /* JADX INFO: renamed from: u */
    public final /* synthetic */ byte[] mo70765u(Set<String> set) {
        return m70777e(set);
    }

    private C15544g() {
    }

    @Override // com.kwad.sdk.utils.p1170a.C15540c.b
    /* JADX INFO: renamed from: XD */
    public final String mo70763XD() {
        return "StringSet";
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m70777e(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iM70682gh = 0;
        int i = 0;
        for (String str : set) {
            if (str == null) {
                iM70682gh += 5;
                iArr[i] = -1;
            } else {
                int iM70686iu = C15539b.m70686iu(str);
                strArr[i] = str;
                iArr[i] = iM70686iu;
                iM70682gh += C15539b.m70682gh(iM70686iu) + iM70686iu;
            }
            i++;
        }
        C15539b c15539b = new C15539b(iM70682gh);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            c15539b.m70697gg(i3);
            if (i3 >= 0) {
                c15539b.m70700it(strArr[i2]);
            }
        }
        return c15539b.brM;
    }

    /* JADX INFO: renamed from: g */
    private static Set<String> m70778g(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            C15539b c15539b = new C15539b(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = c15539b.position;
                if (i3 >= i4) {
                    break;
                }
                linkedHashSet.add(c15539b.getString(c15539b.m70692Xj()));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
