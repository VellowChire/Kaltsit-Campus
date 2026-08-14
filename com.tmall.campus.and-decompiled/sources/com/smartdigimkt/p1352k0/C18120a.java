package com.smartdigimkt.p1352k0;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.k0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18120a extends AbstractC18122c {

    /* JADX INFO: renamed from: P0 */
    public final long f67158P0;

    /* JADX INFO: renamed from: Q0 */
    public final ArrayList f67159Q0;

    /* JADX INFO: renamed from: R0 */
    public final ArrayList f67160R0;

    public C18120a(int i, long j) {
        super(i);
        this.f67158P0 = j;
        this.f67159Q0 = new ArrayList();
        this.f67160R0 = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public final C18120a m77209b(int i) {
        int size = this.f67160R0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C18120a c18120a = (C18120a) this.f67160R0.get(i2);
            if (c18120a.f67254a == i) {
                return c18120a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C18121b m77210c(int i) {
        int size = this.f67159Q0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C18121b c18121b = (C18121b) this.f67159Q0.get(i2);
            if (c18121b.f67254a == i) {
                return c18121b;
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.p1352k0.AbstractC18122c
    public final String toString() {
        return AbstractC18122c.m77211a(this.f67254a) + " leaves: " + Arrays.toString(this.f67159Q0.toArray()) + " containers: " + Arrays.toString(this.f67160R0.toArray());
    }
}
