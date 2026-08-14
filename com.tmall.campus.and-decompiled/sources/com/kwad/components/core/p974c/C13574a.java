package com.kwad.components.core.p974c;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.service.ServiceProvider;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13574a {

    /* JADX INFO: renamed from: Pg */
    private static volatile C13574a f58540Pg;

    /* JADX INFO: renamed from: Pe */
    private final SQLiteDatabase f58541Pe;

    /* JADX INFO: renamed from: Pf */
    private ConcurrentHashMap<String, C13578e> f58542Pf = new ConcurrentHashMap<>();

    @Nullable
    /* JADX INFO: renamed from: oI */
    public static C13574a m62994oI() {
        if (f58540Pg == null) {
            synchronized (C13574a.class) {
                if (f58540Pg == null) {
                    try {
                        f58540Pg = new C13574a(ServiceProvider.m70651Ud());
                    } catch (SQLiteException e) {
                        C14994c.printStackTraceOnly(e);
                        f58540Pg = null;
                    }
                }
            }
        }
        return f58540Pg;
    }

    private C13574a(Context context) {
        this.f58541Pe = new a(context).getWritableDatabase();
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0057: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:17:0x0057 */
    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final List<C13582i> m62995a(String str, long j, int i) throws Throwable {
        Cursor cursorRawQuery;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                cursorRawQuery = this.f58541Pe.rawQuery("select  * from ksad_ad_cache where posId=? order by createTime desc", new String[]{str});
                try {
                    List<C13582i> listM63035a = C13582i.m63035a(cursorRawQuery);
                    if (listM63035a != null) {
                        StringBuilder sb = new StringBuilder("(posId = " + str + ") AND (");
                        ArrayList arrayList = new ArrayList();
                        int i2 = 0;
                        for (C13582i c13582i : listM63035a) {
                            i2++;
                            if (i2 > i) {
                                sb.append(" creativeId = ");
                                sb.append(c13582i.m63047pc());
                                if (i2 == listM63035a.size()) {
                                    sb.append(")");
                                } else {
                                    sb.append(" OR");
                                }
                            } else if (c13582i.m63046pa() >= j) {
                                arrayList.add(c13582i);
                            }
                        }
                        if (i2 > i) {
                            this.f58541Pe.delete("ksad_ad_cache", sb.toString(), new String[0]);
                        }
                        C15320b.closeQuietly(cursorRawQuery);
                        return arrayList;
                    }
                    C15320b.closeQuietly(cursorRawQuery);
                    return null;
                } catch (Exception e) {
                    e = e;
                    C14994c.printStackTraceOnly(e);
                    C15320b.closeQuietly(cursorRawQuery);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                C15320b.closeQuietly(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly(closeable2);
            throw th;
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: j */
    public final void m62998j(List<C13582i> list) {
        m62993b(list, "ksad_ad_cache");
    }

    @WorkerThread
    /* JADX INFO: renamed from: z */
    public final void m63001z(long j) {
        try {
            C14994c.m68247d("AdCacheDBManager", "deleteCachedAdByCreativeId result: " + this.f58541Pe.delete("ksad_ad_cache", "creativeId=?", new String[]{String.valueOf(j)}));
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: oJ */
    public final void m62999oJ() {
        try {
            this.f58541Pe.delete("ksad_ad_cache", "expireTime<?", new String[]{String.valueOf(System.currentTimeMillis() / 1000)});
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: ah */
    public final C13578e m62997ah(String str) throws Throwable {
        Cursor cursorRawQuery;
        C13578e c13578e;
        ConcurrentHashMap<String, C13578e> concurrentHashMap = this.f58542Pf;
        if (concurrentHashMap != null && (c13578e = concurrentHashMap.get(str)) != null) {
            C14994c.m68247d("AdCacheDBManager", "findCacheStrategyList from cache, posId: " + str);
            return c13578e;
        }
        Cursor cursor = null;
        try {
            cursorRawQuery = this.f58541Pe.rawQuery("select  * from ksad_ad_cache_strategy where posId=?", new String[]{str});
            try {
                try {
                    List<C13578e> listM63014a = C13578e.m63014a(cursorRawQuery);
                    if (listM63014a != null && listM63014a.size() > 0) {
                        C13578e c13578e2 = listM63014a.get(0);
                        this.f58542Pf.put(str, c13578e2);
                        C15320b.closeQuietly(cursorRawQuery);
                        return c13578e2;
                    }
                } catch (Exception e) {
                    e = e;
                    C14994c.printStackTraceOnly(e);
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                C15320b.closeQuietly(cursor);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly(cursor);
            throw th;
        }
        C15320b.closeQuietly(cursorRawQuery);
        return null;
    }

    @WorkerThread
    /* JADX INFO: renamed from: oK */
    public final void m63000oK() {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f58541Pe.rawQuery("select  * from ksad_ad_cache_strategy", null);
            List<C13578e> listM63014a = C13578e.m63014a(cursorRawQuery);
            if (listM63014a != null && !listM63014a.isEmpty()) {
                for (C13578e c13578e : listM63014a) {
                    C14994c.m68247d("AdCacheDBManager", "readCacheStrategyList:" + c13578e.m63018oP());
                    this.f58542Pf.put(c13578e.m63018oP(), c13578e);
                }
            }
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        } finally {
            C15320b.closeQuietly(cursorRawQuery);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62996a(final C13578e c13578e) {
        this.f58542Pf.put(c13578e.m63018oP(), c13578e);
        GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.components.core.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C13574a.this.m62993b(Collections.singletonList(c13578e), "ksad_ad_cache_strategy");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public <T extends InterfaceC13583j> void m62993b(List<T> list, String str) {
        try {
            try {
                this.f58541Pe.beginTransaction();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        C14994c.m68247d("AdCacheDBManager", "insertData: " + str + ", rowId: " + this.f58541Pe.insertWithOnConflict(str, null, it.next().mo63022oT(), 5));
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
                this.f58541Pe.setTransactionSuccessful();
                SQLiteDatabase sQLiteDatabase = this.f58541Pe;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e2) {
                        C14994c.printStackTrace(e2);
                    }
                }
            } catch (Exception e3) {
                C14994c.printStackTrace(e3);
                SQLiteDatabase sQLiteDatabase2 = this.f58541Pe;
                if (sQLiteDatabase2 != null) {
                    try {
                        sQLiteDatabase2.endTransaction();
                    } catch (Exception e4) {
                        C14994c.printStackTrace(e4);
                    }
                }
            }
        } catch (Throwable th) {
            SQLiteDatabase sQLiteDatabase3 = this.f58541Pe;
            if (sQLiteDatabase3 != null) {
                try {
                    sQLiteDatabase3.endTransaction();
                } catch (Exception e5) {
                    C14994c.printStackTrace(e5);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.c.a$a */
    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: Pj */
        private static int f58545Pj = 1;

        /* JADX INFO: renamed from: Pk */
        private String f58546Pk;

        /* JADX INFO: renamed from: Pl */
        private String f58547Pl;

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }

        public a(@Nullable Context context) {
            super(context, "ksadcache.db", (SQLiteDatabase.CursorFactory) null, f58545Pj);
            this.f58546Pk = "CREATE TABLE IF NOT EXISTS ksad_ad_cache (creativeId VARCHAR PRIMARY KEY NOT NULL, posId TEXT, adJson TEXT, ecpm INTEGER, playAgainJson TEXT, adSenseJson TEXT, createTime INTEGER, expireTime INTEGER)";
            this.f58547Pl = "CREATE TABLE IF NOT EXISTS ksad_ad_cache_strategy(posId VARCHAR PRIMARY KEY NOT NULL, cacheSize INTEGER, cacheSecond INTEGER, strategyCode INTEGER, enable INTEGER)";
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(this.f58546Pk);
            sQLiteDatabase.execSQL(this.f58547Pl);
        }
    }
}
