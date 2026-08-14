package com.smartdigimkt.p1328g0;

import android.media.AudioTrack;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.g0.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17928s {

    /* JADX INFO: renamed from: a */
    public final C17927r f66370a;

    /* JADX INFO: renamed from: b */
    public int f66371b;

    /* JADX INFO: renamed from: c */
    public long f66372c;

    /* JADX INFO: renamed from: d */
    public long f66373d;

    /* JADX INFO: renamed from: e */
    public long f66374e;

    /* JADX INFO: renamed from: f */
    public long f66375f;

    public C17928s(AudioTrack audioTrack) {
        if (AbstractC19100t.f70365a >= 19) {
            this.f66370a = new C17927r(audioTrack);
            m76913a();
        } else {
            this.f66370a = null;
            m76914a(3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76913a() {
        if (this.f66370a != null) {
            m76914a(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76914a(int i) {
        this.f66371b = i;
        if (i == 0) {
            this.f66374e = 0L;
            this.f66375f = -1L;
            this.f66372c = System.nanoTime() / 1000;
            this.f66373d = 5000L;
            return;
        }
        if (i == 1) {
            this.f66373d = 5000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f66373d = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.f66373d = 500000L;
        }
    }
}
