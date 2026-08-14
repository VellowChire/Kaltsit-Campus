package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p121h.C4622au;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4587l extends C4578c<C4622au> {

    /* JADX INFO: renamed from: a */
    private static final String f12120a = "com.anythink.core.common.f.l";

    /* JADX INFO: renamed from: b */
    private static volatile C4587l f12121b;

    /* JADX INFO: renamed from: c */
    private int f12122c;

    /* JADX INFO: renamed from: d */
    private int f12123d;

    /* JADX INFO: renamed from: com.anythink.core.common.f.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12124a = "inspect_info";

        /* JADX INFO: renamed from: b */
        public static final String f12125b = "inspect_id";

        /* JADX INFO: renamed from: c */
        public static final String f12126c = "update_time";

        /* JADX INFO: renamed from: d */
        public static final String f12127d = "inspect_result";

        /* JADX INFO: renamed from: e */
        public static final String f12128e = "pgk_name";

        /* JADX INFO: renamed from: f */
        public static final String f12129f = "CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, inspect_result INTEGER, pgk_name TEXT, update_time INTEGER )";

        /* JADX INFO: renamed from: g */
        public static final String f12130g = "CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, update_time INTEGER )";

        /* JADX INFO: renamed from: h */
        public static final String f12131h = "ALTER TABLE inspect_info ADD COLUMN inspect_result INTEGER DEFAULT 1";

        /* JADX INFO: renamed from: i */
        public static final String f12132i = "ALTER TABLE inspect_info DROP COLUMN pgk_name";
    }

    private C4587l(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12122c = 500;
        this.f12123d = -1627869184;
    }

    /* JADX INFO: renamed from: a */
    private static C4587l m8562a(AbstractC4579d abstractC4579d) {
        if (f12121b == null) {
            synchronized (C4587l.class) {
                try {
                    if (f12121b == null) {
                        f12121b = new C4587l(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12121b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m8561a(String str, boolean z) {
        if (m8499d() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(a.f12125b, str);
            contentValues.put(a.f12127d, Integer.valueOf(z ? 1 : 2));
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            if (m8564a(str)) {
                return m8499d().update(a.f12124a, contentValues, "inspect_id = ? ", new String[]{str});
            }
            return m8499d().insert(a.f12124a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m8564a(String str) {
        Cursor cursorQuery;
        if (str == null) {
            return false;
        }
        try {
            cursorQuery = m8498c().query(a.f12124a, new String[]{a.f12125b}, "inspect_id=?", new String[]{str}, null, null, null);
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
    private synchronized void m8566b(String str) {
        try {
            m8499d().delete(a.f12124a, "inspect_id = ? ", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8563a() {
        Cursor cursorQuery = null;
        long j = -1;
        try {
            try {
                cursorQuery = m8498c().query(a.f12124a, null, null, null, null, null, "update_time DESC", String.valueOf(this.f12122c));
                if (cursorQuery != null && cursorQuery.getCount() >= this.f12122c) {
                    cursorQuery.moveToLast();
                    j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                    cursorQuery.close();
                }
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
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) this.f12123d);
        if (j == 0 || j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        if (j > 0) {
            try {
                m8499d().delete(a.f12124a, "update_time<?", new String[]{String.valueOf(j)});
            } catch (Throwable unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized List<C4622au> m8565b() {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12124a, null, null, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                C4622au c4622au = new C4622au();
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex(a.f12125b));
                                if (!TextUtils.isEmpty(string)) {
                                    int i = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12127d));
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                                    c4622au.m9106a(string);
                                    c4622au.m9104a(i);
                                    c4622au.m9105a(j);
                                    arrayList.add(c4622au);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        cursorQuery.close();
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception unused2) {
                    if (cursorQuery != null) {
                    }
                    return null;
                } catch (OutOfMemoryError unused3) {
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
                } catch (Throwable unused4) {
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            }
        } catch (Exception unused5) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused6) {
            cursorQuery = null;
        } catch (Throwable unused7) {
            cursorQuery = null;
        }
        return null;
    }
}
