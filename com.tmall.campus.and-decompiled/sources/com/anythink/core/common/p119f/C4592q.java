package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p121h.C4644bp;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.f.q */
/* JADX INFO: loaded from: classes2.dex */
public class C4592q extends C4578c<C4644bp> {

    /* JADX INFO: renamed from: b */
    private static volatile C4592q f12169b;

    /* JADX INFO: renamed from: a */
    private final String f12170a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12171a = "placement_ad_impression";

        /* JADX INFO: renamed from: b */
        public static final String f12172b = "format";

        /* JADX INFO: renamed from: c */
        public static final String f12173c = "placement_id";

        /* JADX INFO: renamed from: d */
        public static final String f12174d = "adsource_id";

        /* JADX INFO: renamed from: e */
        public static final String f12175e = "hour_time";

        /* JADX INFO: renamed from: f */
        public static final String f12176f = "hour_imp";

        /* JADX INFO: renamed from: g */
        public static final String f12177g = "date_time";

        /* JADX INFO: renamed from: h */
        public static final String f12178h = "date_imp";

        /* JADX INFO: renamed from: i */
        public static final String f12179i = "show_time";

        /* JADX INFO: renamed from: j */
        public static final String f12180j = "CREATE TABLE IF NOT EXISTS placement_ad_impression(format INTEGER ,placement_id TEXT ,adsource_id TEXT ,hour_time TEXT ,hour_imp INTEGER ,date_time TEXT ,date_imp INTEGER , show_time INTEGER)";
    }

    private C4592q(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12170a = C4592q.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public static C4592q m8599a(AbstractC4579d abstractC4579d) {
        if (f12169b == null) {
            synchronized (C4592q.class) {
                try {
                    if (f12169b == null) {
                        f12169b = new C4592q(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12169b;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080 A[Catch: all -> 0x00a0, OutOfMemoryError -> 0x00a3, Exception -> 0x00b1, TryCatch #6 {Exception -> 0x00b1, OutOfMemoryError -> 0x00a3, all -> 0x00a0, blocks: (B:32:0x005f, B:34:0x0080, B:36:0x0086, B:38:0x0091, B:40:0x0097), top: B:63:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091 A[Catch: all -> 0x00a0, OutOfMemoryError -> 0x00a3, Exception -> 0x00b1, TryCatch #6 {Exception -> 0x00b1, OutOfMemoryError -> 0x00a3, all -> 0x00a0, blocks: (B:32:0x005f, B:34:0x0080, B:36:0x0086, B:38:0x0091, B:40:0x0097), top: B:63:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009c A[Catch: all -> 0x0048, PHI: r4
  0x009c: PHI (r4v10 android.database.Cursor) = 
  (r4v7 android.database.Cursor)
  (r4v8 android.database.Cursor)
  (r4v9 android.database.Cursor)
  (r4v11 android.database.Cursor)
 binds: [B:44:0x00a0, B:47:0x00a6, B:54:0x00b1, B:41:0x009a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0002, B:16:0x0044, B:42:0x009c, B:52:0x00ad, B:53:0x00b0, B:28:0x0058, B:29:0x005b, B:22:0x004e, B:46:0x00a3), top: B:60:0x0002, inners: #1, #4 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized int[] m8604a(int i, String str, String str2) {
        int[] iArr;
        iArr = new int[2];
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(a.f12171a, new String[]{"sum(date_imp)"}, "format=? AND date_time=?", new String[]{String.valueOf(i), str}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.moveToNext();
                    iArr[0] = cursorQuery.getInt(0);
                }
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                }
            } finally {
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
            try {
                cursorQuery = m8498c().query(a.f12171a, new String[]{"sum(hour_imp)"}, "format=? AND hour_time=?", new String[]{String.valueOf(i), str2}, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToNext();
                    iArr[1] = cursorQuery.getInt(0);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (cursorQuery != null) {
                }
                return iArr;
            } finally {
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
            cursorQuery = m8498c().query(a.f12171a, new String[]{"sum(hour_imp)"}, "format=? AND hour_time=?", new String[]{String.valueOf(i), str2}, null, null, null);
            if (cursorQuery != null) {
            }
            if (cursorQuery != null) {
            }
            if (cursorQuery != null) {
            }
            return iArr;
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
            cursorQuery = m8498c().query(a.f12171a, new String[]{"sum(hour_imp)"}, "format=? AND hour_time=?", new String[]{String.valueOf(i), str2}, null, null, null);
            if (cursorQuery != null) {
            }
            if (cursorQuery != null) {
            }
            if (cursorQuery != null) {
            }
            return iArr;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        try {
            cursorQuery = m8498c().query(a.f12171a, new String[]{"sum(hour_imp)"}, "format=? AND hour_time=?", new String[]{String.valueOf(i), str2}, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.moveToNext();
                iArr[1] = cursorQuery.getInt(0);
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.close();
            }
        } catch (Exception unused4) {
            if (cursorQuery != null) {
            }
        } catch (OutOfMemoryError unused5) {
            System.gc();
            if (cursorQuery != null) {
            }
        } catch (Throwable unused6) {
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9 A[Catch: all -> 0x00d4, DONT_GENERATE, PHI: r10
  0x00d9: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:31:0x00d7, B:36:0x00e1, B:43:0x00ec] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:25:0x00cf, B:32:0x00d9, B:40:0x00e7, B:41:0x00ea, B:35:0x00de), top: B:54:0x0002, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C4644bp m8602a(String str, String str2, String str3) {
        Cursor cursorQuery;
        C4644bp c4644bp;
        try {
            cursorQuery = m8498c().query(a.f12171a, null, "placement_id=? AND date_time=?", new String[]{str, str2}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        c4644bp = new C4644bp();
                        c4644bp.f12857h = new ConcurrentHashMap<>();
                        while (cursorQuery.moveToNext()) {
                            c4644bp.f12850a = cursorQuery.getInt(cursorQuery.getColumnIndex("format"));
                            c4644bp.f12851b = cursorQuery.getString(cursorQuery.getColumnIndex("placement_id"));
                            C4644bp.a aVar = new C4644bp.a();
                            aVar.f12858a = cursorQuery.getString(cursorQuery.getColumnIndex("adsource_id"));
                            aVar.f12859b = cursorQuery.getString(cursorQuery.getColumnIndex(a.f12175e));
                            aVar.f12860c = cursorQuery.getString(cursorQuery.getColumnIndex(a.f12177g));
                            if (TextUtils.equals(aVar.f12859b, str3)) {
                                aVar.f12862e = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12176f));
                            } else {
                                aVar.f12862e = 0;
                            }
                            c4644bp.f12853d += aVar.f12862e;
                            if (TextUtils.equals(aVar.f12860c, str2)) {
                                aVar.f12861d = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12178h));
                            } else {
                                aVar.f12861d = 0;
                            }
                            c4644bp.f12852c += aVar.f12861d;
                            long j = cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12179i));
                            aVar.f12863f = j;
                            if (j >= c4644bp.f12854e) {
                                c4644bp.f12854e = j;
                            }
                            c4644bp.f12857h.put(aVar.f12858a, aVar);
                        }
                    } else {
                        c4644bp = null;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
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
                    return null;
                }
            }
            cursorQuery.close();
            cursorQuery.close();
            return c4644bp;
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m8598a(int i, String str, C4644bp.a aVar) {
        if (m8499d() == null || aVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("format", Integer.valueOf(i));
            contentValues.put("placement_id", str);
            contentValues.put("adsource_id", aVar.f12858a);
            contentValues.put(a.f12175e, aVar.f12859b);
            contentValues.put(a.f12176f, Integer.valueOf(aVar.f12862e));
            contentValues.put(a.f12177g, aVar.f12860c);
            contentValues.put(a.f12178h, Integer.valueOf(aVar.f12861d));
            contentValues.put(a.f12179i, Long.valueOf(aVar.f12863f));
            Cursor cursorQuery = m8498c().query(a.f12171a, new String[]{"adsource_id"}, "adsource_id=?", new String[]{aVar.f12858a}, "adsource_id", null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return m8499d().insert(a.f12171a, null, contentValues);
            }
            cursorQuery.close();
            return m8499d().update(a.f12171a, contentValues, "adsource_id = ? ", new String[]{aVar.f12858a});
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m8601b(String str) {
        Cursor cursorQuery = m8498c().query(a.f12171a, new String[]{"adsource_id"}, "adsource_id=?", new String[]{str}, "adsource_id", null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static C4644bp m8600a(Cursor cursor, String str, String str2) {
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        C4644bp c4644bp = new C4644bp();
        c4644bp.f12857h = new ConcurrentHashMap<>();
        while (cursor.moveToNext()) {
            c4644bp.f12850a = cursor.getInt(cursor.getColumnIndex("format"));
            c4644bp.f12851b = cursor.getString(cursor.getColumnIndex("placement_id"));
            C4644bp.a aVar = new C4644bp.a();
            aVar.f12858a = cursor.getString(cursor.getColumnIndex("adsource_id"));
            aVar.f12859b = cursor.getString(cursor.getColumnIndex(a.f12175e));
            aVar.f12860c = cursor.getString(cursor.getColumnIndex(a.f12177g));
            if (!TextUtils.equals(aVar.f12859b, str2)) {
                aVar.f12862e = 0;
            } else {
                aVar.f12862e = cursor.getInt(cursor.getColumnIndex(a.f12176f));
            }
            c4644bp.f12853d += aVar.f12862e;
            if (!TextUtils.equals(aVar.f12860c, str)) {
                aVar.f12861d = 0;
            } else {
                aVar.f12861d = cursor.getInt(cursor.getColumnIndex(a.f12178h));
            }
            c4644bp.f12852c += aVar.f12861d;
            long j = cursor.getLong(cursor.getColumnIndex(a.f12179i));
            aVar.f12863f = j;
            if (j >= c4644bp.f12854e) {
                c4644bp.f12854e = j;
            }
            c4644bp.f12857h.put(aVar.f12858a, aVar);
        }
        return c4644bp;
    }

    /* JADX INFO: renamed from: a */
    public final void m8603a(String str) {
        synchronized (this) {
            try {
                String str2 = "date_time!='" + str + DXBindingXConstant.SINGLE_QUOTE;
                if (m8499d() == null) {
                } else {
                    m8499d().delete(a.f12171a, str2, null);
                }
            } catch (Exception unused) {
            }
        }
    }
}
