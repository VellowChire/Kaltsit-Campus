package com.smartdigimkt.p1331g3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p119f.C4589n;
import com.smartdigimkt.p1308d0.C17631d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g3.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17989m extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static C17989m f66546b;

    public C17989m(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17989m m76983a(C17980d c17980d) {
        if (f66546b == null) {
            synchronized (C17989m.class) {
                try {
                    if (f66546b == null) {
                        f66546b = new C17989m(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66546b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m76986b(C17631d c17631d) {
        if (m76954b() == null || c17631d == null) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", c17631d.f65389a);
            contentValues.put("req_type", Integer.valueOf(c17631d.f65390b));
            contentValues.put("req_url", c17631d.f65392d);
            contentValues.put("req_head", c17631d.f65391c);
            contentValues.put(C4589n.b.f12142f, Long.valueOf(c17631d.f65393e));
            contentValues.put(C4589n.b.f12143g, Long.valueOf(c17631d.f65394f));
            contentValues.put(C4589n.b.f12144h, Integer.valueOf(c17631d.f65395g));
            if (m76985a(c17631d.f65389a)) {
                m76954b().update(C4589n.b.f12137a, contentValues, "id = ? ", new String[]{c17631d.f65389a});
            } else {
                m76954b().insert(C4589n.b.f12137a, null, contentValues);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2 A[Catch: all -> 0x00db, DONT_GENERATE, PHI: r2
  0x00f2: PHI (r2v6 android.database.Cursor) = 
  (r2v3 android.database.Cursor)
  (r2v4 android.database.Cursor)
  (r2v5 android.database.Cursor)
  (r2v7 android.database.Cursor)
 binds: [B:30:0x00e0, B:33:0x00e6, B:39:0x00f0, B:28:0x00dd] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:23:0x00d6, B:40:0x00f2, B:37:0x00ec, B:38:0x00ef, B:32:0x00e3), top: B:45:0x0001, inners: #2 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C17988l m76987c() {
        C17988l c17988l = new C17988l();
        List listSynchronizedList = Collections.synchronizedList(new ArrayList(8));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        c17988l.f66544a = listSynchronizedList;
        c17988l.f66545b = concurrentHashMap;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m76953a().query(C4589n.b.f12137a, null, null, null, null, null, C4589n.b.f12142f);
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
            ArrayList<C17631d> arrayList = new ArrayList(4);
            while (cursorQuery.moveToNext()) {
                C17631d c17631d = new C17631d();
                c17631d.f65389a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                c17631d.f65390b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
                c17631d.f65392d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
                c17631d.f65391c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
                c17631d.f65393e = cursorQuery.getLong(cursorQuery.getColumnIndex(C4589n.b.f12142f));
                c17631d.f65394f = cursorQuery.getLong(cursorQuery.getColumnIndex(C4589n.b.f12143g));
                c17631d.f65395g = cursorQuery.getInt(cursorQuery.getColumnIndex(C4589n.b.f12144h));
                if (System.currentTimeMillis() < c17631d.f65394f) {
                    listSynchronizedList.add(c17631d);
                    concurrentHashMap.put(c17631d.f65389a, c17631d);
                } else {
                    arrayList.add(c17631d);
                }
            }
            cursorQuery.close();
            if (arrayList.size() > 0) {
                for (C17631d c17631d2 : arrayList) {
                    c17631d2.getClass();
                    m76984a(c17631d2);
                }
            }
            cursorQuery.close();
            return c17988l;
        }
        if (cursorQuery != null) {
        }
        return c17988l;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[PHI: r11
  0x0039: PHI (r11v3 android.database.Cursor) = (r11v2 android.database.Cursor), (r11v5 android.database.Cursor) binds: [B:19:0x0037, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76985a(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM76957a;
        try {
            synchronized (this) {
                sQLiteDatabaseM76957a = this.f66530a.m76957a();
            }
            cursorQuery = sQLiteDatabaseM76957a.query(C4589n.b.f12137a, new String[]{"id"}, "id=?", new String[]{str}, "id", null, null);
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

    /* JADX INFO: renamed from: a */
    public final synchronized void m76984a(C17631d c17631d) {
        if (m76954b() == null || c17631d == null) {
            return;
        }
        try {
            m76954b().delete(C4589n.b.f12137a, "id=?", new String[]{c17631d.f65389a});
        } catch (Throwable unused) {
        }
    }
}
