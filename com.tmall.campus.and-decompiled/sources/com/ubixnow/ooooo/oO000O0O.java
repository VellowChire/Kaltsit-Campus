package com.ubixnow.ooooo;

import java.io.IOException;

/* JADX INFO: compiled from: InvalidProtocolBufferNanoException.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO000O0O extends IOException {
    private static final long OooO00o = -1616151763072450476L;

    public oO000O0O(String str) {
        super(str);
    }

    public static oO000O0O OooO00o() {
        return new oO000O0O("Protocol message end-group tag did not match expected tag.");
    }

    public static oO000O0O OooO0O0() {
        return new oO000O0O("Protocol message contained an invalid tag (zero).");
    }

    public static oO000O0O OooO0OO() {
        return new oO000O0O("Protocol message tag had invalid wire type.");
    }

    public static oO000O0O OooO0Oo() {
        return new oO000O0O("CodedInputStream encountered a malformed varint.");
    }

    public static oO000O0O OooO0o() {
        return new oO000O0O("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public static oO000O0O OooO0o0() {
        return new oO000O0O("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static oO000O0O OooO0oO() {
        return new oO000O0O("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static oO000O0O OooO0oo() {
        return new oO000O0O("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
