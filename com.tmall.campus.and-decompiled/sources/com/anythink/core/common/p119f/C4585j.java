package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p121h.C4613al;
import com.anythink.core.common.p121h.C4614am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.f.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4585j extends C4578c<C4613al> {

    /* JADX INFO: renamed from: a */
    private static final String f12094a = "j";

    /* JADX INFO: renamed from: b */
    private static volatile C4585j f12095b;

    /* JADX INFO: renamed from: com.anythink.core.common.f.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final String f12096a = "dyn_wf_ad_source_filter";

        /* JADX INFO: renamed from: b */
        static final String f12097b = "placement_id";

        /* JADX INFO: renamed from: c */
        static final String f12098c = "ad_source_id";

        /* JADX INFO: renamed from: d */
        static final String f12099d = "request_id";

        /* JADX INFO: renamed from: e */
        static final String f12100e = "expired_timestamp";

        /* JADX INFO: renamed from: f */
        static final String f12101f = "match_error_code";

        /* JADX INFO: renamed from: g */
        public static final String f12102g = "CREATE TABLE IF NOT EXISTS dyn_wf_ad_source_filter(placement_id TEXT ,ad_source_id TEXT ,request_id TEXT ,match_error_code TEXT ,expired_timestamp INTEGER)";

        /* JADX INFO: renamed from: h */
        public static final String f12103h = "CREATE INDEX IF NOT EXISTS idx_placement_id ON dyn_wf_ad_source_filter(placement_id)";

        /* JADX INFO: renamed from: i */
        public static final String f12104i = "CREATE INDEX IF NOT EXISTS idx_ad_source_id ON dyn_wf_ad_source_filter(ad_source_id)";

        /* JADX INFO: renamed from: j */
        public static final String f12105j = "CREATE INDEX IF NOT EXISTS idx_ad_request_id ON dyn_wf_ad_source_filter(request_id)";

        /* JADX INFO: renamed from: k */
        public static final String f12106k = "CREATE INDEX IF NOT EXISTS idx_expired_timestamp ON dyn_wf_ad_source_filter(expired_timestamp)";

        /* JADX INFO: renamed from: l */
        public static final String f12107l = "CREATE INDEX IF NOT EXISTS idx_match_error_code ON dyn_wf_ad_source_filter(match_error_code)";
    }

    private C4585j(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
    }

    /* JADX INFO: renamed from: a */
    public static C4585j m8550a(Context context) {
        if (f12095b == null) {
            synchronized (C4585j.class) {
                try {
                    if (f12095b == null) {
                        f12095b = new C4585j(C4580e.m8507a(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12095b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8554a(C4613al c4613al) {
        if (c4613al == null) {
            return;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM8499d = m8499d();
            ContentValues contentValues = new ContentValues();
            contentValues.put("placement_id", c4613al.m9007b());
            contentValues.put("ad_source_id", c4613al.m9003a());
            contentValues.put("request_id", c4613al.m9012g());
            contentValues.put("match_error_code", c4613al.m9013h());
            contentValues.put("expired_timestamp", Long.valueOf(c4613al.m9011f()));
            Cursor cursorQuery = m8498c().query("dyn_wf_ad_source_filter", new String[]{"request_id"}, "request_id = ? AND ad_source_id = ?", new String[]{c4613al.m9012g(), c4613al.m9003a()}, null, null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                sQLiteDatabaseM8499d.insertOrThrow("dyn_wf_ad_source_filter", null, contentValues);
            } else {
                cursorQuery.close();
                sQLiteDatabaseM8499d.update("dyn_wf_ad_source_filter", contentValues, "request_id = ? AND ad_source_id = ?", new String[]{c4613al.m9012g(), c4613al.m9003a()});
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private Map<String, Integer> m8552c(String str) {
        Cursor cursorQuery;
        HashMap map = new HashMap();
        try {
            cursorQuery = m8498c().query("dyn_wf_ad_source_filter", new String[]{"ad_source_id", "count(request_id)"}, "placement_id = ? AND expired_timestamp >= ?", new String[]{str, String.valueOf(System.currentTimeMillis())}, "ad_source_id", null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    map.put(cursorQuery.getString(m8549a(cursorQuery, "ad_source_id")), Integer.valueOf(cursorQuery.getInt(1)));
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return map;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4614am m8553a(String str) {
        C4614am c4614am;
        Cursor cursorQuery;
        try {
            c4614am = new C4614am(str);
            try {
                cursorQuery = m8498c().query("dyn_wf_ad_source_filter", new String[]{"ad_source_id", "match_error_code", "count(request_id)"}, "placement_id = ? AND match_error_code IS NOT NULL AND match_error_code != ? AND expired_timestamp >= ?", new String[]{str, "", String.valueOf(System.currentTimeMillis())}, "ad_source_id,match_error_code", null, "ad_source_id");
            } catch (Throwable unused) {
                cursorQuery = null;
            }
            try {
                HashMap map = new HashMap();
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(m8549a(cursorQuery, "ad_source_id"));
                    String string2 = cursorQuery.getString(m8549a(cursorQuery, "match_error_code"));
                    int i = cursorQuery.getInt(2);
                    List<C4614am.a> arrayList = map.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(new C4614am.a(string2, i));
                    map.put(string, arrayList);
                }
                c4614am.m9018a(map);
            } catch (Throwable unused2) {
                if (cursorQuery != null) {
                }
                c4614am.m9020b(m8552c(str));
                return c4614am;
            }
            cursorQuery.close();
            c4614am.m9020b(m8552c(str));
        } catch (Throwable th) {
            throw th;
        }
        return c4614am;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8555b(String str) {
        try {
            m8499d().delete("dyn_wf_ad_source_filter", "placement_id = ? AND expired_timestamp < ?", new String[]{str, String.valueOf(System.currentTimeMillis())});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m8549a(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalArgumentException("columnIndex must >= 0.");
    }

    /* JADX INFO: renamed from: b */
    private boolean m8551b(C4613al c4613al) {
        Cursor cursorQuery = m8498c().query("dyn_wf_ad_source_filter", new String[]{"request_id"}, "request_id = ? AND ad_source_id = ?", new String[]{c4613al.m9012g(), c4613al.m9003a()}, null, null, null);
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
}
