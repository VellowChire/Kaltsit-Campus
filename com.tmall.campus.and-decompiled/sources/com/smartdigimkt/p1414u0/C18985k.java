package com.smartdigimkt.p1414u0;

import android.net.Uri;
import com.smartdigimkt.p1300c.AbstractC17571i;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.u0.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18985k {

    /* JADX INFO: renamed from: a */
    public final Uri f70090a;

    /* JADX INFO: renamed from: b */
    public final long f70091b;

    /* JADX INFO: renamed from: c */
    public final long f70092c;

    /* JADX INFO: renamed from: d */
    public final String f70093d;

    public C18985k(Uri uri, long j, String str) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        this.f70090a = uri;
        this.f70091b = j;
        this.f70092c = j;
        this.f70093d = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(this.f70090a);
        sb.append(", ");
        sb.append(Arrays.toString((byte[]) null));
        sb.append(", ");
        sb.append(this.f70091b);
        sb.append(", ");
        sb.append(this.f70092c);
        sb.append(", -1, ");
        return AbstractC17571i.m76523a(sb, this.f70093d, ", 0]");
    }
}
