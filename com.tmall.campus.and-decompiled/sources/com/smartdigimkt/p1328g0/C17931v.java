package com.smartdigimkt.p1328g0;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.smartdigimkt.g0.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17931v extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AudioTrack f66409a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17902a0 f66410b;

    public C17931v(C17902a0 c17902a0, AudioTrack audioTrack) {
        this.f66410b = c17902a0;
        this.f66409a = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            this.f66409a.flush();
            this.f66409a.release();
        } finally {
            this.f66410b.f66233g.open();
        }
    }
}
