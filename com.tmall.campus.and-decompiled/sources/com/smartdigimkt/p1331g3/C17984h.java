package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4583h;
import com.smartdigimkt.p1297b3.C17553t;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C17984h extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17984h f66540b;

    public C17984h(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17984h m76970a(C17980d c17980d) {
        if (f66540b == null) {
            synchronized (C17984h.class) {
                try {
                    if (f66540b == null) {
                        f66540b = new C17984h(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66540b;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003e A[Catch: all -> 0x0027, DONT_GENERATE, PHI: r0
  0x003e: PHI (r0v5 android.database.Cursor) = 
  (r0v2 android.database.Cursor)
  (r0v3 android.database.Cursor)
  (r0v4 android.database.Cursor)
  (r0v6 android.database.Cursor)
 binds: [B:17:0x002c, B:20:0x0032, B:26:0x003c, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {, blocks: (B:9:0x0021, B:27:0x003e, B:24:0x0038, B:25:0x003b, B:19:0x002f), top: B:34:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m76972a(String str, String str2) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m76953a().query(C4583h.a.f12077a, null, "dsp_id = ?  AND dsp_offer_id = ? ", new String[]{str, str2}, null, null, null);
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused) {
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m76971a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C17553t c17553t = new C17553t();
                        c17553t.f65147a = cursor.getString(cursor.getColumnIndex("dsp_id"));
                        c17553t.f65148b = cursor.getString(cursor.getColumnIndex("dsp_offer_id"));
                        cursor.getString(cursor.getColumnIndex("package_name"));
                        arrayList.add(c17553t);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }
}
