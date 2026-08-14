package com.smartdigimkt.p1315e0;

import androidx.core.view.PointerIconCompat;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.UUID;

/* JADX INFO: renamed from: com.smartdigimkt.e0.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17745b {

    /* JADX INFO: renamed from: a */
    public static final int f65652a;

    /* JADX INFO: renamed from: b */
    public static final UUID f65653b;

    static {
        f65652a = AbstractC19100t.f70365a < 23 ? PointerIconCompat.TYPE_GRAB : 6396;
        f65653b = new UUID(0L, 0L);
        new UUID(1186680826959645954L, -5988876978535335093L);
        new UUID(-2129748144642739255L, 8654423357094679310L);
        new UUID(-1301668207276963122L, -6645017420763422227L);
        new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    /* JADX INFO: renamed from: a */
    public static long m76646a(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    /* JADX INFO: renamed from: b */
    public static long m76647b(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }
}
