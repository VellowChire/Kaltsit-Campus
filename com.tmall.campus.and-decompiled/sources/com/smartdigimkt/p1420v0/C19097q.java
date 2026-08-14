package com.smartdigimkt.p1420v0;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.v0.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C19097q {

    /* JADX INFO: renamed from: a */
    public final long f70361a;

    /* JADX INFO: renamed from: b */
    public long f70362b;

    /* JADX INFO: renamed from: c */
    public volatile long f70363c = -9223372036854775807L;

    public C19097q(long j) {
        synchronized (this) {
            if (this.f70363c != -9223372036854775807L) {
                throw new IllegalStateException();
            }
            this.f70361a = j;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m78031a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f70363c != -9223372036854775807L) {
            this.f70363c = j;
        } else {
            long j2 = this.f70361a;
            if (j2 != LongCompanionObject.MAX_VALUE) {
                this.f70362b = j2 - j;
            }
            synchronized (this) {
                this.f70363c = j;
                notifyAll();
            }
        }
        return j + this.f70362b;
    }

    /* JADX INFO: renamed from: b */
    public final long m78032b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f70363c != -9223372036854775807L) {
            long j2 = (this.f70363c * 90000) / C11367C.MICROS_PER_SECOND;
            long j3 = (4294967296L + j2) / 8589934592L;
            long j4 = ((j3 - 1) * 8589934592L) + j;
            j += j3 * 8589934592L;
            if (Math.abs(j4 - j2) < Math.abs(j - j2)) {
                j = j4;
            }
        }
        return m78031a((j * C11367C.MICROS_PER_SECOND) / 90000);
    }
}
