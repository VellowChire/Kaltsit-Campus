package com.kwad.framework.filedownloader.download;

import com.kwad.framework.filedownloader.p1068f.C14294f;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14276a {
    final long aAW;
    final long aAX;
    final long aAY;
    final long contentLength;

    public C14276a(long j, long j2, long j3, long j4) {
        this.aAW = j;
        this.aAX = j2;
        this.aAY = j3;
        this.contentLength = j4;
    }

    public final String toString() {
        return C14294f.m65906c("range[%d, %d) current offset[%d]", Long.valueOf(this.aAW), Long.valueOf(this.aAY), Long.valueOf(this.aAX));
    }
}
