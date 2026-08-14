package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4591p;

/* JADX INFO: renamed from: com.smartdigimkt.g3.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C17993q extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17993q f66555b;

    public C17993q(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17993q m76996a(C17980d c17980d) {
        if (f66555b == null) {
            synchronized (C17993q.class) {
                try {
                    if (f66555b == null) {
                        f66555b = new C17993q(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66555b;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: all -> 0x002e, PHI: r11
  0x0036: PHI (r11v4 android.database.Cursor) = (r11v3 android.database.Cursor), (r11v5 android.database.Cursor) binds: [B:17:0x0034, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:9:0x0029, B:18:0x0036), top: B:29:0x0002 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m76997a(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4591p.a.f12159a, new String[]{"placement_id"}, "bid_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                        cursorQuery.close();
                        return true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }
}
