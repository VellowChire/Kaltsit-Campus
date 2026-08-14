package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import java.io.IOException;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23257d extends IOException {
    public C23257d(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    public static C23257d m79790a() {
        return new C23257d("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: b */
    public static C23257d m79791b() {
        return new C23257d("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: c */
    public static C23257d m79792c() {
        return new C23257d("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: d */
    public static C23257d m79793d() {
        return new C23257d("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static C23257d m79794e() {
        return new C23257d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static C23257d m79795f() {
        return new C23257d("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: g */
    public static C23257d m79796g() {
        return new C23257d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
