package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p121h.C4633be;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.f.n */
/* JADX INFO: loaded from: classes2.dex */
public class C4589n extends C4578c<C4589n> {

    /* JADX INFO: renamed from: a */
    private static final String f12133a = "com.anythink.core.common.f.n";

    /* JADX INFO: renamed from: b */
    private static C4589n f12134b;

    /* JADX INFO: renamed from: com.anythink.core.common.f.n$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public List<C4633be> f12135a;

        /* JADX INFO: renamed from: b */
        public Map<String, C4633be> f12136b;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f.n$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final String f12137a = "notice_url_fail_info";

        /* JADX INFO: renamed from: b */
        public static final String f12138b = "id";

        /* JADX INFO: renamed from: c */
        public static final String f12139c = "req_type";

        /* JADX INFO: renamed from: d */
        public static final String f12140d = "req_url";

        /* JADX INFO: renamed from: e */
        public static final String f12141e = "req_head";

        /* JADX INFO: renamed from: f */
        public static final String f12142f = "first_fail_time";

        /* JADX INFO: renamed from: g */
        public static final String f12143g = "offer_out_date_time";

        /* JADX INFO: renamed from: h */
        public static final String f12144h = "retry_count";

        /* JADX INFO: renamed from: i */
        public static final String f12145i = "CREATE TABLE IF NOT EXISTS notice_url_fail_info(id TEXT, req_type INTEGER, req_url TEXT, req_head TEXT, first_fail_time INTEGER, offer_out_date_time INTEGER, retry_count INTEGER )";
    }

    private C4589n(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
    }

    /* JADX INFO: renamed from: a */
    public static C4589n m8569a(AbstractC4579d abstractC4579d) {
        if (f12134b == null) {
            synchronized (C4589n.class) {
                try {
                    if (f12134b == null) {
                        f12134b = new C4589n(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12134b;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m8571b() {
        try {
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(b.f12137a, null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8572a(C4633be c4633be) {
        if (m8499d() == null || c4633be == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", c4633be.f12694a);
            contentValues.put("req_type", Integer.valueOf(c4633be.f12695b));
            contentValues.put("req_url", c4633be.f12697d);
            contentValues.put("req_head", c4633be.f12696c);
            contentValues.put(b.f12142f, Long.valueOf(c4633be.f12698e));
            contentValues.put(b.f12143g, Long.valueOf(c4633be.f12699f));
            contentValues.put(b.f12144h, Integer.valueOf(c4633be.f12700g));
            if (m8570a(c4633be.f12694a)) {
                return m8499d().update(b.f12137a, contentValues, "id = ? ", new String[]{c4633be.f12694a});
            }
            return m8499d().insert(b.f12137a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m8570a(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(b.f12137a, new String[]{"id"}, "id=?", new String[]{str}, "id", null, null);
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
                    return false;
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

    /* JADX INFO: renamed from: b */
    public final synchronized int m8574b(C4633be c4633be) {
        if (m8499d() == null || c4633be == null) {
            return -1;
        }
        try {
            return m8499d().delete(b.f12137a, "id=?", new String[]{c4633be.f12694a});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized a m8573a() {
        a aVar = new a();
        List<C4633be> listSynchronizedList = Collections.synchronizedList(new ArrayList(8));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        aVar.f12135a = listSynchronizedList;
        aVar.f12136b = concurrentHashMap;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(b.f12137a, null, null, null, null, null, b.f12142f);
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return aVar;
        }
        ArrayList arrayList = new ArrayList(4);
        while (cursorQuery.moveToNext()) {
            C4633be c4633be = new C4633be();
            c4633be.f12694a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
            c4633be.f12695b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
            c4633be.f12697d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
            c4633be.f12696c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
            c4633be.f12698e = cursorQuery.getLong(cursorQuery.getColumnIndex(b.f12142f));
            c4633be.f12699f = cursorQuery.getLong(cursorQuery.getColumnIndex(b.f12143g));
            c4633be.f12700g = cursorQuery.getInt(cursorQuery.getColumnIndex(b.f12144h));
            if (System.currentTimeMillis() < c4633be.f12699f) {
                listSynchronizedList.add(c4633be);
                concurrentHashMap.put(c4633be.f12694a, c4633be);
            } else {
                arrayList.add(c4633be);
            }
        }
        cursorQuery.close();
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m8574b((C4633be) it.next());
            }
        }
        cursorQuery.close();
        return aVar;
        return aVar;
    }
}
