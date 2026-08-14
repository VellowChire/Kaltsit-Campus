package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.os.Handler;
import com.amap.api.col.p0933l.C4089kp;
import com.autonavi.aps.amapapi.config.C5604a;
import com.p1574uc.webview.base.cyclone.BSError;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.h */
/* JADX INFO: compiled from: WifiAgeEstimator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5615h extends AbstractC5608a<C4089kp> {
    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo17370a(C4089kp c4089kp, long j) {
        a2(c4089kp, j);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String mo17374b(C4089kp c4089kp) {
        return m17467a(c4089kp);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int mo17375c(C4089kp c4089kp) {
        return b2(c4089kp);
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long mo17377d(C4089kp c4089kp) {
        return c2(c4089kp);
    }

    public C5615h(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    /* JADX INFO: renamed from: a */
    private static String m17467a(C4089kp c4089kp) {
        return c4089kp == null ? "" : c4089kp.m5377a();
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    private static int b2(C4089kp c4089kp) {
        return c4089kp == null ? BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA : c4089kp.f7629c;
    }

    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    private static long c2(C4089kp c4089kp) {
        if (c4089kp == null) {
            return 0L;
        }
        return c4089kp.f7632f;
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: b */
    public final long mo17373b() {
        return C5604a.f20554e;
    }

    @Override // com.autonavi.aps.amapapi.restruct.AbstractC5608a
    /* JADX INFO: renamed from: c */
    public final long mo17376c() {
        return C5604a.f20555f;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(C4089kp c4089kp, long j) {
        if (c4089kp != null) {
            c4089kp.f7632f = j;
        }
    }
}
