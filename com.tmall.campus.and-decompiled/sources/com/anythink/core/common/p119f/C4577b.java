package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p114a.C4527g;
import com.anythink.core.common.p114a.C4532l;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4577b extends C4578c<C4532l> {

    /* JADX INFO: renamed from: b */
    private static volatile C4577b f12010b;

    /* JADX INFO: renamed from: a */
    private final String f12011a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12012a = "adx_offer_tracking";

        /* JADX INFO: renamed from: b */
        public static final String f12013b = "placement_id";

        /* JADX INFO: renamed from: c */
        public static final String f12014c = "dsp_id";

        /* JADX INFO: renamed from: d */
        public static final String f12015d = "offer_id";

        /* JADX INFO: renamed from: e */
        public static final String f12016e = "tk_type";

        /* JADX INFO: renamed from: f */
        public static final String f12017f = "extra_info";

        /* JADX INFO: renamed from: g */
        public static final String f12018g = "create_time";

        /* JADX INFO: renamed from: h */
        public static final String f12019h = "CREATE TABLE IF NOT EXISTS adx_offer_tracking(placement_id TEXT ,dsp_id TEXT ,offer_id TEXT ,tk_type INTEGER ,extra_info TEXT ,create_time INTEGER)";
    }

    private C4577b(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12011a = C4577b.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public static C4577b m8492a(AbstractC4579d abstractC4579d) {
        if (f12010b == null) {
            synchronized (C4577b.class) {
                try {
                    if (f12010b == null) {
                        f12010b = new C4577b(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12010b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8495a(C4527g c4527g) {
        if (m8499d() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("placement_id", c4527g.m7858a());
            contentValues.put("dsp_id", c4527g.m7861b());
            contentValues.put("offer_id", c4527g.m7863c());
            contentValues.put(a.f12016e, Integer.valueOf(c4527g.m7865d()));
            contentValues.put(a.f12017f, c4527g.m7867e());
            contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
            return m8499d().insert(a.f12012a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[Catch: all -> 0x002c, DONT_GENERATE, PHI: r1
  0x0031: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:12:0x002f, B:17:0x0039, B:24:0x0044] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:6:0x0027, B:13:0x0031, B:21:0x003f, B:22:0x0042, B:16:0x0036), top: B:35:0x0002, inners: #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<C4527g> m8496a() {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12012a, null, "create_time >= ? ", new String[]{String.valueOf(m8494e())}, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused2) {
            cursorQuery = null;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        try {
            List<C4527g> listM8493a = m8493a(cursorQuery);
            cursorQuery.close();
            cursorQuery.close();
            return listM8493a;
        } catch (Exception unused4) {
            if (cursorQuery != null) {
            }
            return null;
        } catch (OutOfMemoryError unused5) {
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
        } catch (Throwable unused6) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4527g> m8493a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C4527g c4527g = new C4527g();
                        int columnIndex = cursor.getColumnIndex("placement_id");
                        if (columnIndex >= 0) {
                            c4527g.m7860a(cursor.getString(columnIndex));
                        }
                        int columnIndex2 = cursor.getColumnIndex("dsp_id");
                        if (columnIndex2 >= 0) {
                            c4527g.m7862b(cursor.getString(columnIndex2));
                        }
                        int columnIndex3 = cursor.getColumnIndex("offer_id");
                        if (columnIndex3 >= 0) {
                            c4527g.m7864c(cursor.getString(columnIndex3));
                        }
                        int columnIndex4 = cursor.getColumnIndex(a.f12016e);
                        if (columnIndex4 >= 0) {
                            c4527g.m7859a(cursor.getInt(columnIndex4));
                        }
                        int columnIndex5 = cursor.getColumnIndex(a.f12017f);
                        if (columnIndex5 >= 0) {
                            c4527g.m7866d(cursor.getString(columnIndex5));
                        }
                        arrayList.add(c4527g);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m8497b() {
        try {
            String str = "create_time < " + m8494e();
            if (m8499d() == null) {
                return;
            }
            m8499d().delete(a.f12012a, str, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private static long m8494e() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
