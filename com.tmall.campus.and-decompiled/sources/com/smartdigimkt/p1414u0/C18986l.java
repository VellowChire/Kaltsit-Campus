package com.smartdigimkt.p1414u0;

import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1437y.AbstractC19212g;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.u0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18986l implements InterfaceC18974b {

    /* JADX INFO: renamed from: b */
    public int f70095b;

    /* JADX INFO: renamed from: c */
    public int f70096c;

    /* JADX INFO: renamed from: d */
    public int f70097d = 0;

    /* JADX INFO: renamed from: e */
    public C18972a[] f70098e = new C18972a[100];

    /* JADX INFO: renamed from: a */
    public final C18972a[] f70094a = new C18972a[1];

    /* JADX INFO: renamed from: a */
    public final synchronized void m77895a(int i) {
        boolean z = i < this.f70095b;
        this.f70095b = i;
        if (z) {
            m77894a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77896a(C18972a[] c18972aArr) {
        try {
            int i = this.f70097d;
            int length = c18972aArr.length + i;
            C18972a[] c18972aArr2 = this.f70098e;
            if (length >= c18972aArr2.length) {
                this.f70098e = (C18972a[]) Arrays.copyOf(c18972aArr2, Math.max(c18972aArr2.length * 2, i + c18972aArr.length));
            }
            for (C18972a c18972a : c18972aArr) {
                byte[] bArr = c18972a.f70065a;
                if (bArr != null && bArr.length != 65536) {
                    StringBuilder sb = new StringBuilder("Unexpected allocation: ");
                    sb.append(System.identityHashCode(c18972a.f70065a));
                    sb.append(", ");
                    sb.append(System.identityHashCode(null));
                    sb.append(", ");
                    throw new IllegalArgumentException(AbstractC19212g.m78189a(sb, c18972a.f70065a.length, ", 65536"));
                }
                C18972a[] c18972aArr3 = this.f70098e;
                int i2 = this.f70097d;
                this.f70097d = i2 + 1;
                c18972aArr3[i2] = c18972a;
            }
            this.f70096c -= c18972aArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77894a() {
        int i = this.f70095b;
        int i2 = AbstractC19100t.f70365a;
        int iMax = Math.max(0, ((i + 65535) / 65536) - this.f70096c);
        int i3 = this.f70097d;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.f70098e, iMax, i3, (Object) null);
        this.f70097d = iMax;
    }
}
