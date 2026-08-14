package com.smartdigimkt.p1328g0;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: renamed from: com.smartdigimkt.g0.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17927r {

    /* JADX INFO: renamed from: a */
    public final AudioTrack f66365a;

    /* JADX INFO: renamed from: b */
    public final AudioTimestamp f66366b = new AudioTimestamp();

    /* JADX INFO: renamed from: c */
    public long f66367c;

    /* JADX INFO: renamed from: d */
    public long f66368d;

    /* JADX INFO: renamed from: e */
    public long f66369e;

    public C17927r(AudioTrack audioTrack) {
        this.f66365a = audioTrack;
    }

    /* JADX INFO: renamed from: a */
    public final long m76911a() {
        return this.f66366b.nanoTime / 1000;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76912b() {
        boolean timestamp = this.f66365a.getTimestamp(this.f66366b);
        if (timestamp) {
            long j = this.f66366b.framePosition;
            if (this.f66368d > j) {
                this.f66367c++;
            }
            this.f66368d = j;
            this.f66369e = j + (this.f66367c << 32);
        }
        return timestamp;
    }
}
