package com.anythink.core.common.p119f;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.provider.BaseColumns;
import android.util.Pair;
import com.anythink.core.common.p121h.C4664f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p102a.C4440b;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4576a extends C4578c<C4664f> {

    /* JADX INFO: renamed from: a */
    public static final String f11971a = "1";

    /* JADX INFO: renamed from: b */
    public static final String f11972b = "2";

    /* JADX INFO: renamed from: c */
    public static final String f11973c = "3";

    /* JADX INFO: renamed from: d */
    public static final String f11974d = "4";

    /* JADX INFO: renamed from: g */
    private static volatile C4576a f11975g;

    /* JADX INFO: renamed from: f */
    private final String f11976f;

    /* JADX INFO: renamed from: com.anythink.core.common.f.a$a */
    public static class a implements BaseColumns {

        /* JADX INFO: renamed from: a */
        public static final String f11989a = "ad_frequency";

        /* JADX INFO: renamed from: b */
        public static final String f11990b = "event_type";

        /* JADX INFO: renamed from: c */
        public static final String f11991c = "app";

        /* JADX INFO: renamed from: d */
        public static final String f11992d = "format";

        /* JADX INFO: renamed from: e */
        public static final String f11993e = "network_id";

        /* JADX INFO: renamed from: f */
        public static final String f11994f = "network_format";

        /* JADX INFO: renamed from: g */
        public static final String f11995g = "placement_id";

        /* JADX INFO: renamed from: h */
        public static final String f11996h = "source_id";

        /* JADX INFO: renamed from: i */
        public static final String f11997i = "extra";

        /* JADX INFO: renamed from: j */
        public static final String f11998j = "month";

        /* JADX INFO: renamed from: k */
        public static final String f11999k = "day";

        /* JADX INFO: renamed from: l */
        public static final String f12000l = "hour";

        /* JADX INFO: renamed from: m */
        public static final String f12001m = "time_stamp";

        /* JADX INFO: renamed from: n */
        public static final String f12002n = "req_num";

        /* JADX INFO: renamed from: o */
        public static final String f12003o = "rule_id";

        /* JADX INFO: renamed from: p */
        public static final String f12004p = "fail_count";

        /* JADX INFO: renamed from: q */
        public static final String f12005q = "next_req_timestamp";

        /* JADX INFO: renamed from: r */
        public static final String f12006r = "CREATE TABLE IF NOT EXISTS ad_frequency(_id INTEGER PRIMARY KEY AUTOINCREMENT ,event_type TEXT ,app TEXT ,network_id TEXT ,format TEXT ,network_format TEXT ,placement_id TEXT ,source_id TEXT ,extra TEXT ,month INTEGER ,day INTEGER ,hour INTEGER , req_num INTEGER , time_stamp INTEGER)";

        /* JADX INFO: renamed from: s */
        public static final String f12007s = "ALTER TABLE ad_frequency ADD COLUMN rule_id INTEGER;";

        /* JADX INFO: renamed from: t */
        public static final String f12008t = "ALTER TABLE ad_frequency ADD COLUMN fail_count INTEGER;";

        /* JADX INFO: renamed from: u */
        public static final String f12009u = "ALTER TABLE ad_frequency ADD COLUMN next_req_timestamp INTEGER;";
    }

    private C4576a(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f11976f = "AdFrequencyDao";
    }

    /* JADX INFO: renamed from: a */
    public static C4576a m8471a(AbstractC4579d abstractC4579d) {
        if (f11975g == null) {
            synchronized (C4576a.class) {
                try {
                    if (f11975g == null) {
                        f11975g = new C4576a(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11975g;
    }

    /* JADX INFO: renamed from: a */
    public final void m8481a(final C4664f c4664f) {
        try {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.f.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4576a.this.m8486b(c4664f);
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8486b(C4664f c4664f) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(a.f11990b, "2");
                    contentValues.put("app", c4664f.m10009j());
                    contentValues.put("placement_id", c4664f.m10003d());
                    contentValues.put("network_id", c4664f.m9999b());
                    contentValues.put("format", c4664f.m10002c());
                    contentValues.put(a.f11994f, c4664f.m10010k());
                    contentValues.put(a.f11996h, c4664f.m10004e());
                    contentValues.put(a.f11998j, Integer.valueOf(c4664f.m10005f()));
                    contentValues.put(a.f11999k, Integer.valueOf(c4664f.m10006g()));
                    contentValues.put(a.f12000l, Integer.valueOf(c4664f.m10007h()));
                    contentValues.put(a.f12001m, Long.valueOf(c4664f.m10008i()));
                    m8499d().insert(a.f11989a, null, contentValues);
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C4664f> m8479a(String str, String str2) {
        List<C4664f> listM8472a;
        Cursor cursorQuery;
        synchronized (this) {
            Date date = new Date();
            listM8472a = null;
            try {
                cursorQuery = m8498c().query(a.f11989a, null, String.format("event_type = ? and %s = ? and month = ? and day = ?", str2), new String[]{"2", str, C4440b.m7318a(date), C4440b.m7322b(date)}, null, null, null);
                try {
                    listM8472a = m8472a(cursorQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        return listM8472a;
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        }
        return listM8472a;
    }

    /* JADX INFO: renamed from: b */
    public final List<C4664f> m8485b(String str, String str2) {
        List<C4664f> listM8472a;
        Cursor cursorQuery;
        synchronized (this) {
            Date date = new Date();
            listM8472a = null;
            try {
                cursorQuery = m8498c().query(a.f11989a, null, String.format("event_type = ? and %s = ? and month = ? and day = ? and hour = ?", str2), new String[]{"2", str, C4440b.m7318a(date), C4440b.m7322b(date), C4440b.m7325c(date)}, null, null, null);
                try {
                    listM8472a = m8472a(cursorQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        return listM8472a;
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        }
        return listM8472a;
    }

    /* JADX INFO: renamed from: c */
    public final C4664f m8488c(String str, String str2) {
        C4664f c4664f;
        Cursor cursorRawQuery;
        synchronized (this) {
            try {
                cursorRawQuery = m8498c().rawQuery(String.format("select * from ad_frequency where event_type = '2' and %s = '" + str + "' order by time_stamp DESC limit 1", str2), null);
            } catch (Throwable th) {
                th = th;
                cursorRawQuery = null;
            }
            try {
                List<C4664f> listM8472a = m8472a(cursorRawQuery);
                c4664f = listM8472a.isEmpty() ? null : listM8472a.get(0);
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    if (cursorRawQuery != null) {
                    }
                    return c4664f;
                } finally {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            }
        }
        return c4664f;
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: a */
    private static List<C4664f> m8472a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(new C4664f(cursor.getString(cursor.getColumnIndex(a.f11990b)), cursor.getString(cursor.getColumnIndex("app")), cursor.getString(cursor.getColumnIndex("network_id")), cursor.getString(cursor.getColumnIndex("format")), cursor.getString(cursor.getColumnIndex(a.f11994f)), cursor.getString(cursor.getColumnIndex("placement_id")), cursor.getString(cursor.getColumnIndex(a.f11996h)), cursor.getInt(cursor.getColumnIndex(a.f11998j)), cursor.getInt(cursor.getColumnIndex(a.f11999k)), cursor.getInt(cursor.getColumnIndex(a.f12000l)), cursor.getLong(cursor.getColumnIndex(a.f12001m))));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m8483a(String str, String str2, int i, long j) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(a.f12002n, Integer.valueOf(i));
                    contentValues.put(a.f12001m, Long.valueOf(j));
                    m8499d().update(a.f11989a, contentValues, String.format("event_type = ? and %s = ?", str2), new String[]{"1", str});
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8487b(final String str, final String str2, final int i, final long j) {
        try {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.f.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4576a.this.m8490d(str, str2) != null) {
                        C4576a.this.m8483a(str, str2, i, j);
                    } else {
                        C4576a.this.m8489c(str, str2, i, j);
                    }
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8489c(String str, String str2, int i, long j) {
        byte b;
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(a.f11990b, "1");
                    contentValues.put(a.f12002n, Integer.valueOf(i));
                    contentValues.put(a.f12001m, Long.valueOf(j));
                    switch (str2.hashCode()) {
                        case -1928631512:
                            b = !str2.equals(a.f11994f) ? (byte) -1 : (byte) 3;
                            break;
                        case -1698410561:
                            if (str2.equals(a.f11996h)) {
                                b = 5;
                                break;
                            }
                            break;
                        case -1268779017:
                            if (str2.equals("format")) {
                                b = 1;
                                break;
                            }
                            break;
                        case -478232372:
                            if (str2.equals("network_id")) {
                                b = 2;
                                break;
                            }
                            break;
                        case 96801:
                            if (str2.equals("app")) {
                                b = 0;
                                break;
                            }
                            break;
                        case 1224358069:
                            if (str2.equals("placement_id")) {
                                b = 4;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b == 0) {
                        contentValues.put("app", str);
                    } else if (b == 1) {
                        contentValues.put("format", str);
                    } else if (b == 2) {
                        contentValues.put("network_id", str);
                    } else if (b == 3) {
                        contentValues.put(a.f11994f, str);
                    } else if (b == 4) {
                        contentValues.put("placement_id", str);
                    } else if (b == 5) {
                        contentValues.put(a.f11996h, str);
                    }
                    m8499d().insert(a.f11989a, null, contentValues);
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: d */
    public final C4664f m8490d(String str, String str2) {
        C4664f c4664f;
        C4664f c4664f2;
        synchronized (this) {
            Cursor cursor = null;
            c4664f2 = null;
            try {
                Cursor cursorQuery = m8498c().query(a.f11989a, null, String.format("event_type = ? and %s = ?", str2), new String[]{"1", str}, null, null, null, "1");
                while (cursorQuery.moveToNext()) {
                    try {
                        c4664f2 = new C4664f(cursorQuery.getString(cursorQuery.getColumnIndex(a.f11990b)), cursorQuery.getString(cursorQuery.getColumnIndex(str2)), str2, cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12001m)), cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12002n)));
                    } catch (Throwable th) {
                        th = th;
                        C4664f c4664f3 = c4664f2;
                        cursor = cursorQuery;
                        c4664f = c4664f3;
                        try {
                            th.printStackTrace();
                            c4664f2 = c4664f;
                        } finally {
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    }
                }
                cursorQuery.close();
            } catch (Throwable th2) {
                th = th2;
                c4664f = null;
            }
        }
        return c4664f2;
    }

    /* JADX INFO: renamed from: e */
    public final void m8491e(String str, String str2) {
        synchronized (this) {
            try {
                if (m8499d() == null) {
                } else {
                    m8499d().delete(a.f11989a, "event_type = ? and month != ? or day != ?", new String[]{"2", str, str2});
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8482a(final C4664f c4664f, final boolean z) {
        if (c4664f == null) {
            return;
        }
        try {
            C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.f.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        C4576a.m8473a(C4576a.this, c4664f);
                    } else {
                        C4576a.m8475b(C4576a.this, c4664f);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8477c(C4664f c4664f) {
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.f11990b, c4664f.m9995a());
                contentValues.put(a.f12003o, Integer.valueOf(c4664f.m10011l()));
                contentValues.put(a.f11996h, c4664f.m10004e());
                contentValues.put(a.f12001m, Long.valueOf(c4664f.m10008i()));
                contentValues.put(a.f12005q, Long.valueOf(c4664f.m10013n()));
                contentValues.put(a.f12004p, Integer.valueOf(c4664f.m10012m()));
                contentValues.put(a.f12002n, Integer.valueOf(c4664f.f13234a));
                m8499d().insert(a.f11989a, null, contentValues);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m8478d(C4664f c4664f) {
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.f12001m, Long.valueOf(c4664f.m10008i()));
                contentValues.put(a.f12005q, Long.valueOf(c4664f.m10013n()));
                contentValues.put(a.f12004p, Integer.valueOf(c4664f.m10012m()));
                contentValues.put(a.f12002n, Integer.valueOf(c4664f.f13234a));
                m8499d().update(a.f11989a, contentValues, String.format("%s = ? and %s = ? and %s = ?", a.f11990b, a.f11996h, a.f12003o), new String[]{c4664f.m9995a(), c4664f.m10004e(), String.valueOf(c4664f.m10011l())});
            } catch (Throwable unused) {
            }
        }
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: a */
    public final List<C4664f> m8480a(List<Pair<String, String>> list, int i) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Pair<String, String[]> pairM8476c = m8476c(list);
                cursorQuery = i > 0 ? m8498c().query(a.f11989a, null, (String) pairM8476c.first, (String[]) pairM8476c.second, null, null, "time_stamp DESC", String.valueOf(i)) : m8498c().query(a.f11989a, null, (String) pairM8476c.first, (String[]) pairM8476c.second, null, null, "time_stamp DESC", null);
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(a.f11990b));
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12001m));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12002n));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(a.f11996h));
                        int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12003o));
                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12004p));
                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12005q));
                        C4664f c4664f = new C4664f(string, string2, a.f11996h, j, i2);
                        c4664f.m9996a(i3);
                        c4664f.m10000b(i4);
                        c4664f.m10001b(j2);
                        arrayList.add(c4664f);
                    } catch (Throwable unused) {
                        if (cursorQuery != null) {
                        }
                        return arrayList;
                    }
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m8484a(final List<Pair<String, String>> list) {
        C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.f.a.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this) {
                    try {
                        Pair pairM8476c = C4576a.m8476c((List<Pair<String, String>>) list);
                        C4576a.this.m8499d().delete(a.f11989a, (String) pairM8476c.first, (String[]) pairM8476c.second);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static Pair<String, String[]> m8476c(List<Pair<String, String>> list) {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        if (list == null || list.isEmpty()) {
            strArr = null;
        } else {
            strArr = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                Pair<String, String> pair = list.get(i);
                sb.append((String) pair.first);
                if (i != list.size() - 1) {
                    sb.append(" and ");
                }
                strArr[i] = (String) pair.second;
            }
        }
        return new Pair<>(sb.toString(), strArr);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8473a(C4576a c4576a, C4664f c4664f) {
        synchronized (c4576a) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.f12001m, Long.valueOf(c4664f.m10008i()));
                contentValues.put(a.f12005q, Long.valueOf(c4664f.m10013n()));
                contentValues.put(a.f12004p, Integer.valueOf(c4664f.m10012m()));
                contentValues.put(a.f12002n, Integer.valueOf(c4664f.f13234a));
                c4576a.m8499d().update(a.f11989a, contentValues, String.format("%s = ? and %s = ? and %s = ?", a.f11990b, a.f11996h, a.f12003o), new String[]{c4664f.m9995a(), c4664f.m10004e(), String.valueOf(c4664f.m10011l())});
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8475b(C4576a c4576a, C4664f c4664f) {
        synchronized (c4576a) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.f11990b, c4664f.m9995a());
                contentValues.put(a.f12003o, Integer.valueOf(c4664f.m10011l()));
                contentValues.put(a.f11996h, c4664f.m10004e());
                contentValues.put(a.f12001m, Long.valueOf(c4664f.m10008i()));
                contentValues.put(a.f12005q, Long.valueOf(c4664f.m10013n()));
                contentValues.put(a.f12004p, Integer.valueOf(c4664f.m10012m()));
                contentValues.put(a.f12002n, Integer.valueOf(c4664f.f13234a));
                c4576a.m8499d().insert(a.f11989a, null, contentValues);
            } catch (Throwable unused) {
            }
        }
    }
}
