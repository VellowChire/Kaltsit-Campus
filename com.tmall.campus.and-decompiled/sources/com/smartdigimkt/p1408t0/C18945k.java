package com.smartdigimkt.p1408t0;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.t0.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18945k {

    /* JADX INFO: renamed from: a */
    public final int f69993a;

    /* JADX INFO: renamed from: b */
    public final C18942h[] f69994b;

    /* JADX INFO: renamed from: c */
    public int f69995c;

    public C18945k(C18942h... c18942hArr) {
        this.f69994b = c18942hArr;
        this.f69993a = c18942hArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18945k.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f69994b, ((C18945k) obj).f69994b);
    }

    public final int hashCode() {
        if (this.f69995c == 0) {
            this.f69995c = Arrays.hashCode(this.f69994b) + 527;
        }
        return this.f69995c;
    }
}
