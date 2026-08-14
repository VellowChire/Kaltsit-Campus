package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.os.Handler;
import com.autonavi.aps.amapapi.config.C5604a;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.c */
/* JADX INFO: compiled from: CellAgeEstimator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5610c extends AbstractC5608a<C5611d> {
    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo17370a(C5611d c5611d, long j) {
        a2(c5611d, j);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String mo17374b(C5611d c5611d) {
        return m17389a(c5611d);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int mo17375c(C5611d c5611d) {
        return b2(c5611d);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long mo17377d(C5611d c5611d) {
        return c2(c5611d);
    }

    public C5610c(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    /* JADX INFO: renamed from: a */
    private static String m17389a(C5611d c5611d) {
        return c5611d == null ? "" : c5611d.m17393b();
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    private static int b2(C5611d c5611d) {
        if (c5611d == null) {
            return 99;
        }
        return c5611d.f20636s;
    }

    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    private static long c2(C5611d c5611d) {
        if (c5611d == null) {
            return 0L;
        }
        return c5611d.f20637t;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(C5611d c5611d, long j) {
        if (c5611d != null) {
            c5611d.f20637t = j;
        }
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: b */
    public final long mo17373b() {
        return C5604a.f20556g;
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: c */
    public final long mo17376c() {
        return C5604a.f20557h;
    }
}
