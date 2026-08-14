package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p114a.C4530j;
import com.anythink.core.common.p114a.C4532l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4584i extends C4578c<C4532l> {

    /* JADX INFO: renamed from: c */
    private static volatile C4584i f12083c;

    /* JADX INFO: renamed from: a */
    private final String f12084a;

    /* JADX INFO: renamed from: b */
    private final long f12085b;

    /* JADX INFO: renamed from: com.anythink.core.common.f.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12086a = "dsp_offer_show_record";

        /* JADX INFO: renamed from: b */
        public static final String f12087b = "dsp_id";

        /* JADX INFO: renamed from: c */
        public static final String f12088c = "dsp_offer_id";

        /* JADX INFO: renamed from: d */
        public static final String f12089d = "show_limit";

        /* JADX INFO: renamed from: e */
        public static final String f12090e = "show_count";

        /* JADX INFO: renamed from: f */
        public static final String f12091f = "create_time";

        /* JADX INFO: renamed from: g */
        public static final String f12092g = "last_update_time";

        /* JADX INFO: renamed from: h */
        public static final String f12093h = "CREATE TABLE IF NOT EXISTS dsp_offer_show_record(dsp_id TEXT ,dsp_offer_id TEXT ,show_limit INTEGER ,show_count INTEGER ,create_time INTEGER ,last_update_time INTEGER)";
    }

    private C4584i(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12084a = C4584i.class.getName();
        this.f12085b = 86400000L;
    }

    /* JADX INFO: renamed from: a */
    public static C4584i m8543a(AbstractC4579d abstractC4579d) {
        if (f12083c == null) {
            synchronized (C4584i.class) {
                try {
                    if (f12083c == null) {
                        f12083c = new C4584i(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12083c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8545a(C4532l c4532l) {
        if (m8499d() == null) {
            return -1L;
        }
        if (c4532l.m7891c() <= 0) {
            return -1L;
        }
        if (m8542a(c4532l.m7883a(), c4532l.m7885b()) == null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dsp_id", c4532l.m7883a());
                contentValues.put("dsp_offer_id", c4532l.m7885b());
                contentValues.put(a.f12089d, Integer.valueOf(c4532l.m7891c()));
                contentValues.put("show_count", (Integer) 0);
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                return m8499d().insert(a.f12086a, null, contentValues);
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m8548b(C4532l c4532l) {
        if (m8499d() == null) {
            return -1L;
        }
        if (c4532l.m7891c() <= 0) {
            return -1L;
        }
        C4532l c4532lM8542a = m8542a(c4532l.m7883a(), c4532l.m7885b());
        if (c4532lM8542a != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dsp_id", c4532l.m7883a());
                contentValues.put("dsp_offer_id", c4532l.m7885b());
                contentValues.put(a.f12089d, Integer.valueOf(c4532l.m7891c()));
                contentValues.put("show_count", Integer.valueOf(c4532lM8542a.m7892d() + 1));
                contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                return m8499d().update(a.f12086a, contentValues, "dsp_id = ? and dsp_offer_id = ? ", new String[]{c4532l.m7883a(), c4532l.m7885b()});
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    private synchronized C4532l m8542a(String str, String str2) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12086a, null, "dsp_id = ?  AND dsp_offer_id = ? ", new String[]{str, str2}, null, null, null);
            try {
                List<C4532l> listM8544a = m8544a(cursorQuery);
                cursorQuery.close();
                if (listM8544a.size() > 0) {
                    C4532l c4532l = listM8544a.get(0);
                    cursorQuery.close();
                    return c4532l;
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
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                }
                return null;
            }
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4532l> m8544a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C4532l c4532l = new C4532l();
                        c4532l.m7884a(cursor.getString(cursor.getColumnIndex("dsp_id")));
                        c4532l.m7886b(cursor.getString(cursor.getColumnIndex("dsp_offer_id")));
                        c4532l.m7889a(cursor.getInt(cursor.getColumnIndex(a.f12089d)));
                        c4532l.m7890b(cursor.getInt(cursor.getColumnIndex("show_count")));
                        arrayList.add(c4532l);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<C4530j> m8546a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(a.f12086a, null, "show_count > show_limit", null, null, null, "last_update_time DESC", String.valueOf(i));
                List<C4532l> listM8544a = m8544a(cursorQuery);
                cursorQuery.close();
                arrayList.addAll(listM8544a);
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
            return arrayList;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
            return arrayList;
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
            return arrayList;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m8547a() {
        try {
            String str = "create_time < " + (System.currentTimeMillis() - 86400000);
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f12086a, str, null);
        } catch (Exception unused) {
        }
    }
}
