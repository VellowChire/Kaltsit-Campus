package com.smartdigimkt.p1331g3;

import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4587l;
import com.smartdigimkt.p1337h3.C18017b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17987k extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17987k f66543b;

    public C17987k(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17987k m76979a(C17980d c17980d) {
        if (f66543b == null) {
            synchronized (C17987k.class) {
                try {
                    if (f66543b == null) {
                        f66543b = new C17987k(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66543b;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: all -> 0x0048, PHI: r0 r1
  0x004d: PHI (r0v6 android.database.Cursor) = 
  (r0v2 android.database.Cursor)
  (r0v3 android.database.Cursor)
  (r0v4 android.database.Cursor)
  (r0v12 android.database.Cursor)
 binds: [B:11:0x0038, B:14:0x003e, B:22:0x004b, B:9:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r1v5 long) = (r1v2 long), (r1v3 long), (r1v4 long), (r1v11 long) binds: [B:11:0x0038, B:14:0x003e, B:22:0x004b, B:9:0x0035] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0048, blocks: (B:24:0x0050, B:23:0x004d, B:18:0x0044, B:21:0x004a, B:13:0x003b), top: B:38:0x0004, inners: #0 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m76981c() {
        Cursor cursorQuery = null;
        long j = -1;
        try {
            try {
                try {
                    cursorQuery = m76953a().query(C4587l.a.f12124a, null, null, null, null, null, "update_time DESC", String.valueOf(500));
                    if (cursorQuery != null && cursorQuery.getCount() >= 500) {
                        cursorQuery.moveToLast();
                        j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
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
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (-1627869184));
        if (j == 0 || j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        if (j > 0) {
            try {
                m76954b().delete(C4587l.a.f12124a, "update_time<?", new String[]{String.valueOf(j)});
            } catch (Throwable unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x006f, DONT_GENERATE, PHI: r1
  0x0089: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v8 android.database.Cursor)
 binds: [B:25:0x0075, B:29:0x007c, B:36:0x0087, B:22:0x0071] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {, blocks: (B:17:0x006a, B:37:0x0089, B:33:0x0082, B:34:0x0085, B:28:0x0079), top: B:51:0x0002, inners: #7 }] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList m76982d() {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4587l.a.f12124a, null, null, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                C18017b c18017b = new C18017b();
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex(C4587l.a.f12125b));
                                if (!TextUtils.isEmpty(string)) {
                                    int i = cursorQuery.getInt(cursorQuery.getColumnIndex(C4587l.a.f12127d));
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("inspect_name"));
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                                    c18017b.f66611a = string;
                                    c18017b.f66613c = i;
                                    c18017b.f66612b = string2;
                                    c18017b.f66614d = j;
                                    arrayList.add(c18017b);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        cursorQuery.close();
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception unused2) {
                } catch (OutOfMemoryError unused3) {
                    try {
                        System.gc();
                        if (cursorQuery != null) {
                        }
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable unused4) {
                    if (cursorQuery != null) {
                    }
                }
            }
        } catch (Exception unused5) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused6) {
            cursorQuery = null;
        } catch (Throwable unused7) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[Catch: all -> 0x0030, PHI: r11
  0x0038: PHI (r11v4 android.database.Cursor) = (r11v3 android.database.Cursor), (r11v5 android.database.Cursor) binds: [B:20:0x0036, B:17:0x0032] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:12:0x002b, B:21:0x0038), top: B:28:0x0002 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m76980a(String str) {
        Cursor cursorQuery;
        if (str == null) {
            return false;
        }
        try {
            cursorQuery = m76953a().query(C4587l.a.f12124a, new String[]{C4587l.a.f12125b}, "inspect_id=?", new String[]{str}, null, null, null);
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
}
