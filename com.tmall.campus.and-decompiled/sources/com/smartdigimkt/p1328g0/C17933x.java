package com.smartdigimkt.p1328g0;

import com.smartdigimkt.p1315e0.C17744a0;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.g0.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C17933x implements InterfaceC17932w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17909e[] f66411a;

    /* JADX INFO: renamed from: b */
    public final C17912f0 f66412b;

    /* JADX INFO: renamed from: c */
    public final C17916h0 f66413c;

    public C17933x(InterfaceC17909e... interfaceC17909eArr) {
        InterfaceC17909e[] interfaceC17909eArr2 = (InterfaceC17909e[]) Arrays.copyOf(interfaceC17909eArr, interfaceC17909eArr.length + 2);
        this.f66411a = interfaceC17909eArr2;
        C17912f0 c17912f0 = new C17912f0();
        this.f66412b = c17912f0;
        C17916h0 c17916h0 = new C17916h0();
        this.f66413c = c17916h0;
        interfaceC17909eArr2[interfaceC17909eArr.length] = c17912f0;
        interfaceC17909eArr2[interfaceC17909eArr.length + 1] = c17916h0;
    }

    /* JADX INFO: renamed from: a */
    public final C17744a0 m76919a(C17744a0 c17744a0) {
        C17912f0 c17912f0 = this.f66412b;
        c17912f0.f66292e = c17744a0.f65650c;
        c17912f0.flush();
        C17916h0 c17916h0 = this.f66413c;
        float f = c17744a0.f65648a;
        c17916h0.getClass();
        int i = AbstractC19100t.f70365a;
        float fMax = Math.max(0.1f, Math.min(f, 8.0f));
        if (c17916h0.f66333d != fMax) {
            c17916h0.f66333d = fMax;
            c17916h0.f66337h = null;
        }
        c17916h0.flush();
        C17916h0 c17916h02 = this.f66413c;
        float f2 = c17744a0.f65649b;
        c17916h02.getClass();
        float fMax2 = Math.max(0.1f, Math.min(f2, 8.0f));
        if (c17916h02.f66334e != fMax2) {
            c17916h02.f66334e = fMax2;
            c17916h02.f66337h = null;
        }
        c17916h02.flush();
        return new C17744a0(fMax, fMax2, c17744a0.f65650c);
    }
}
