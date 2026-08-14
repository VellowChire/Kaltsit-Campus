package com.anythink.core.p212d.p214b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.AbstractC4579d;
import com.anythink.core.common.p119f.C4578c;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.p212d.p213a.C5246a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.d.b.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5255e extends C4578c<C5246a> {

    /* JADX INFO: renamed from: a */
    private static final String f18104a = "PlacementStatisticsDao";

    /* JADX INFO: renamed from: b */
    private static final int f18105b = 50;

    /* JADX INFO: renamed from: c */
    private static volatile C5255e f18106c;

    /* JADX INFO: renamed from: com.anythink.core.d.b.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f18107a = "user_value_placement";

        /* JADX INFO: renamed from: b */
        public static final String f18108b = "type";

        /* JADX INFO: renamed from: c */
        public static final String f18109c = "placement_id";

        /* JADX INFO: renamed from: d */
        public static final String f18110d = "request_id";

        /* JADX INFO: renamed from: e */
        public static final String f18111e = "network_firm_id";

        /* JADX INFO: renamed from: f */
        public static final String f18112f = "ad_source_id";

        /* JADX INFO: renamed from: g */
        public static final String f18113g = "dsp_id";

        /* JADX INFO: renamed from: h */
        public static final String f18114h = "price";

        /* JADX INFO: renamed from: i */
        public static final String f18115i = "record_time";

        /* JADX INFO: renamed from: j */
        public static final String f18116j = "ps_id";

        /* JADX INFO: renamed from: k */
        public static final String f18117k = "segment_id";

        /* JADX INFO: renamed from: l */
        public static final String f18118l = "CREATE TABLE IF NOT EXISTS user_value_placement(type INTEGER, placement_id TEXT, request_id TEXT, network_firm_id INTEGER, ad_source_id TEXT, dsp_id TEXT, price DOUBLE, record_time INTEGER, ps_id TEXT )";

        /* JADX INFO: renamed from: m */
        public static final String f18119m = "ALTER TABLE user_value_placement ADD COLUMN segment_id INTEGER";

        /* JADX INFO: renamed from: n */
        public static final String f18120n = "CREATE INDEX placement_id ON user_value_placement (placement_id)";
    }

    private C5255e(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
    }

    /* JADX INFO: renamed from: a */
    public static C5255e m15045a() {
        if (f18106c == null) {
            synchronized (C5255e.class) {
                try {
                    if (f18106c == null) {
                        f18106c = new C5255e(C4580e.m8507a(C4569s.m8182b().m8317g()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18106c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m15049a(C5246a c5246a) {
        int iM14985k = c5246a.m14985k();
        Cursor cursor = null;
        try {
            String strM14984j = c5246a.m14984j();
            String strM14970b = c5246a.m14970b();
            SQLiteDatabase sQLiteDatabaseM8499d = m8499d();
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(iM14985k));
            contentValues.put("placement_id", strM14984j);
            contentValues.put("request_id", strM14970b);
            contentValues.put("ad_source_id", c5246a.m14976d());
            contentValues.put("network_firm_id", Integer.valueOf(c5246a.m14973c()));
            contentValues.put("dsp_id", c5246a.m14978e());
            contentValues.put(a.f18114h, Double.valueOf(c5246a.m14980f()));
            contentValues.put(a.f18115i, Long.valueOf(c5246a.m14981g()));
            contentValues.put("ps_id", c5246a.m14982h());
            contentValues.put("segment_id", Integer.valueOf(c5246a.m14965a()));
            Cursor cursorQuery = m8498c().query(a.f18107a, new String[]{"placement_id", "request_id"}, "placement_id=? AND request_id=? AND type=?", new String[]{strM14984j, strM14970b, String.valueOf(iM14985k)}, null, null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                Cursor cursorQuery2 = sQLiteDatabaseM8499d.query(a.f18107a, new String[]{a.f18115i}, "type = ? AND placement_id = ?", new String[]{String.valueOf(iM14985k), strM14984j}, null, null, "record_time ASC");
                try {
                    if (cursorQuery2.getCount() > 50) {
                        long j = cursorQuery2.moveToNext() ? cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow(a.f18115i)) : 0L;
                        if (j != 0) {
                            sQLiteDatabaseM8499d.delete(a.f18107a, "record_time = ?", new String[]{String.valueOf(j)});
                        }
                    }
                    sQLiteDatabaseM8499d.insertOrThrow(a.f18107a, null, contentValues);
                    cursorQuery2.close();
                    return;
                } catch (Exception unused) {
                    cursor = cursorQuery2;
                    if (cursor != null) {
                        cursor.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            cursorQuery.close();
            m8499d().update(a.f18107a, contentValues, "placement_id = ? AND request_id = ? AND type = ?", new String[]{strM14984j, strM14970b, String.valueOf(iM14985k)});
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m15046a(String str, String str2, int i) {
        Cursor cursorQuery = m8498c().query(a.f18107a, new String[]{"placement_id", "request_id"}, "placement_id=? AND request_id=? AND type=?", new String[]{str, str2, String.valueOf(i)}, null, null, null);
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
    public final synchronized List<C5246a> m15048a(String str, int i, long j, int i2) {
        ArrayList arrayList;
        String str2;
        String[] strArr;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            if (i == -1) {
                str2 = "placement_id = ? AND record_time > ? AND price > ?";
                strArr = new String[]{str, String.valueOf(j), "0"};
            } else {
                str2 = "placement_id = ? AND segment_id = ? AND record_time > ? AND price > ?";
                strArr = new String[]{str, String.valueOf(i), String.valueOf(j), "0"};
            }
            cursorQuery = m8498c().query(a.f18107a, null, str2, strArr, null, null, null, String.valueOf(i2));
            while (cursorQuery.moveToNext()) {
                arrayList.add(m15044a(cursorQuery));
            }
            cursorQuery.close();
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<C5246a> m15047a(int i, String str, int i2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            ArrayList arrayList = new ArrayList();
            cursorQuery = m8498c().query(a.f18107a, null, "type = ? AND placement_id = ?", new String[]{String.valueOf(i), str}, null, null, "record_time DESC", String.valueOf(i2));
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(m15044a(cursorQuery));
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5246a m15044a(Cursor cursor) {
        C5246a c5246a = new C5246a();
        int i = cursor.getInt(cursor.getColumnIndexOrThrow("type"));
        String string = cursor.getString(cursor.getColumnIndexOrThrow("placement_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("request_id"));
        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("network_firm_id"));
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("ad_source_id"));
        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("dsp_id"));
        double d = cursor.getDouble(cursor.getColumnIndexOrThrow(a.f18114h));
        long j = cursor.getLong(cursor.getColumnIndexOrThrow(a.f18115i));
        String string5 = cursor.getString(cursor.getColumnIndexOrThrow("ps_id"));
        int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("segment_id"));
        c5246a.m14974c(i);
        c5246a.m14979e(string);
        c5246a.m14969a(string2);
        c5246a.m14971b(i2);
        c5246a.m14972b(string3);
        c5246a.m14975c(string4);
        c5246a.m14966a(d);
        c5246a.m14968a(j);
        c5246a.m14977d(string5);
        c5246a.m14967a(i3);
        return c5246a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m15050a(String str) {
        try {
            m8499d().delete(a.f18107a, "placement_id = ?", new String[]{str});
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized double[] m15051a(String[] strArr, String str) {
        double[] dArr;
        try {
            dArr = new double[2];
            Cursor cursorQuery = null;
            try {
                cursorQuery = m8498c().query(str, strArr, null, null, null, null, null, null);
                if (cursorQuery.moveToNext()) {
                    dArr[0] = cursorQuery.getDouble(0);
                    dArr[1] = cursorQuery.getInt(1);
                }
            } catch (Exception unused) {
                if (cursorQuery != null) {
                }
                return dArr;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
            cursorQuery.close();
        } catch (Throwable th2) {
            throw th2;
        }
        return dArr;
    }
}
