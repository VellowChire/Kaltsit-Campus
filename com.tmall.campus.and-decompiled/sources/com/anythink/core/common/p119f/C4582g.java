package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.anythink.core.common.p121h.C4608ag;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.f.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4582g extends C4578c<C4608ag> {

    /* JADX INFO: renamed from: a */
    private static final String f12032a = "g";

    /* JADX INFO: renamed from: b */
    private static volatile C4582g f12033b;

    /* JADX INFO: renamed from: com.anythink.core.common.f.g$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final String f12034A = "ad_source_id";

        /* JADX INFO: renamed from: B */
        public static final String f12035B = "network_firm_id";

        /* JADX INFO: renamed from: C */
        public static final String f12036C = "progress";

        /* JADX INFO: renamed from: D */
        public static final String f12037D = "file_size";

        /* JADX INFO: renamed from: E */
        public static final String f12038E = "apk_redownload";

        /* JADX INFO: renamed from: F */
        public static final String f12039F = "apk_allow_install_in_bg";

        /* JADX INFO: renamed from: G */
        public static final String f12040G = "offer_cache_time";

        /* JADX INFO: renamed from: H */
        public static final String f12041H = "app_name";

        /* JADX INFO: renamed from: I */
        public static final String f12042I = "downloading_scene";

        /* JADX INFO: renamed from: J */
        public static final String f12043J = "recover_download_scene";

        /* JADX INFO: renamed from: K */
        public static final String f12044K = "download_failed_scene_list";

        /* JADX INFO: renamed from: L */
        public static final String f12045L = "dsp_id";

        /* JADX INFO: renamed from: M */
        public static final String f12046M = "action_offer_download_tk";

        /* JADX INFO: renamed from: N */
        public static final String f12047N = "app_desc";

        /* JADX INFO: renamed from: O */
        public static final String f12048O = "CREATE TABLE IF NOT EXISTS download_task(unique_id TEXT ,click_id TEXT ,request_id TEXT ,offer_id TEXT ,pkg_name TEXT ,url TEXT ,title TEXT ,deeplink_click_action TEXT ,icon_url TEXT ,deeplink_url TEXT ,file_path TEXT ,placement_id TEXT ,ad_source_id TEXT ,network_firm_id TEXT ,app_name TEXT ,download_failed_scene_list TEXT ,dsp_id TEXT ,action_offer_download_tk TEXT ,app_desc TEXT ,apk_verify INTEGER ,enable_use_webview_ua INTEGER ,download_type INTEGER ,notification_type INTEGER ,int_open_switch INTEGER ,int_open_time INTEGER ,offer_source_type INTEGER ,part_count INTEGER ,enable_part_download INTEGER ,download_start_timestamp INTEGER ,download_end_timestamp INTEGER ,status INTEGER ,is_upload_installed_agentevent INTEGER ,progress INTEGER ,file_size INTEGER ,apk_redownload INTEGER ,apk_allow_install_in_bg INTEGER ,offer_cache_time INTEGER ,downloading_scene INTEGER ,recover_download_scene INTEGER)";

        /* JADX INFO: renamed from: a */
        public static final String f12049a = "download_task";

        /* JADX INFO: renamed from: b */
        public static final String f12050b = "unique_id";

        /* JADX INFO: renamed from: c */
        public static final String f12051c = "click_id";

        /* JADX INFO: renamed from: d */
        public static final String f12052d = "request_id";

        /* JADX INFO: renamed from: e */
        public static final String f12053e = "offer_id";

        /* JADX INFO: renamed from: f */
        public static final String f12054f = "url";

        /* JADX INFO: renamed from: g */
        public static final String f12055g = "pkg_name";

        /* JADX INFO: renamed from: h */
        public static final String f12056h = "title";

        /* JADX INFO: renamed from: i */
        public static final String f12057i = "deeplink_click_action";

        /* JADX INFO: renamed from: j */
        public static final String f12058j = "apk_verify";

        /* JADX INFO: renamed from: k */
        public static final String f12059k = "enable_use_webview_ua";

        /* JADX INFO: renamed from: l */
        public static final String f12060l = "download_type";

        /* JADX INFO: renamed from: m */
        public static final String f12061m = "notification_type";

        /* JADX INFO: renamed from: n */
        public static final String f12062n = "int_open_switch";

        /* JADX INFO: renamed from: o */
        public static final String f12063o = "int_open_time";

        /* JADX INFO: renamed from: p */
        public static final String f12064p = "icon_url";

        /* JADX INFO: renamed from: q */
        public static final String f12065q = "deeplink_url";

        /* JADX INFO: renamed from: r */
        public static final String f12066r = "offer_source_type";

        /* JADX INFO: renamed from: s */
        public static final String f12067s = "file_path";

        /* JADX INFO: renamed from: t */
        public static final String f12068t = "part_count";

        /* JADX INFO: renamed from: u */
        public static final String f12069u = "enable_part_download";

        /* JADX INFO: renamed from: v */
        public static final String f12070v = "download_start_timestamp";

        /* JADX INFO: renamed from: w */
        public static final String f12071w = "download_end_timestamp";

        /* JADX INFO: renamed from: x */
        public static final String f12072x = "status";

        /* JADX INFO: renamed from: y */
        public static final String f12073y = "is_upload_installed_agentevent";

        /* JADX INFO: renamed from: z */
        public static final String f12074z = "placement_id";
    }

    private C4582g(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
    }

    /* JADX INFO: renamed from: a */
    private static C4582g m8525a(Context context) {
        if (f12033b == null) {
            synchronized (C4582g.class) {
                try {
                    if (f12033b == null) {
                        f12033b = new C4582g(C4580e.m8507a(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12033b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8530a(C4608ag c4608ag) {
        if (c4608ag == null) {
            return;
        }
        try {
            SQLiteDatabase sQLiteDatabaseM8499d = m8499d();
            if (m8535c(c4608ag)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("progress", Long.valueOf(c4608ag.m8904E()));
                sQLiteDatabaseM8499d.update(a.f12049a, contentValues, "unique_id = ?", new String[]{c4608ag.m8945j()});
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m8533b(C4608ag c4608ag) {
        if (c4608ag != null) {
            try {
                if (!TextUtils.isEmpty(c4608ag.m8945j())) {
                    SQLiteDatabase sQLiteDatabaseM8499d = m8499d();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("unique_id", c4608ag.m8945j());
                    contentValues.put("click_id", c4608ag.m8948k());
                    contentValues.put("request_id", c4608ag.m8951l());
                    contentValues.put("offer_id", c4608ag.m8954m());
                    contentValues.put(a.f12055g, c4608ag.m8960o());
                    contentValues.put("url", c4608ag.m8957n());
                    contentValues.put("title", c4608ag.m8962p());
                    contentValues.put(a.f12057i, c4608ag.m8964q());
                    contentValues.put(a.f12064p, c4608ag.m8972v());
                    contentValues.put(a.f12065q, c4608ag.m8973w());
                    contentValues.put("file_path", c4608ag.m8936g());
                    contentValues.put(a.f12058j, Integer.valueOf(c4608ag.m8901B()));
                    contentValues.put(a.f12059k, Integer.valueOf(c4608ag.m8974x()));
                    contentValues.put(a.f12060l, Integer.valueOf(c4608ag.m8966r()));
                    contentValues.put(a.f12061m, Integer.valueOf(c4608ag.m8968s()));
                    contentValues.put(a.f12062n, Integer.valueOf(c4608ag.m8970t()));
                    contentValues.put(a.f12063o, Integer.valueOf(c4608ag.m8971u()));
                    contentValues.put(a.f12066r, Integer.valueOf(c4608ag.m8975y()));
                    contentValues.put(a.f12068t, Integer.valueOf(c4608ag.m8939h()));
                    contentValues.put(a.f12069u, Integer.valueOf(c4608ag.m8944i() ? 1 : 0));
                    contentValues.put(a.f12070v, Long.valueOf(c4608ag.m8976z()));
                    contentValues.put(a.f12071w, Long.valueOf(c4608ag.m8900A()));
                    contentValues.put("status", Integer.valueOf(c4608ag.m8902C()));
                    contentValues.put(a.f12073y, Integer.valueOf(c4608ag.m8903D()));
                    contentValues.put("placement_id", c4608ag.m8925d());
                    contentValues.put("ad_source_id", c4608ag.m8929e());
                    contentValues.put("network_firm_id", c4608ag.m8933f());
                    contentValues.put("progress", Long.valueOf(c4608ag.m8904E()));
                    contentValues.put(a.f12037D, Long.valueOf(c4608ag.m8905F()));
                    contentValues.put(a.f12038E, Integer.valueOf(c4608ag.m8906G()));
                    contentValues.put(a.f12039F, Integer.valueOf(c4608ag.m8907H()));
                    contentValues.put(a.f12040G, Long.valueOf(c4608ag.m8908I()));
                    contentValues.put("app_name", c4608ag.m8909J());
                    contentValues.put(a.f12042I, Integer.valueOf(c4608ag.m8912a()));
                    contentValues.put(a.f12043J, Integer.valueOf(c4608ag.m8917b()));
                    contentValues.put(a.f12044K, c4608ag.m8921c());
                    contentValues.put("dsp_id", c4608ag.m8921c());
                    contentValues.put(a.f12046M, c4608ag.m8910K());
                    contentValues.put(a.f12047N, c4608ag.m8911L());
                    if (m8535c(c4608ag)) {
                        sQLiteDatabaseM8499d.update(a.f12049a, contentValues, "unique_id = ?", new String[]{c4608ag.m8945j()});
                    } else {
                        sQLiteDatabaseM8499d.insertOrThrow(a.f12049a, null, contentValues);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m8535c(C4608ag c4608ag) {
        Cursor cursorQuery = m8498c().query(a.f12049a, new String[]{"unique_id"}, "unique_id = ?", new String[]{c4608ag.m8945j()}, null, null, null);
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
    private synchronized C4608ag m8527a(String str) {
        Cursor cursorQuery;
        C4608ag c4608ag;
        try {
            c4608ag = new C4608ag();
            cursorQuery = m8498c().query(a.f12049a, null, "download_start_timestamp > " + System.currentTimeMillis() + " - offer_cache_time AND unique_id = '" + str + DXBindingXConstant.SINGLE_QUOTE, null, null, null, a.f12070v);
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                c4608ag = m8526a(cursorQuery);
            }
            cursorQuery.close();
            return c4608ag;
        } catch (Throwable unused2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4608ag> m8528a() {
        ArrayList arrayList;
        Cursor cursorQuery;
        arrayList = new ArrayList();
        try {
            cursorQuery = m8498c().query(a.f12049a, null, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null, null, null, a.f12070v);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(m8526a(cursorQuery));
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private synchronized List<C4608ag> m8532b() {
        ArrayList arrayList;
        Cursor cursorQuery;
        arrayList = new ArrayList();
        try {
            cursorQuery = m8498c().query(a.f12049a, null, "status = 5 AND is_upload_installed_agentevent != 1 AND download_end_timestamp >= " + (System.currentTimeMillis() - 604800000), null, null, null, a.f12070v);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(m8526a(cursorQuery));
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4608ag> m8529a(List<Integer> list, int i) {
        ArrayList arrayList;
        Cursor cursorQuery;
        arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append(a.f12070v);
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append(a.f12040G);
            if (i > 0) {
                sb.append(" AND ");
                sb.append(a.f12038E);
                sb.append(" = ");
                sb.append(i);
            }
            cursorQuery = m8498c().query(a.f12049a, null, sb.toString(), null, null, null, a.f12070v);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(m8526a(cursorQuery));
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private synchronized C4608ag m8531b(List<Integer> list, int i) {
        Cursor cursorQuery;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append(a.f12070v);
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append(a.f12040G);
            cursorQuery = m8498c().query(a.f12049a, null, sb.toString(), null, null, null, a.f12070v, String.valueOf(i));
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                C4608ag c4608agM8526a = m8526a(cursorQuery);
                cursorQuery.close();
                return c4608agM8526a;
            }
        } catch (Throwable unused2) {
            if (cursorQuery != null) {
            }
            return null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m8536e() {
        try {
            m8499d().delete(a.f12049a, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m8534b(String str) {
        try {
            m8499d().delete(a.f12049a, "unique_id = ?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4608ag m8526a(Cursor cursor) {
        C4608ag c4608ag = new C4608ag();
        try {
            c4608ag.m8935f(cursor.getString(m8524a(cursor, "unique_id")));
            c4608ag.m8938g(cursor.getString(m8524a(cursor, "click_id")));
            c4608ag.m8941h(cursor.getString(m8524a(cursor, "request_id")));
            c4608ag.m8943i(cursor.getString(m8524a(cursor, "offer_id")));
            c4608ag.m8947j(cursor.getString(m8524a(cursor, "url")));
            c4608ag.m8950k(cursor.getString(m8524a(cursor, a.f12055g)));
            c4608ag.m8953l(cursor.getString(m8524a(cursor, "title")));
            c4608ag.m8956m(cursor.getString(m8524a(cursor, a.f12057i)));
            c4608ag.m8959n(cursor.getString(m8524a(cursor, a.f12064p)));
            c4608ag.m8961o(cursor.getString(m8524a(cursor, a.f12065q)));
            c4608ag.m8932e(cursor.getString(m8524a(cursor, "file_path")));
            c4608ag.m8920b(cursor.getString(m8524a(cursor, "placement_id")));
            c4608ag.m8924c(cursor.getString(m8524a(cursor, "ad_source_id")));
            c4608ag.m8928d(cursor.getString(m8524a(cursor, "network_firm_id")));
            c4608ag.m8963p(cursor.getString(m8524a(cursor, "app_name")));
            c4608ag.m8915a(cursor.getString(m8524a(cursor, a.f12044K)));
            c4608ag.m8965q(cursor.getString(m8524a(cursor, "dsp_id")));
            c4608ag.m8967r(cursor.getString(m8524a(cursor, a.f12046M)));
            c4608ag.m8969s(cursor.getString(m8524a(cursor, a.f12047N)));
            c4608ag.m8946j(cursor.getInt(m8524a(cursor, a.f12058j)));
            c4608ag.m8940h(cursor.getInt(m8524a(cursor, a.f12059k)));
            c4608ag.m8926d(cursor.getInt(m8524a(cursor, a.f12060l)));
            c4608ag.m8930e(cursor.getInt(m8524a(cursor, a.f12061m)));
            c4608ag.m8934f(cursor.getInt(m8524a(cursor, a.f12062n)));
            c4608ag.m8937g(cursor.getInt(m8524a(cursor, a.f12063o)));
            c4608ag.m8942i(cursor.getInt(m8524a(cursor, a.f12066r)));
            c4608ag.m8922c(cursor.getInt(m8524a(cursor, a.f12068t)));
            boolean z = true;
            if (cursor.getInt(m8524a(cursor, a.f12069u)) != 1) {
                z = false;
            }
            c4608ag.m8916a(z);
            c4608ag.m8914a(cursor.getLong(m8524a(cursor, a.f12070v)));
            c4608ag.m8919b(cursor.getLong(m8524a(cursor, a.f12071w)));
            c4608ag.m8949k(cursor.getInt(m8524a(cursor, "status")));
            c4608ag.m8952l(cursor.getInt(m8524a(cursor, a.f12073y)));
            c4608ag.m8923c(cursor.getLong(m8524a(cursor, "progress")));
            c4608ag.m8927d(cursor.getLong(m8524a(cursor, a.f12037D)));
            c4608ag.m8955m(cursor.getInt(m8524a(cursor, a.f12038E)));
            c4608ag.m8958n(cursor.getInt(m8524a(cursor, a.f12039F)));
            c4608ag.m8931e(cursor.getLong(m8524a(cursor, a.f12040G)));
            c4608ag.m8913a(cursor.getInt(m8524a(cursor, a.f12042I)));
            c4608ag.m8918b(cursor.getInt(m8524a(cursor, a.f12043J)));
        } catch (Throwable unused) {
        }
        return c4608ag;
    }

    /* JADX INFO: renamed from: a */
    private static int m8524a(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalArgumentException("columnIndex must >= 0.");
    }
}
