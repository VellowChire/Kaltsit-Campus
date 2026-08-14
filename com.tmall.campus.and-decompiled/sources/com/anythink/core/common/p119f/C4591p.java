package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p114a.C4533m;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4607af;
import com.anythink.core.common.p121h.C4636bh;
import com.anythink.core.common.p191u.C5160f;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.f.p */
/* JADX INFO: loaded from: classes2.dex */
public class C4591p extends C4578c<C4533m> {

    /* JADX INFO: renamed from: b */
    private static volatile C4591p f12156b = null;

    /* JADX INFO: renamed from: c */
    private static final int f12157c = 500;

    /* JADX INFO: renamed from: a */
    private final String f12158a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.p$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12159a = "offer_data_cache";

        /* JADX INFO: renamed from: b */
        public static final String f12160b = "placement_id";

        /* JADX INFO: renamed from: c */
        public static final String f12161c = "bid_id";

        /* JADX INFO: renamed from: d */
        public static final String f12162d = "adsource_id";

        /* JADX INFO: renamed from: e */
        public static final String f12163e = "network_firm_id";

        /* JADX INFO: renamed from: f */
        public static final String f12164f = "bid_result";

        /* JADX INFO: renamed from: g */
        public static final String f12165g = "offer_data";

        /* JADX INFO: renamed from: h */
        public static final String f12166h = "out_date_timestamp";

        /* JADX INFO: renamed from: i */
        public static final String f12167i = "vast_parse_result";

        /* JADX INFO: renamed from: j */
        public static final String f12168j = "CREATE TABLE IF NOT EXISTS offer_data_cache(placement_id TEXT ,bid_id TEXT ,adsource_id TEXT ,network_firm_id INTEGER ,bid_result TEXT ,offer_data TEXT ,out_date_timestamp INTEGER ,vast_parse_result TEXT)";
    }

    private C4591p(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12158a = C4591p.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public static C4591p m8587a(AbstractC4579d abstractC4579d) {
        if (f12156b == null) {
            synchronized (C4591p.class) {
                try {
                    if (f12156b == null) {
                        f12156b = new C4591p(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12156b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8593a(String str) {
        try {
            m8499d().delete(a.f12159a, "bid_id = ? ", new String[]{str});
        } catch (Throwable th) {
            C5160f.m14180b("Error_SQL_DELETE", th.getMessage(), C4569s.m8182b().m8338r());
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8588a(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        while (i < list.size()) {
            try {
                int i2 = i + 500;
                List<String> listSubList = list.subList(i, Math.min(i2, list.size()));
                StringBuilder sb = new StringBuilder();
                sb.append("bid_id IN (");
                for (int i3 = 0; i3 < listSubList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.append("?");
                }
                sb.append(")");
                m8499d().delete(a.f12159a, sb.toString(), (String[]) listSubList.toArray(new String[0]));
                i = i2;
            } catch (Throwable th) {
                C5160f.m14180b("Error_SQL_DELETE_2", th.getMessage(), C4569s.m8182b().m8338r());
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8591a(String str, C4605ad c4605ad) {
        if (m8499d() == null || c4605ad == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("placement_id", str);
            contentValues.put("adsource_id", c4605ad.f12461k);
            contentValues.put("network_firm_id", Integer.valueOf(c4605ad.f12454d));
            contentValues.put(a.f12161c, c4605ad.token);
            contentValues.put(a.f12164f, c4605ad.m8859b());
            contentValues.put(a.f12166h, Long.valueOf(c4605ad.f12456f));
            if (m8589e(c4605ad.token)) {
                return m8499d().update(a.f12159a, contentValues, "bid_id = ? ", new String[]{c4605ad.token});
            }
            return m8499d().insert(a.f12159a, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m8590a(C4605ad c4605ad) {
        if (m8589e(c4605ad.token)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.f12164f, c4605ad.m8859b());
                return m8499d().update(a.f12159a, contentValues, "bid_id = ? ", new String[]{c4605ad.token});
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C4607af m8595b(String str) {
        C4607af c4607af;
        Cursor cursorQuery;
        c4607af = new C4607af();
        try {
            cursorQuery = m8498c().query(a.f12159a, new String[]{"placement_id", "adsource_id", a.f12164f, a.f12161c, a.f12166h}, "placement_id=?", new String[]{str}, null, null, null);
            try {
                ArrayList arrayList = new ArrayList();
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(a.f12161c));
                    if (System.currentTimeMillis() >= cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12166h))) {
                        arrayList.add(string);
                    } else {
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("adsource_id"));
                        C4605ad c4605adM8847a = C4605ad.m8847a(cursorQuery.getString(cursorQuery.getColumnIndex(a.f12164f)));
                        if (c4605adM8847a != null) {
                            c4607af.m8897a(string2, c4605adM8847a);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    m8588a(arrayList);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return c4607af;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8592a(String str, String str2) {
        if (m8499d() == null) {
            return -1L;
        }
        try {
            new ContentValues().put(a.f12165g, str2);
            if (!m8589e(str)) {
                return -1L;
            }
            return m8499d().update(a.f12159a, r0, "bid_id = ? ", new String[]{str});
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m8594b(String str, String str2) {
        if (m8499d() == null) {
            return -1L;
        }
        try {
            new ContentValues().put(a.f12167i, str2);
            if (!m8589e(str)) {
                return -1L;
            }
            return m8499d().update(a.f12159a, r0, "bid_id = ? ", new String[]{str});
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C4636bh m8596c(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12159a, new String[]{a.f12165g, a.f12166h}, "bid_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        C4636bh c4636bh = new C4636bh(cursorQuery.getString(0), cursorQuery.getLong(1));
                        cursorQuery.close();
                        cursorQuery.close();
                        return c4636bh;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m8597d(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12159a, new String[]{a.f12167i}, "bid_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        String string = cursorQuery.getString(0);
                        cursorQuery.close();
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private synchronized boolean m8589e(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12159a, new String[]{"placement_id"}, "bid_id=?", new String[]{str}, null, null, null);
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
}
