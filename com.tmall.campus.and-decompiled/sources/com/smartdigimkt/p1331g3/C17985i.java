package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4584i;
import com.smartdigimkt.p1297b3.C17554u;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17985i extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17985i f66541b;

    public C17985i(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C17554u m76973a(String str, String str2) {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4584i.a.f12086a, null, "dsp_id = ?  AND dsp_offer_id = ? ", new String[]{str, str2}, null, null, null);
            try {
                ArrayList arrayListM76974a = m76974a(cursorQuery);
                cursorQuery.close();
                if (arrayListM76974a.size() > 0) {
                    C17554u c17554u = (C17554u) arrayListM76974a.get(0);
                    cursorQuery.close();
                    return c17554u;
                }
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
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m76974a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C17554u c17554u = new C17554u();
                        c17554u.f65147a = cursor.getString(cursor.getColumnIndex("dsp_id"));
                        c17554u.f65148b = cursor.getString(cursor.getColumnIndex("dsp_offer_id"));
                        cursor.getInt(cursor.getColumnIndex(C4584i.a.f12089d));
                        c17554u.f65149c = cursor.getInt(cursor.getColumnIndex("show_count"));
                        arrayList.add(c17554u);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }
}
