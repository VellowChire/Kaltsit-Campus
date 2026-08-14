package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4586k;
import com.smartdigimkt.p1367m3.C18241d;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17986j extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static C17986j f66542b;

    public C17986j(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17986j m76975a(C17980d c17980d) {
        if (f66542b == null) {
            synchronized (C17986j.class) {
                try {
                    if (f66542b == null) {
                        f66542b = new C17986j(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66542b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m76977c() {
        try {
            if (m76954b() == null) {
            } else {
                m76954b().delete(C4586k.a.f12111a, null, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6 A[Catch: all -> 0x0098, PHI: r1
  0x00b6: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:23:0x00a2, B:27:0x00a9, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:13:0x0093, B:19:0x009c, B:35:0x00b6, B:31:0x00af, B:32:0x00b2, B:26:0x00a6), top: B:44:0x0002, inners: #5 }] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList m76978d() {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4586k.a.f12111a, null, null, null, null, null, "time", String.valueOf(10));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            C18241d c18241d = new C18241d();
                            c18241d.f67789a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            c18241d.f67790b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
                            c18241d.f67792d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
                            c18241d.f67791c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
                            c18241d.f67793e = cursorQuery.getString(cursorQuery.getColumnIndex("req_content"));
                            c18241d.f67794f = cursorQuery.getLong(cursorQuery.getColumnIndex("time"));
                            c18241d.f67795g = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                            arrayList.add(c18241d);
                        }
                        cursorQuery.close();
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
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
            }
            return null;
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76976a(C18241d c18241d) {
        if (m76954b() == null || c18241d == null) {
            return;
        }
        try {
            m76954b().delete(C4586k.a.f12111a, "id=?", new String[]{c18241d.f67789a});
        } catch (Throwable unused) {
        }
    }
}
