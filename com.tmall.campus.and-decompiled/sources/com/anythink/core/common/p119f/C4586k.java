package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p121h.C4618aq;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.k */
/* JADX INFO: loaded from: classes2.dex */
public class C4586k extends C4578c<C4618aq> {

    /* JADX INFO: renamed from: a */
    private static final String f12108a = "com.anythink.core.common.f.k";

    /* JADX INFO: renamed from: b */
    private static C4586k f12109b;

    /* JADX INFO: renamed from: c */
    private int f12110c;

    /* JADX INFO: renamed from: com.anythink.core.common.f.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12111a = "request_info";

        /* JADX INFO: renamed from: b */
        public static final String f12112b = "id";

        /* JADX INFO: renamed from: c */
        public static final String f12113c = "req_type";

        /* JADX INFO: renamed from: d */
        public static final String f12114d = "req_url";

        /* JADX INFO: renamed from: e */
        public static final String f12115e = "req_head";

        /* JADX INFO: renamed from: f */
        public static final String f12116f = "req_content";

        /* JADX INFO: renamed from: g */
        public static final String f12117g = "time";

        /* JADX INFO: renamed from: h */
        public static final String f12118h = "extra";

        /* JADX INFO: renamed from: i */
        public static final String f12119i = "CREATE TABLE IF NOT EXISTS request_info(id TEXT, req_type INTEGER, req_url TEXT, req_head TEXT, req_content TEXT, time INTEGER, extra TEXT )";
    }

    private C4586k(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12110c = 1000;
    }

    /* JADX INFO: renamed from: a */
    private static C4586k m8557a(AbstractC4579d abstractC4579d) {
        if (f12109b == null) {
            synchronized (C4586k.class) {
                try {
                    if (f12109b == null) {
                        f12109b = new C4586k(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12109b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8559a() {
        try {
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f12111a, null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:8|(2:44|9)|(5:(3:46|10|(1:12))|41|27|28|29)|37|16) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized long m8556a(C4618aq c4618aq) {
        Cursor cursorQuery;
        if (m8499d() == null) {
            return -1L;
        }
        Cursor cursor = null;
        try {
            cursorQuery = m8498c().query(a.f12111a, null, null, null, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                if (cursorQuery.getCount() >= this.f12110c) {
                    m8559a();
                }
            } catch (Exception unused2) {
                if (cursorQuery != null) {
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", c4618aq.f12575a);
                contentValues.put("req_type", Integer.valueOf(c4618aq.f12576b));
                contentValues.put("req_url", c4618aq.f12578d);
                contentValues.put("req_head", c4618aq.f12577c);
                contentValues.put("req_content", c4618aq.f12579e);
                contentValues.put("time", Long.valueOf(c4618aq.f12580f));
                contentValues.put("extra", c4618aq.f12581g);
                return m8499d().insert(a.f12111a, null, contentValues);
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("id", c4618aq.f12575a);
            contentValues2.put("req_type", Integer.valueOf(c4618aq.f12576b));
            contentValues2.put("req_url", c4618aq.f12578d);
            contentValues2.put("req_head", c4618aq.f12577c);
            contentValues2.put("req_content", c4618aq.f12579e);
            contentValues2.put("time", Long.valueOf(c4618aq.f12580f));
            contentValues2.put("extra", c4618aq.f12581g);
            return m8499d().insert(a.f12111a, null, contentValues2);
        } catch (Exception unused4) {
            return -1L;
        }
        cursorQuery.close();
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m8560b(C4618aq c4618aq) {
        if (m8499d() == null || c4618aq == null) {
            return -1;
        }
        try {
            return m8499d().delete(a.f12111a, "id=?", new String[]{c4618aq.f12575a});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[Catch: all -> 0x008f, PHI: r11
  0x009b: PHI (r11v7 android.database.Cursor) = (r11v5 android.database.Cursor), (r11v6 android.database.Cursor), (r11v8 android.database.Cursor) binds: [B:23:0x0099, B:28:0x00a3, B:35:0x00ae] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:13:0x008a, B:19:0x0093, B:24:0x009b, B:32:0x00a9, B:33:0x00ac, B:27:0x00a0), top: B:46:0x0002, inners: #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized List<C4618aq> m8558a(int i) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12111a, null, null, null, null, null, "time", String.valueOf(i));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            C4618aq c4618aq = new C4618aq();
                            c4618aq.f12575a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            c4618aq.f12576b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
                            c4618aq.f12578d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
                            c4618aq.f12577c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
                            c4618aq.f12579e = cursorQuery.getString(cursorQuery.getColumnIndex("req_content"));
                            c4618aq.f12580f = cursorQuery.getLong(cursorQuery.getColumnIndex("time"));
                            c4618aq.f12581g = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                            arrayList.add(c4618aq);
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
}
