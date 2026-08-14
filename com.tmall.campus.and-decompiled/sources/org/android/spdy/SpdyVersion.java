package org.android.spdy;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public enum SpdyVersion {
    SPDY2(2),
    SPDY3(3),
    SPDY3DOT1(4);

    private int version;

    SpdyVersion(int i) {
        this.version = i;
    }
}
