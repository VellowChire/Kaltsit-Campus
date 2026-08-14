package com.smartdigimkt.p1331g3;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p119f.C4590o;
import com.smartdigimkt.p1343i3.C18077f;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17992p extends AbstractC17978b {

    /* JADX INFO: renamed from: c */
    public static C17992p f66553c;

    /* JADX INFO: renamed from: b */
    public final String f66554b;

    public C17992p(C17980d c17980d) {
        super(c17980d);
        this.f66554b = C17992p.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public static C17992p m76988a(C17980d c17980d) {
        if (f66553c == null) {
            synchronized (C17992p.class) {
                try {
                    if (f66553c == null) {
                        f66553c = new C17992p(c17980d);
                    }
                } finally {
                }
            }
        }
        return f66553c;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m76995b(int i, String str, String str2) {
        C19202e.m78157a().m78165c(new RunnableC17990n(this, str, i, str2));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C18077f m76989a(int i, C18077f c18077f, String str, int i2, int i3) {
        if (c18077f == null) {
            try {
                c18077f = m76991a(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c18077f != null) {
            c18077f.f66992e += i2;
            c18077f.f66991d += i3;
            m76994a(c18077f);
        }
        return c18077f;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C18077f m76990a(int i, C18077f c18077f, String str, long j) {
        if (c18077f == null) {
            try {
                c18077f = m76991a(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c18077f != null) {
            c18077f.f66990c = j;
            m76994a(c18077f);
        }
        return c18077f;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[Catch: all -> 0x007b, PHI: r1
  0x0080: PHI (r1v5 android.database.Cursor) = 
  (r1v2 android.database.Cursor)
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v6 android.database.Cursor)
 binds: [B:15:0x006b, B:18:0x0071, B:26:0x007e, B:13:0x0068] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x0001, B:27:0x0080, B:22:0x0077, B:25:0x007d, B:17:0x006e), top: B:32:0x0001, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList m76992a(int i) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = m76953a().query(C4590o.a.f12148a, null, "type = ?", new String[]{String.valueOf(i)}, null, null, null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        while (cursorQuery.moveToNext()) {
                            C18077f c18077f = new C18077f(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                            c18077f.f66992e = cursorQuery.getInt(cursorQuery.getColumnIndex(C4590o.a.f12152e));
                            c18077f.f66991d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_count"));
                            c18077f.f66990c = cursorQuery.getLong(cursorQuery.getColumnIndex(C4590o.a.f12154g));
                            arrayList.add(c18077f);
                        }
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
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
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76994a(C18077f c18077f) {
        if (m76954b() != null) {
            C19202e.m78157a().m78165c(new RunnableC17991o(this, c18077f));
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76993a(int i, String str, String str2) {
        try {
            if (m76954b() == null) {
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("adsource_id", str);
                contentValues.put("type", Integer.valueOf(i));
                contentValues.put("unit_id", str2);
                C18077f c18077fM76991a = m76991a(i, str2);
                if (c18077fM76991a != null) {
                    contentValues.put(C4590o.a.f12152e, Integer.valueOf(c18077fM76991a.f66992e));
                    contentValues.put("show_count", Integer.valueOf(c18077fM76991a.f66991d));
                    contentValues.put(C4590o.a.f12154g, Long.valueOf(c18077fM76991a.f66990c));
                } else {
                    contentValues.put(C4590o.a.f12152e, (Integer) 0);
                    contentValues.put("show_count", (Integer) 0);
                    contentValues.put(C4590o.a.f12154g, (Integer) (-1));
                }
                m76954b().insert(C4590o.a.f12148a, null, contentValues);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077 A[Catch: all -> 0x0059, PHI: r1
  0x0077: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:19:0x0063, B:23:0x006a, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:9:0x0054, B:15:0x005d, B:31:0x0077, B:27:0x0070, B:28:0x0073, B:22:0x0067), top: B:40:0x0002, inners: #7 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C18077f m76991a(int i, String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m76953a().query(C4590o.a.f12148a, null, "type=? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        C18077f c18077f = new C18077f(i, str);
                        c18077f.f66992e = cursorQuery.getInt(cursorQuery.getColumnIndex(C4590o.a.f12152e));
                        c18077f.f66991d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_count"));
                        c18077f.f66990c = cursorQuery.getLong(cursorQuery.getColumnIndex(C4590o.a.f12154g));
                        cursorQuery.close();
                        cursorQuery.close();
                        return c18077f;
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
