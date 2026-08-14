package com.anythink.core.common.p191u.p192a.p193a;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p119f.AbstractC4579d;
import com.anythink.core.common.p119f.C4578c;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5139a;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5134a extends C4578c<C5139a> {

    /* JADX INFO: renamed from: a */
    private static final String f17255a = "com.anythink.core.common.u.a.a.a";

    /* JADX INFO: renamed from: b */
    private static C5134a f17256b;

    /* JADX INFO: renamed from: c */
    private int f17257c;

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f17258a = "agent_request_info";

        /* JADX INFO: renamed from: b */
        public static final String f17259b = "id";

        /* JADX INFO: renamed from: c */
        public static final String f17260c = "req_content";

        /* JADX INFO: renamed from: d */
        public static final String f17261d = "is_read";

        /* JADX INFO: renamed from: e */
        public static final String f17262e = "create_time";

        /* JADX INFO: renamed from: f */
        public static final String f17263f = "CREATE TABLE IF NOT EXISTS agent_request_info(id TEXT, req_content TEXT, is_read INTEGER DEFAULT 0,create_time INTEGER DEFAULT 0)";
    }

    private C5134a(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f17257c = 1000;
        m13929b();
    }

    /* JADX INFO: renamed from: a */
    public static C5134a m13925a(AbstractC4579d abstractC4579d) {
        if (f17256b == null) {
            synchronized (C5134a.class) {
                try {
                    if (f17256b == null) {
                        f17256b = new C5134a(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17256b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13927a() {
        try {
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f17258a, null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m13929b() {
        if (m8499d() == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_read", (Integer) 0);
            return m8499d().update(a.f17258a, contentValues, null, null);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:8|(2:44|9)|(5:(3:46|10|(1:12))|41|27|28|29)|37|16) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized long m13932a(C5139a c5139a) {
        Cursor cursorQuery;
        if (m8499d() == null) {
            return -1L;
        }
        Cursor cursor = null;
        try {
            cursorQuery = m8498c().query(a.f17258a, null, null, null, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                if (cursorQuery.getCount() >= this.f17257c) {
                    m13927a();
                }
            } catch (Exception unused2) {
                if (cursorQuery != null) {
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", c5139a.f17299a);
                contentValues.put("req_content", c5139a.f17303e);
                contentValues.put("is_read", (Integer) 0);
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                return m8499d().insert(a.f17258a, null, contentValues);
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
            contentValues2.put("id", c5139a.f17299a);
            contentValues2.put("req_content", c5139a.f17303e);
            contentValues2.put("is_read", (Integer) 0);
            contentValues2.put("create_time", Long.valueOf(System.currentTimeMillis()));
            return m8499d().insert(a.f17258a, null, contentValues2);
        } catch (Exception unused4) {
            return -1L;
        }
        cursorQuery.close();
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m13928a(String str) {
        if (m8499d() == null || str == null) {
            return false;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_read", (Integer) 1);
            return m8499d().update(a.f17258a, contentValues, "id=?", new String[]{str}) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m13930b(C5139a c5139a) {
        if (m8499d() == null || c5139a == null) {
            return -1;
        }
        try {
            return m8499d().delete(a.f17258a, "id=?", new String[]{c5139a.f17299a});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m13931a(List<C5139a> list) {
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
                    return m8499d().delete(a.f17258a, "id IN (" + sb.toString() + ")", strArr);
                } catch (Throwable unused) {
                    return -1;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C5139a> m13926a(long j) {
        return m13933a(j, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9 A[Catch: all -> 0x00d2, PHI: r13
  0x00d9: PHI (r13v7 android.database.Cursor) = (r13v5 android.database.Cursor), (r13v6 android.database.Cursor), (r13v8 android.database.Cursor) binds: [B:34:0x00d7, B:39:0x00e1, B:46:0x00ec] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:27:0x00ce, B:35:0x00d9, B:43:0x00e7, B:44:0x00ea, B:38:0x00de), top: B:55:0x0002, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<C5139a> m13933a(long j, boolean z) {
        Cursor cursorQuery;
        ArrayList arrayList = null;
        try {
            StringBuilder sb = new StringBuilder("create_time");
            sb.append(z ? " DESC" : " ASC");
            cursorQuery = m8498c().query(a.f17258a, null, "is_read=?", new String[]{"0"}, null, null, sb.toString(), String.valueOf(j));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            C5139a c5139a = new C5139a();
                            c5139a.f17299a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            c5139a.f17303e = cursorQuery.getString(cursorQuery.getColumnIndex("req_content"));
                            arrayList2.add(c5139a);
                            arrayList3.add(c5139a.f17299a);
                        }
                        if (!arrayList3.isEmpty()) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("is_read", (Integer) 1);
                            StringBuilder sb2 = new StringBuilder();
                            for (int i = 0; i < arrayList3.size(); i++) {
                                if (i > 0) {
                                    sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                                }
                                sb2.append("?");
                            }
                            m8499d().update(a.f17258a, contentValues, "id IN (" + sb2.toString() + ")", (String[]) arrayList3.toArray(new String[0]));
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

    /* JADX INFO: renamed from: b */
    public final synchronized int m13934b(List<C5139a> list) {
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
                    return m8499d().update(a.f17258a, contentValues, "id IN (" + sb.toString() + ")", strArr);
                } catch (Throwable unused) {
                    return -1;
                }
            }
        }
        return -1;
    }
}
