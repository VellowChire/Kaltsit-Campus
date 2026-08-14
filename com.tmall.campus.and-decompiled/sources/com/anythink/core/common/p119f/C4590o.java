package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p121h.C4634bf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.o */
/* JADX INFO: loaded from: classes2.dex */
public class C4590o extends C4578c<C4634bf> {

    /* JADX INFO: renamed from: b */
    private static C4590o f12146b;

    /* JADX INFO: renamed from: a */
    private final String f12147a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12148a = "offer_action_record";

        /* JADX INFO: renamed from: b */
        public static final String f12149b = "adsource_id";

        /* JADX INFO: renamed from: c */
        public static final String f12150c = "type";

        /* JADX INFO: renamed from: d */
        public static final String f12151d = "unit_id";

        /* JADX INFO: renamed from: e */
        public static final String f12152e = "click_count";

        /* JADX INFO: renamed from: f */
        public static final String f12153f = "show_count";

        /* JADX INFO: renamed from: g */
        public static final String f12154g = "expire_time";

        /* JADX INFO: renamed from: h */
        public static final String f12155h = "CREATE TABLE IF NOT EXISTS offer_action_record(adsource_id TEXT ,type INTEGER ,unit_id TEXT ,click_count INTEGER ,show_count INTEGER ,expire_time INTEGER )";
    }

    private C4590o(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12147a = C4590o.class.getName();
    }

    /* JADX INFO: renamed from: a */
    private static C4590o m8576a(AbstractC4579d abstractC4579d) {
        if (f12146b == null) {
            synchronized (C4590o.class) {
                try {
                    if (f12146b == null) {
                        f12146b = new C4590o(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12146b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8580a(int i, String str, int i2, int i3) {
        C4634bf c4634bfM8577a = m8577a(i, str);
        if (c4634bfM8577a != null) {
            c4634bfM8577a.m9231b(c4634bfM8577a.m9233d() + i2);
            c4634bfM8577a.m9228a(c4634bfM8577a.m9232c() + i3);
            m8575a(c4634bfM8577a);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8581a(int i, String str, long j) {
        C4634bf c4634bfM8577a = m8577a(i, str);
        if (c4634bfM8577a != null) {
            c4634bfM8577a.m9229a(j);
            m8575a(c4634bfM8577a);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4634bf> m8578a(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(a.f12148a, null, "type = ? and expire_time > ?", new String[]{String.valueOf(i), String.valueOf(System.currentTimeMillis())}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    while (cursorQuery.moveToNext()) {
                        C4634bf c4634bf = new C4634bf(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                        c4634bf.m9231b(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12152e)));
                        c4634bf.m9228a(cursorQuery.getInt(cursorQuery.getColumnIndex("show_count")));
                        c4634bf.m9229a(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12154g)));
                        arrayList.add(c4634bf);
                    }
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
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4634bf> m8579a(List<String> list, int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        m8584b(list.size());
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = new String[list.size() + 2];
                list.toArray(strArr);
                strArr[list.size()] = String.valueOf(i);
                strArr[list.size() + 1] = String.valueOf(System.currentTimeMillis());
                cursorQuery = m8498c().query(a.f12148a, null, "adsource_id IN (" + m8584b(list.size()) + ") and type = ? and expire_time > ?", strArr, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    while (cursorQuery.moveToNext()) {
                        C4634bf c4634bf = new C4634bf(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                        c4634bf.m9231b(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12152e)));
                        c4634bf.m9228a(cursorQuery.getInt(cursorQuery.getColumnIndex("show_count")));
                        c4634bf.m9229a(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12154g)));
                        arrayList.add(c4634bf);
                    }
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
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static String m8584b(int i) {
        if (i <= 0) {
            throw new RuntimeException("No placeholders");
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m8575a(C4634bf c4634bf) {
        if (m8499d() == null || c4634bf == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(c4634bf.m9234e()));
            contentValues.put("unit_id", c4634bf.m9227a());
            contentValues.put(a.f12152e, Integer.valueOf(c4634bf.m9233d()));
            contentValues.put("show_count", Integer.valueOf(c4634bf.m9232c()));
            contentValues.put(a.f12154g, Long.valueOf(c4634bf.m9230b()));
            return m8499d().update(a.f12148a, contentValues, "type = ? and unit_id = ?", new String[]{String.valueOf(c4634bf.m9234e()), c4634bf.m9227a()});
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized long m8583b(String str, int i, String str2) {
        try {
            if (m8499d() == null) {
                return -1L;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("adsource_id", str);
                contentValues.put("type", Integer.valueOf(i));
                contentValues.put("unit_id", str2);
                C4634bf c4634bfM8577a = m8577a(i, str2);
                if (c4634bfM8577a != null) {
                    contentValues.put(a.f12152e, Integer.valueOf(c4634bfM8577a.m9233d()));
                    contentValues.put("show_count", Integer.valueOf(c4634bfM8577a.m9232c()));
                    contentValues.put(a.f12154g, Long.valueOf(c4634bfM8577a.m9230b()));
                } else {
                    contentValues.put(a.f12152e, (Integer) 0);
                    contentValues.put("show_count", (Integer) 0);
                    contentValues.put(a.f12154g, (Integer) (-1));
                }
                return m8499d().insert(a.f12148a, null, contentValues);
            } catch (Exception unused) {
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[Catch: all -> 0x005e, PHI: r1
  0x006a: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:19:0x0068, B:24:0x0072, B:31:0x007d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:9:0x0059, B:15:0x0062, B:20:0x006a, B:28:0x0078, B:29:0x007b, B:23:0x006f), top: B:42:0x0002, inners: #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized C4634bf m8577a(int i, String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12148a, null, "type=? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        C4634bf c4634bf = new C4634bf(i, str);
                        c4634bf.m9231b(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12152e)));
                        c4634bf.m9228a(cursorQuery.getInt(cursorQuery.getColumnIndex("show_count")));
                        c4634bf.m9229a(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12154g)));
                        cursorQuery.close();
                        cursorQuery.close();
                        return c4634bf;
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

    /* JADX INFO: renamed from: b */
    private boolean m8585b(int i, String str) {
        Cursor cursorQuery = m8498c().query(a.f12148a, null, "type = ? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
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

    /* JADX INFO: renamed from: c */
    private boolean m8586c(String str, int i, String str2) {
        Cursor cursorQuery = m8498c().query(a.f12148a, null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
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
    private synchronized void m8582a(String str, int i, String str2) {
        try {
            Cursor cursorQuery = m8498c().query(a.f12148a, null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                m8583b(str, i, str2);
            } else {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
