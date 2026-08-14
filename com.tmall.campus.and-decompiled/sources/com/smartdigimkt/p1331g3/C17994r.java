package com.smartdigimkt.p1331g3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.smartdigimkt.p1297b3.C17556w;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17994r extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17994r f66556b;

    public C17994r(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public final C17556w m76998a(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM76957a;
        try {
            synchronized (this) {
                sQLiteDatabaseM76957a = this.f66530a.m76957a();
            }
            cursorQuery = sQLiteDatabaseM76957a.query(C4594s.a.f12184a, null, "video_url=?", new String[]{str}, null, null, null);
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                C17556w c17556w = new C17556w();
                c17556w.f65152a = str;
                c17556w.f65153b = cursorQuery.getString(cursorQuery.getColumnIndex("file_path"));
                c17556w.f65154c = cursorQuery.getInt(cursorQuery.getColumnIndex(C4594s.a.f12187d));
                c17556w.f65156e = cursorQuery.getLong(cursorQuery.getColumnIndex(C4594s.a.f12188e));
                c17556w.f65155d = cursorQuery.getLong(cursorQuery.getColumnIndex(C4594s.a.f12189f));
                cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                cursorQuery.close();
                cursorQuery.close();
                return c17556w;
            }
        } catch (Throwable unused2) {
            if (cursorQuery != null) {
            }
            return null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[PHI: r11
  0x0041: PHI (r11v3 android.database.Cursor) = (r11v2 android.database.Cursor), (r11v5 android.database.Cursor) binds: [B:21:0x003f, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76999b(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM76957a;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            synchronized (this) {
                sQLiteDatabaseM76957a = this.f66530a.m76957a();
            }
            cursorQuery = sQLiteDatabaseM76957a.query(C4594s.a.f12184a, new String[]{C4594s.a.f12185b}, "video_url=?", new String[]{str}, null, null, null);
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

    /* JADX INFO: renamed from: c */
    public final void m77001c(String str) {
        SQLiteDatabase sQLiteDatabaseM76958b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            synchronized (this) {
                sQLiteDatabaseM76958b = this.f66530a.m76958b();
            }
            sQLiteDatabaseM76958b.update(C4594s.a.f12184a, contentValues, "video_url = ? ", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b4, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b5, code lost:
    
        r2.getMessage();
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m77002d() {
        SQLiteDatabase sQLiteDatabaseM76957a;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            synchronized (this) {
                sQLiteDatabaseM76957a = this.f66530a.m76957a();
            }
            cursorQuery = sQLiteDatabaseM76957a.query(C4594s.a.f12184a, null, null, null, null, null, "update_time DESC");
            if (cursorQuery.getCount() > 0 && cursorQuery.moveToPosition(((int) Math.round(((((double) cursorQuery.getCount()) * 1.0d) + 1.0d) / 2.0d)) - 1)) {
                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                do {
                    C17556w c17556w = new C17556w();
                    c17556w.f65152a = cursorQuery.getString(cursorQuery.getColumnIndex(C4594s.a.f12185b));
                    c17556w.f65153b = cursorQuery.getString(cursorQuery.getColumnIndex("file_path"));
                    c17556w.f65154c = cursorQuery.getInt(cursorQuery.getColumnIndex(C4594s.a.f12187d));
                    c17556w.f65156e = cursorQuery.getLong(cursorQuery.getColumnIndex(C4594s.a.f12188e));
                    c17556w.f65155d = cursorQuery.getLong(cursorQuery.getColumnIndex(C4594s.a.f12189f));
                    cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                    arrayList.add(c17556w);
                } while (cursorQuery.moveToNext());
                m76954b().delete(C4594s.a.f12184a, "update_time<=?", new String[]{String.valueOf(j)});
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                return arrayList;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final long m77000c() {
        SQLiteDatabase sQLiteDatabaseM76957a;
        Cursor cursorQuery = null;
        try {
            synchronized (this) {
                sQLiteDatabaseM76957a = this.f66530a.m76957a();
            }
            cursorQuery = sQLiteDatabaseM76957a.query(C4594s.a.f12184a, new String[]{"sum(download_size)"}, null, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(0);
                cursorQuery.close();
                cursorQuery.close();
                return j;
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery == null) {
                    return 0L;
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        }
        return 0L;
    }
}
