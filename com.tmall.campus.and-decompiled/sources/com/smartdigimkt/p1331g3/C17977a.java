package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4577b;
import com.smartdigimkt.p1297b3.C17550q;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: renamed from: com.smartdigimkt.g3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17977a extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17977a f66529b;

    public C17977a(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: c */
    public static long m76950c() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m76951a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C17550q c17550q = new C17550q();
                        int columnIndex = cursor.getColumnIndex("placement_id");
                        if (columnIndex >= 0) {
                            c17550q.f65140a = cursor.getString(columnIndex);
                        }
                        int columnIndex2 = cursor.getColumnIndex("dsp_id");
                        if (columnIndex2 >= 0) {
                            c17550q.f65141b = cursor.getString(columnIndex2);
                        }
                        int columnIndex3 = cursor.getColumnIndex("offer_id");
                        if (columnIndex3 >= 0) {
                            c17550q.f65142c = cursor.getString(columnIndex3);
                        }
                        int columnIndex4 = cursor.getColumnIndex(C4577b.a.f12016e);
                        if (columnIndex4 >= 0) {
                            c17550q.f65143d = cursor.getInt(columnIndex4);
                        }
                        int columnIndex5 = cursor.getColumnIndex(C4577b.a.f12017f);
                        if (columnIndex5 >= 0) {
                            c17550q.f65144e = cursor.getString(columnIndex5);
                        }
                        arrayList.add(c17550q);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x002d, DONT_GENERATE, PHI: r1
  0x0044: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:12:0x0030, B:16:0x0037, B:23:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:6:0x0028, B:24:0x0044, B:20:0x003d, B:21:0x0040, B:15:0x0034), top: B:35:0x0002, inners: #2 }] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList m76952d() {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4577b.a.f12012a, null, "create_time >= ? ", new String[]{String.valueOf(m76950c())}, null, null, null);
            try {
                ArrayList arrayListM76951a = m76951a(cursorQuery);
                cursorQuery.close();
                arrayListM76951a.size();
                cursorQuery.close();
                return arrayListM76951a;
            } catch (Exception unused) {
                return null;
            } catch (OutOfMemoryError unused2) {
                try {
                    System.gc();
                    if (cursorQuery != null) {
                    }
                    return null;
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                }
                return null;
            }
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }
}
