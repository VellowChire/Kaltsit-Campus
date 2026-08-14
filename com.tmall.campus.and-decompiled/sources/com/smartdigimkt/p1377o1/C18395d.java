package com.smartdigimkt.p1377o1;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4592q;
import com.smartdigimkt.p1301c0.C17584a;
import com.smartdigimkt.p1301c0.C17585b;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1361l3.C18190a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.o1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18395d {

    /* JADX INFO: renamed from: d */
    public static volatile C18395d f68085d;

    /* JADX INFO: renamed from: a */
    public final Context f68086a;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f68088c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final SimpleDateFormat f68087b = new SimpleDateFormat("yyyyMMdd");

    public C18395d(Context context) {
        this.f68086a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18395d m77391a(Context context) {
        if (f68085d == null) {
            synchronized (C18395d.class) {
                try {
                    if (f68085d == null) {
                        f68085d = new C18395d(context);
                    }
                } finally {
                }
            }
        }
        return f68085d;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc A[Catch: all -> 0x00b2, DONT_GENERATE, PHI: r3
  0x00cc: PHI (r3v9 android.database.Cursor) = 
  (r3v6 android.database.Cursor)
  (r3v7 android.database.Cursor)
  (r3v8 android.database.Cursor)
  (r3v15 android.database.Cursor)
 binds: [B:23:0x00b8, B:27:0x00bf, B:34:0x00ca, B:20:0x00b4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {, blocks: (B:15:0x00ac, B:35:0x00cc, B:31:0x00c5, B:32:0x00c8, B:26:0x00bc), top: B:53:0x002f, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C17630c m77392a(C18190a c18190a) {
        C17630c c17630c;
        Cursor cursorQuery;
        String str = this.f68087b.format(new Date(System.currentTimeMillis()));
        C17630c c17630c2 = (C17630c) this.f68088c.get(c18190a.f66765a);
        if (c17630c2 == null) {
            Context context = this.f68086a;
            if (C17584a.f65238b == null) {
                C17584a.f65238b = new C17584a(context);
            }
            C17584a c17584a = C17584a.f65238b;
            String str2 = c18190a.f66765a;
            synchronized (c17584a) {
                c17630c = null;
                try {
                    cursorQuery = C17585b.m76561a(c17584a.f65239a).getReadableDatabase().query("my_offer_cap_pacing", null, "offer_id = ?", new String[]{str2}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                cursorQuery.moveToNext();
                                C17630c c17630c3 = new C17630c();
                                c17630c3.f65383a = cursorQuery.getString(cursorQuery.getColumnIndex("offer_id"));
                                c17630c3.f65386d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_num"));
                                c17630c3.f65387e = cursorQuery.getLong(cursorQuery.getColumnIndex(C4592q.a.f12179i));
                                c17630c3.f65388f = cursorQuery.getString(cursorQuery.getColumnIndex("record_date"));
                                c17630c3.f65384b = cursorQuery.getInt(cursorQuery.getColumnIndex("offer_cap"));
                                c17630c3.f65385c = cursorQuery.getLong(cursorQuery.getColumnIndex("offer_pacing"));
                                cursorQuery.close();
                                cursorQuery.close();
                                c17630c = c17630c3;
                            }
                        } catch (Exception unused) {
                        } catch (OutOfMemoryError unused2) {
                            try {
                                System.gc();
                                if (cursorQuery != null) {
                                }
                            } finally {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        } catch (Throwable unused3) {
                            if (cursorQuery != null) {
                            }
                        }
                    }
                } catch (Exception unused4) {
                    cursorQuery = null;
                } catch (OutOfMemoryError unused5) {
                    cursorQuery = null;
                } catch (Throwable unused6) {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                }
            }
            if (c17630c == null) {
                c17630c2 = new C17630c();
                c17630c2.f65383a = c18190a.f66765a;
                c17630c2.f65384b = c18190a.f67599o0;
                c17630c2.f65385c = c18190a.f67600p0;
                c17630c2.f65387e = 0L;
                c17630c2.f65386d = 0;
                c17630c2.f65388f = str;
            } else {
                c17630c2 = c17630c;
            }
            this.f68088c.put(c18190a.f66765a, c17630c2);
        }
        if (!TextUtils.equals(str, c17630c2.f65388f)) {
            c17630c2.f65388f = str;
            c17630c2.f65386d = 0;
        }
        return c17630c2;
    }
}
