package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: renamed from: com.xiaomi.push.d */
/* JADX INFO: loaded from: classes8.dex */
public class C24241d extends IOException {
    public C24241d(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    public static C24241d m84396a() {
        return new C24241d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: b */
    public static C24241d m84397b() {
        return new C24241d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: c */
    public static C24241d m84398c() {
        return new C24241d("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C24241d m84399d() {
        return new C24241d("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: e */
    public static C24241d m84400e() {
        return new C24241d("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: f */
    public static C24241d m84401f() {
        return new C24241d("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: g */
    public static C24241d m84402g() {
        return new C24241d("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: h */
    public static C24241d m84403h() {
        return new C24241d("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }
}
