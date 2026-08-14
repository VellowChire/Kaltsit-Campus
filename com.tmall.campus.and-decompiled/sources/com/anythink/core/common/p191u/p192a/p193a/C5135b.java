package com.anythink.core.common.p191u.p192a.p193a;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.AbstractC4579d;
import com.anythink.core.common.p119f.C4578c;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5141c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5135b extends C4578c<C5141c> {

    /* JADX INFO: renamed from: a */
    private static final String f17264a = "com.anythink.core.common.u.a.a.b";

    /* JADX INFO: renamed from: b */
    private static C5135b f17265b;

    /* JADX INFO: renamed from: c */
    private int f17266c;

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f17267a = "track_request_info";

        /* JADX INFO: renamed from: b */
        public static final String f17268b = "id";

        /* JADX INFO: renamed from: c */
        public static final String f17269c = "req_content";

        /* JADX INFO: renamed from: d */
        public static final String f17270d = "is_read";

        /* JADX INFO: renamed from: e */
        public static final String f17271e = "is_ofl";

        /* JADX INFO: renamed from: f */
        public static final String f17272f = "create_time";

        /* JADX INFO: renamed from: g */
        public static final String f17273g = "CREATE TABLE IF NOT EXISTS track_request_info(id TEXT, req_content TEXT, is_read INTEGER DEFAULT 0,is_ofl INTEGER DEFAULT 0,create_time INTEGER NOT NULL)";
    }

    private C5135b(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f17266c = 1000;
        m13938b();
    }

    /* JADX INFO: renamed from: a */
    public static C5135b m13935a(AbstractC4579d abstractC4579d) {
        if (f17265b == null) {
            synchronized (C5135b.class) {
                try {
                    if (f17265b == null) {
                        f17265b = new C5135b(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17265b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13937a() {
        try {
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f17267a, null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m13938b() {
        if (m8499d() == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_read", (Integer) 0);
            m8499d().beginTransaction();
            try {
                int iUpdate = m8499d().update(a.f17267a, contentValues, null, null);
                m8499d().setTransactionSuccessful();
                return iUpdate;
            } finally {
                m8499d().endTransaction();
            }
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:8|(2:44|9)|(5:(3:46|10|(1:12))|41|27|28|29)|37|16) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized long m13941a(C5141c c5141c) {
        Cursor cursorQuery;
        if (m8499d() == null) {
            return -1L;
        }
        Cursor cursor = null;
        try {
            cursorQuery = m8498c().query(a.f17267a, null, null, null, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                if (cursorQuery.getCount() >= this.f17266c) {
                    m13937a();
                }
            } catch (Exception unused2) {
                if (cursorQuery != null) {
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", c5141c.f17299a);
                contentValues.put("req_content", c5141c.f17303e);
                contentValues.put("is_read", (Integer) 0);
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                return m8499d().insert(a.f17267a, null, contentValues);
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
            contentValues2.put("id", c5141c.f17299a);
            contentValues2.put("req_content", c5141c.f17303e);
            contentValues2.put("is_read", (Integer) 0);
            contentValues2.put("create_time", Long.valueOf(System.currentTimeMillis()));
            return m8499d().insert(a.f17267a, null, contentValues2);
        } catch (Exception unused4) {
            return -1L;
        }
        cursorQuery.close();
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m13939b(C5141c c5141c) {
        if (m8499d() == null || c5141c == null) {
            return -1;
        }
        try {
            return m8499d().delete(a.f17267a, "id=?", new String[]{c5141c.f17299a});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m13940a(List<C5141c> list) {
        if (m8499d() != null && list != null) {
            if (!list.isEmpty()) {
                try {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = new String[list.size()];
                    for (int i = 0; i < list.size(); i++) {
                        if (i > 0) {
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        }
                        sb.append("?");
                        strArr[i] = list.get(i).f17299a;
                    }
                    return m8499d().delete(a.f17267a, "id IN (" + sb.toString() + ")", strArr);
                } catch (Throwable unused) {
                    return -1;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6 A[Catch: all -> 0x00ef, PHI: r13
  0x00f6: PHI (r13v7 android.database.Cursor) = (r13v5 android.database.Cursor), (r13v6 android.database.Cursor), (r13v8 android.database.Cursor) binds: [B:33:0x00f4, B:38:0x00fe, B:45:0x0109] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:26:0x00eb, B:34:0x00f6, B:42:0x0104, B:43:0x0107, B:37:0x00fb), top: B:56:0x0002, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<C5141c> m13942a(long j, boolean z) {
        Cursor cursorQuery;
        ArrayList arrayList = null;
        try {
            StringBuilder sb = new StringBuilder("create_time");
            sb.append(z ? " DESC" : " ASC");
            cursorQuery = m8498c().query(a.f17267a, null, "is_read=?", new String[]{"0"}, null, null, sb.toString(), String.valueOf(j));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            C5141c c5141c = new C5141c();
                            c5141c.f17299a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            c5141c.f17303e = cursorQuery.getString(cursorQuery.getColumnIndex("req_content"));
                            c5141c.m13979a(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f17271e)));
                            arrayList2.add(c5141c);
                            arrayList3.add(c5141c.f17299a);
                        }
                        if (!arrayList3.isEmpty()) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("is_read", (Integer) 1);
                            String str = "id IN (" + TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, Collections.nCopies(arrayList3.size(), "?")) + ")";
                            m8499d().beginTransaction();
                            try {
                                m8499d().update(a.f17267a, contentValues, str, (String[]) arrayList3.toArray(new String[0]));
                                m8499d().setTransactionSuccessful();
                                m8499d().endTransaction();
                            } catch (Throwable th) {
                                m8499d().endTransaction();
                                throw th;
                            }
                        }
                        arrayList = arrayList2;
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
            return arrayList;
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C5141c> m13936a(long j) {
        return m13942a(j, true);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m13943b(List<C5141c> list) {
        if (m8499d() != null && list != null) {
            if (!list.isEmpty()) {
                try {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = new String[list.size()];
                    for (int i = 0; i < list.size(); i++) {
                        if (i > 0) {
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        }
                        sb.append("?");
                        strArr[i] = list.get(i).f17299a;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_read", (Integer) 0);
                    contentValues.put(a.f17271e, (Integer) 1);
                    return m8499d().update(a.f17267a, contentValues, "id IN (" + sb.toString() + ")", strArr);
                } catch (Throwable unused) {
                    return -1;
                }
            }
        }
        return -1;
    }
}
