package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p121h.C4648bt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4581f extends C4578c<C4648bt> {

    /* JADX INFO: renamed from: a */
    private static final String f12024a = "com.anythink.core.common.f.f";

    /* JADX INFO: renamed from: b */
    private static volatile C4581f f12025b;

    /* JADX INFO: renamed from: com.anythink.core.common.f.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12026a = "sdkconfig";

        /* JADX INFO: renamed from: b */
        public static final String f12027b = "key";

        /* JADX INFO: renamed from: c */
        public static final String f12028c = "type";

        /* JADX INFO: renamed from: d */
        public static final String f12029d = "value";

        /* JADX INFO: renamed from: e */
        public static final String f12030e = "lastupdatetime";

        /* JADX INFO: renamed from: f */
        public static final String f12031f = "CREATE TABLE IF NOT EXISTS sdkconfig(key TEXT ,type TEXT ,lastupdatetime TEXT ,value TEXT )";
    }

    private C4581f(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
    }

    /* JADX INFO: renamed from: a */
    public static C4581f m8512a(AbstractC4579d abstractC4579d) {
        if (f12025b == null) {
            synchronized (C4581f.class) {
                try {
                    if (f12025b == null) {
                        f12025b = new C4581f(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12025b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8522a(String str, String str2, String str3) {
        if (m8499d() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", str);
            contentValues.put("type", str3);
            contentValues.put("value", str2);
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            contentValues.put(a.f12030e, sb.toString());
            if (m8515b(str, str3)) {
                return m8499d().update(a.f12026a, contentValues, "key = ? AND type = ?", new String[]{str, str3});
            }
            return m8499d().insert(a.f12026a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m8511a(C4648bt c4648bt) {
        if (m8499d() == null || c4648bt == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", c4648bt.m9492b());
            contentValues.put("type", c4648bt.m9494c());
            contentValues.put("value", c4648bt.m9496d());
            contentValues.put(a.f12030e, c4648bt.m9490a());
            if (m8516b(c4648bt.m9492b(), c4648bt.m9490a(), c4648bt.m9494c())) {
                return m8499d().update(a.f12026a, contentValues, "key = ? AND type = ? AND lastupdatetime = ?  ", new String[]{c4648bt.m9492b(), c4648bt.m9494c(), c4648bt.m9490a()});
            }
            return m8499d().insert(a.f12026a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m8521a(String str) {
        if (m8499d() == null) {
            return -1;
        }
        try {
            return m8499d().delete(a.f12026a, "key=?", new String[]{str});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m8515b(String str, String str2) {
        Cursor cursorQuery = m8498c().query(a.f12026a, new String[]{"key"}, "key=? AND type=?", new String[]{str, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m8516b(String str, String str2, String str3) {
        Cursor cursorQuery = m8498c().query(a.f12026a, new String[]{"key"}, "key=? AND type=? AND lastupdatetime=?", new String[]{str, str3, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m8519c(String str, String str2) {
        List<C4648bt> listM8518c = m8518c(str, str2, C4648bt.a.f12881a);
        if (listM8518c != null && listM8518c.size() > 0) {
            for (C4648bt c4648bt : listM8518c) {
                StringBuilder sb = new StringBuilder();
                sb.append(Integer.parseInt(c4648bt.m9496d()) + 1);
                c4648bt.m9497d(sb.toString());
                m8511a(c4648bt);
            }
            return;
        }
        C4648bt c4648bt2 = new C4648bt();
        c4648bt2.m9491a(str2);
        c4648bt2.m9497d("1");
        c4648bt2.m9495c(C4648bt.a.f12881a);
        c4648bt2.m9493b(str);
        m8511a(c4648bt2);
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4648bt> m8513a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        C4648bt c4648bt = new C4648bt();
                        c4648bt.m9493b(cursor.getString(cursor.getColumnIndex("key")));
                        c4648bt.m9495c(cursor.getString(cursor.getColumnIndex("type")));
                        c4648bt.m9497d(cursor.getString(cursor.getColumnIndex("value")));
                        c4648bt.m9491a(cursor.getString(cursor.getColumnIndex(a.f12030e)));
                        arrayList.add(c4648bt);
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

    /* JADX INFO: renamed from: b */
    private synchronized void m8514b(String str) {
        try {
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f12026a, "lastupdatetime< ? and type = ?", new String[]{str, C4648bt.a.f12881a});
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x0020, PHI: r10
  0x0027: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0025, B:19:0x002f, B:26:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0027, B:23:0x0035, B:24:0x0038, B:18:0x002c), top: B:35:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized List<C4648bt> m8518c(String str, String str2, String str3) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12026a, null, "key = ? and type = ? and lastupdatetime = ?", new String[]{str, str3, str2}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            return m8513a(cursorQuery);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x0020, PHI: r10
  0x0027: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0025, B:19:0x002f, B:26:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0027, B:23:0x0035, B:24:0x0038, B:18:0x002c), top: B:35:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<C4648bt> m8523a(String str, String str2) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12026a, null, "key = ? and type = ?", new String[]{str, str2}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            return m8513a(cursorQuery);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x0020, PHI: r10
  0x0027: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0025, B:19:0x002f, B:26:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0027, B:23:0x0035, B:24:0x0038, B:18:0x002c), top: B:35:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized List<C4648bt> m8520d(String str, String str2) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12026a, null, "key != ? and type = ?", new String[]{str, str2}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            return m8513a(cursorQuery);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x0020, PHI: r10
  0x0027: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0025, B:19:0x002f, B:26:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0027, B:23:0x0035, B:24:0x0038, B:18:0x002c), top: B:35:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized List<C4648bt> m8517c(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12026a, null, "type = ?", new String[]{str}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            return m8513a(cursorQuery);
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
}
