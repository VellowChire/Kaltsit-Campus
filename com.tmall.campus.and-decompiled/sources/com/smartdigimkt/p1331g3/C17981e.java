package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4581f;
import com.smartdigimkt.p1337h3.C18018c;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17981e extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17981e f66534b;

    public C17981e(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17981e m76959a(C17980d c17980d) {
        if (f66534b == null) {
            synchronized (C17981e.class) {
                try {
                    if (f66534b == null) {
                        f66534b = new C17981e(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66534b;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[Catch: all -> 0x0028, PHI: r10
  0x0041: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x002d, B:18:0x0034, B:25:0x003f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:7:0x0024, B:26:0x0041, B:22:0x003a, B:23:0x003d, B:17:0x0031), top: B:37:0x0002, inners: #2 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList m76962b(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4581f.a.f12026a, null, "key = ? and type = ?", new String[]{str, C4570t.a.f11839k}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            return m76960a(cursorQuery);
        } catch (Exception unused4) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (OutOfMemoryError unused5) {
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
        } catch (Throwable unused6) {
            if (cursorQuery != null) {
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m76961a(String str) {
        Cursor cursorQuery = m76953a().query(C4581f.a.f12026a, new String[]{"key"}, "key=? AND type=?", new String[]{str, C4570t.a.f11839k}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m76960a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        C18018c c18018c = new C18018c();
                        cursor.getString(cursor.getColumnIndex("key"));
                        cursor.getString(cursor.getColumnIndex("type"));
                        c18018c.f66615a = cursor.getString(cursor.getColumnIndex("value"));
                        c18018c.f66616b = cursor.getString(cursor.getColumnIndex(C4581f.a.f12030e));
                        arrayList.add(c18018c);
                    }
                    cursor.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }
}
