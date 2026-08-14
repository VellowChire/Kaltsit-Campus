package com.p1574uc.webview.internal.setup.component;

import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.i */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23779i {

    /* JADX INFO: renamed from: a */
    final C23784n[] f74448a;

    /* JADX INFO: renamed from: b */
    final C23784n[] f74449b;

    /* JADX INFO: renamed from: c */
    final b f74450c = new b();

    /* JADX INFO: renamed from: d */
    private final C23784n[] f74451d;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.i$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        final String f74452a;

        /* JADX INFO: renamed from: b */
        final String f74453b;

        /* JADX INFO: renamed from: c */
        final String f74454c;

        public a(String str) {
            this(str, null, null);
        }

        public a(String str, String str2, String str3) {
            this.f74452a = str;
            this.f74453b = str2;
            this.f74454c = str3;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.i$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        C23784n f74455a;

        /* JADX INFO: renamed from: b */
        C23784n f74456b;

        public final String toString() {
            C23784n c23784n = this.f74455a;
            if (c23784n == null) {
                return "";
            }
            if (this.f74456b == null) {
                return c23784n.toString();
            }
            return "[" + this.f74455a + ", " + this.f74456b + "]";
        }
    }

    public C23779i(int i, InterfaceC23777g.a aVar) {
        int i2;
        int i3 = 1;
        int i4 = 0;
        if (i == 109 || i == 108) {
            C23784n[] c23784nArr = {C23784n.m81996f(100)};
            this.f74449b = c23784nArr;
            this.f74448a = c23784nArr;
            this.f74451d = new C23784n[0];
            return;
        }
        C23784n c23784nM81853a = C23771a.m81853a(aVar);
        int[] iArrM81991b = C23784n.m81991b();
        int[] iArrM81993c = C23784n.m81993c();
        int i5 = c23784nM81853a != null ? 1 : 0;
        int i6 = i5 + 2;
        C23784n[] c23784nArr2 = new C23784n[i5 + 4];
        this.f74449b = c23784nArr2;
        C23784n[] c23784nArr3 = new C23784n[i6];
        this.f74448a = c23784nArr3;
        this.f74451d = new C23784n[2];
        if (c23784nM81853a != null) {
            c23784nArr2[0] = c23784nM81853a;
            c23784nArr3[0] = c23784nM81853a;
            i2 = 1;
        } else {
            i2 = 0;
            i3 = 0;
        }
        int i7 = 0;
        while (i7 < 2) {
            C23784n c23784nM81996f = C23784n.m81996f(iArrM81991b[i7]);
            this.f74449b[i3] = c23784nM81996f;
            this.f74448a[i2] = c23784nM81996f;
            i7++;
            i2++;
            i3++;
        }
        int i8 = 0;
        while (i4 < 2) {
            C23784n c23784nM81996f2 = C23784n.m81996f(iArrM81993c[i4]);
            this.f74449b[i3] = c23784nM81996f2;
            this.f74451d[i8] = c23784nM81996f2;
            i4++;
            i8++;
            i3++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        int i = 0;
        if (C23774d.f74412a) {
            C23784n c23784n = this.f74450c.f74455a;
            if (c23784n != null) {
                sb.append(c23784n);
                if (this.f74450c.f74456b != null) {
                    sb.append(", ");
                    sb.append(this.f74450c.f74456b);
                }
            } else {
                C23784n[] c23784nArr = this.f74449b;
                int length = c23784nArr.length;
                while (i < length) {
                    sb.append(c23784nArr[i]);
                    sb.append(", ");
                    i++;
                }
                sb.setLength(sb.length() - 2);
            }
        } else {
            C23784n c23784n2 = this.f74450c.f74455a;
            if (c23784n2 != null) {
                sb.append(c23784n2.f74509a.f74527a);
                if (this.f74450c.f74456b != null) {
                    sb.append(", ");
                    sb.append(this.f74450c.f74456b.f74509a.f74527a);
                }
            } else {
                C23784n[] c23784nArr2 = this.f74449b;
                int length2 = c23784nArr2.length;
                while (i < length2) {
                    sb.append(c23784nArr2[i].f74509a.f74527a);
                    sb.append(", ");
                    i++;
                }
                sb.setLength(sb.length() - 2);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81932a() {
        return this.f74449b[0].f74510b;
    }

    /* JADX INFO: renamed from: a */
    public final C23784n m81931a(String str, boolean z) {
        C23776f c23776f;
        for (C23784n c23784n : this.f74448a) {
            if ((!z || c23784n.m82003e()) && (c23776f = c23784n.f74512d) != null && str.equals(c23776f.f74441j)) {
                return c23784n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81933a(C23784n c23784n, boolean z) {
        C23784n c23784nM81931a;
        for (C23784n c23784n2 : this.f74451d) {
            C23776f c23776f = c23784n2.f74512d;
            if (c23776f != null && c23784n.f74512d.f74438g.equals(c23776f.f74441j) && (c23784nM81931a = m81931a(c23784n2.f74512d.f74438g, z)) != null) {
                b bVar = this.f74450c;
                bVar.f74455a = c23784nM81931a;
                bVar.f74456b = c23784n2;
                return true;
            }
        }
        return false;
    }
}
